package com.electrovote.service;

import com.electrovote.dao.DBConnection;
import com.electrovote.model.Candidate;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CandidateServiceJDBC {

	// Get all candidates from MySQL
    public List<Candidate> getAllCandidates() {
        List<Candidate> list = new ArrayList<>();
        String sql = "SELECT * FROM candidates";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Candidate c = new Candidate(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("party"),
                        rs.getString("description"),
                        rs.getString("photoPath"),
                        rs.getInt("votes")
                );
                list.add(c);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    // Add a candidate
    public boolean addCandidate(Candidate c) {
        String sql = "INSERT INTO candidates(name, party, description, photoPath, votes) VALUES(?,?,?,?,0)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, c.getName());
            ps.setString(2, c.getParty());
            ps.setString(3, c.getDescription());
            ps.setString(4, c.getPhotoPath());
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Remove candidate by id
    public boolean removeCandidate(int id) {
        String sql = "DELETE FROM candidates WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Increment vote count for a candidate
    public boolean incrementVote(int candidateId) {
        String sql = "UPDATE candidates SET votes = votes + 1 WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, candidateId);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
