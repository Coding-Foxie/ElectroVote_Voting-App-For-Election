package com.electrovote.model;

import java.time.LocalDateTime;

public class VoteRecord {
	private int id;
	private Integer userId;
	private String anonToken;
	private int candidateId;
	private LocalDateTime timestamp;
	private String ipAddress;

	public VoteRecord() {
	}

	public VoteRecord(int id, Integer userId, String anonToken, int candidateId, LocalDateTime timestamp,
			String ipAddress) {
		this.id = id;
		this.userId = userId;
		this.anonToken = anonToken;
		this.candidateId = candidateId;
		this.timestamp = timestamp;
		this.ipAddress = ipAddress;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public Integer getUserId() {
		return userId;
	}

	public void setUserId(Integer userId) {
		this.userId = userId;
	}

	public String getAnonToken() {
		return anonToken;
	}

	public void setAnonToken(String anonToken) {
		this.anonToken = anonToken;
	}

	public int getCandidataId() {
		return candidateId;
	}

	public void setCandidataId(int candidataId) {
		this.candidateId = candidataId;
	}

	public LocalDateTime getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(LocalDateTime timestamp) {
		this.timestamp = timestamp;
	}

	public String getIpAddress() {
		return ipAddress;
	}

	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}

	@Override
	public String toString() {
		return "VoteRecord [id=" + id + ", userId=" + userId + ", anonToken=" + anonToken + ", candidataId="
				+ candidateId + ", timestamp=" + timestamp + ", ipAddress=" + ipAddress + "]";
	}
}
