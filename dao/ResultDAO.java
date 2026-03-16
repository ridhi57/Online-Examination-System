// ============================================================
// FILE: src/dao/ResultDAO.java
// LAYER: Data Access Object (DAO) — Backend Logic
// PURPOSE: Handles all database operations related to the
//          'results' table. Saves student scores after
//          the exam is submitted or the timer expires.
// ============================================================
package dao;

import database.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ResultDAO {

    // --------------------------------------------------------
    // saveResult(username, score, total)
    // Inserts one row into the 'results' table.
    // exam_date is auto-filled by MySQL using DEFAULT TIMESTAMP.
    // Called by: ExamFrame after scoring is calculated.
    // --------------------------------------------------------
    public boolean saveResult(String username, int score, int total) {
        String sql = "INSERT INTO results (username, score, total) VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, username);
            stmt.setInt(2, score);
            stmt.setInt(3, total);

            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;  // true = saved successfully

        } catch (SQLException e) {
            System.err.println("[ResultDAO] Failed to save result: " + e.getMessage());
            return false;
        }
    }
}
