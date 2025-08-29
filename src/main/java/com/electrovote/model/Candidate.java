package com.electrovote.model;

public class Candidate {
	private int id;
	private String name;
	private String party;
	private String description;
	private String photoPath; // relative path under /assets/images/
	private int votes;


	public Candidate(int id, String name, String party, String description, String photoPath) {
		this.id = id;
		this.name = name;
		this.party = party;
		this.description = description;
		this.photoPath = photoPath;
		this.votes = 0;
	}

	public Candidate(int id, String name, String party, String description, String photoPath,int votes) {
		this.id = id;
		this.name = name;
		this.party = party;
		this.description = description;
		this.photoPath = photoPath;
		this.votes = votes;
	}
	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getParty() {
		return party;
	}

	public void setParty(String party) {
		this.party = party;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getPhotoPath() {
		return photoPath;
	}

	public void setPhotoPath(String photoPath) {
		this.photoPath = photoPath;
	}

	public int getVotes() {
		return votes;
	}

	public void setVotes(int votes) {
		this.votes = votes;
	}

	// convenience methods
	public void increaseVotes() {
		this.votes++;
	}

	@Override
	public String toString() {
		return "Candidate [id=" + id + ", name=" + name + ", party=" + party + ", description=" + description
				+ ", photoPath=" + photoPath + ", votes=" + votes + "]";
	}

}
