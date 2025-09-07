package com.electrovote.service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

import com.electrovote.model.Candidate;
import com.electrovote.model.VoteRecord;

public class VoteService {
	// candidateID -> Candidate
	private final Map<Integer, Candidate> candidates = new ConcurrentHashMap<>();
	private final AtomicInteger candidateIdGen = new AtomicInteger(1);

	// vote records (synchronized list)
	private final List<VoteRecord> voteRecords = Collections.synchronizedList(new ArrayList<>());
	private final AtomicInteger voteRecordIdGen = new AtomicInteger(1);

	// track voters to prevent double voting
	
	// userId set for authenticated users
	private final Set<Integer> usersWhoVoted = ConcurrentHashMap.newKeySet();
	// anno tokens for cookie-based voters
	private final Set<String> annoTokensWhoVoted = ConcurrentHashMap.newKeySet();

	public VoteService() {
	}

	/* ---------------- Candidate operations ---------------- */

	/** Add a candidate and return its generated id. */
	public int addCandidate(String name, String party, String description, String photoPath) {
		int id = candidateIdGen.getAndIncrement();
		Candidate c = new Candidate(id, name, party, description, photoPath);
		candidates.put(id, c);
		return id;
	}
	
	/**
	 * Remove candidate and all vote records for that candidate.
	 * Returns true if a candidate was removed.
	 */
	public boolean removeCandidateAndVotes(int candidateId) {
	    // remove candidate
	    Candidate removed = candidates.remove(candidateId);
	    if (removed == null) return false;

	    // remove vote records tied to this candidate
	    synchronized (voteRecords) {
	        voteRecords.removeIf(vr -> vr.getCandidataId() == candidateId);
	    }

	    // NOTE: we intentionally keep usersWhoVoted and anonTokensWhoVoted,
	    // because those voters have already cast votes; removing their votes
	    // does not automatically allow re-voting unless you also remove their voted flags.
	    return true;
	}


	/** Get candidate by id **/
	public Candidate getCandidate(int candidateId) {
		return candidates.get(candidateId);
	}

	/* Return screenshot list of all candidates sorted by id. */
	public List<Candidate> getAllCandidates() {
		return candidates.values().stream().sorted(Comparator.comparingInt(Candidate::getId))
				.collect(Collectors.toList());
	}

	/* ---------------- Voting operations ---------------- */

	/**
	 * Record a vote.
	 * 
	 * @param userId      nullable authenticated user id
	 * @param anonToken   nullable token from cookie for anonymous users
	 * @param candidateId id to vote for
	 * @param ipAddress   voter's IP (optional)
	 * @return true if vote accepted; false if rejected (already voted or candidate
	 *         missing)
	 */

	public boolean recordVote(Integer userId, String annoToken, int candidateId, String ipAddress) {
		// basic check
		Candidate c = candidates.get(candidateId);
		if (c == null)
			return false;

		// check if user already voted
		if (userId != null) {
			if (!usersWhoVoted.add(userId)) {
				return false; // already voted
			} else if (annoToken != null) {
				if (!annoTokensWhoVoted.add(annoToken)) {
					return false; // anno already voted
				}
			} else {
				// no id & no token -> reject (or you can allow and use IP, but not recommended)
				return false;
			}
		}

		// increment votes in a thread-safe manner
		synchronized (c) {
			c.increaseVotes();
		}

		// store vote record
		VoteRecord vr = new VoteRecord(voteRecordIdGen.getAndIncrement(), userId, annoToken, candidateId,
				LocalDateTime.now(), ipAddress);
		voteRecords.add(vr);
		return true;
	}
	
	/** Check if a user/token already voted */
	public boolean hasVoted(Integer userID, String annoToken) {
		if(userID != null) return usersWhoVoted.contains(userID);
		if(annoToken != null) return annoTokensWhoVoted.contains(annoToken);
		return false;
	}
	
	public boolean hasVoted(String voterUsername) {
		System.out.println(voterUsername);
		return true;
	}
	
	/** Get results: candidateId -> votes (snapshot) */
	public Map<Integer,Integer> getResult() {
		Map<Integer,Integer> map = new HashMap<>();
		for (Candidate c : candidates.values()) {
			map.put(c.getId(), c.getVotes());
		}
		return map;
	}
	
	/** Get total votes cast */
	public int getTotalVotes() {
		return voteRecords.size();
	}
	
	/** Return a copy of vote record (for admin/audit) */
	public List<VoteRecord> getVoteRecords() {
		synchronized (voteRecords) {
			return new ArrayList<>(voteRecords);
		}
	}

	/** Clear everything (useful for dev/testing) */
	public void clearAll() {
		candidates.clear();
		voteRecords.clear();
		usersWhoVoted.clear();
		annoTokensWhoVoted.clear();
		candidateIdGen.set(1);
		voteRecordIdGen.set(1);
	}
}
