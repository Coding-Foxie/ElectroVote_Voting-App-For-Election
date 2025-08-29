package com.electravote.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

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
}
