package com.electrovote.service;

import com.electrovote.dao.DBConnection;
import com.electrovote.model.Candidate;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VoteServiceJDBC {

    private final CandidateServiceJDBC candidateService = new CandidateServiceJDBC();

    public boolean recordVote(Integer userId, String anonToken, int candidateId, String ipAddress) {
        // Check if user or anonToken already voted
        if (hasAlreadyVoted(userId, anonToken)) return false;

        // Insert vote record
        String sql = "INSERT INTO votes(userId, anonToken, candidateId, ipAddress) VALUES(?,?,?,?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            if (userId != null) ps.setInt(1, userId);
            else ps.setNull(1, java.sql.Types.INTEGER);

            ps.setString(2, anonToken);
            ps.setInt(3, candidateId);
            ps.setString(4, ipAddress);

            boolean inserted = ps.executeUpdate() > 0;
            if (inserted) {
                // increment candidate vote count
                return candidateService.incrementVote(candidateId);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    private boolean hasAlreadyVoted(Integer userId, String anonToken) {
        String sql = "SELECT COUNT(*) FROM votes WHERE userId=? OR anonToken=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            if (userId != null) ps.setInt(1, userId);
            else ps.setNull(1, java.sql.Types.INTEGER);

            ps.setString(2, anonToken);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return true; // safer to block if error occurs
    }
    
    // Fetch all candidates from DB, sorted by ID
    public List<Candidate> getAllCandidates() {
    	List<Candidate> candidates = new ArrayList<>();
    	String sql = "SELECT id, name, party, description, photoPath, votes FROM candidates ORDER BY id";
    	
    	try (Connection con = DBConnection.getConnection();
    			PreparedStatement ps = con.prepareStatement(sql);
    			ResultSet rs = ps.executeQuery()) {
    		while (rs.next()) {
                Candidate c = new Candidate(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("party"),
                        rs.getString("description"),
                        rs.getString("photoPath")
                );
                // set vote count if you store it in candidates table
                c.setVotes(rs.getInt("votes"));
                candidates.add(c);
            }
    	} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    	
    	return candidates;
    }
    
    // Get toal views cast (sum of votes from candidates or count of votes table )
    public int getTotalVotes() {
    	int totalVotes = 0;
    	String sql = "SELECT COUNT(*) AS total FROM votes";
    	
    	try (Connection con = DBConnection.getConnection();
    			PreparedStatement ps = con.prepareStatement(sql);
    			ResultSet rs = ps.executeQuery()) {
    		if (rs.next()) {
    			totalVotes = rs.getInt("total");
    		}
    	} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    	
    	return totalVotes;
    }
    
    public boolean hasVoted(String voterUsername) {
        String sql = "SELECT COUNT(*) FROM votes v " +
                     "JOIN users u ON v.userId = u.id " +
                     "WHERE u.username = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, voterUsername);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false; // safer default
    }

}
