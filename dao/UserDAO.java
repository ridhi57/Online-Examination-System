// ============================================================
// FILE: src/dao/UserDAO.java
// LAYER: Data Access Object (DAO) — Backend Logic
// PURPOSE: Handles all database operations related to the
//          'users' table. Currently provides:
//          - validateLogin(): checks username + password
// ============================================================
package dao;

import database.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDAO {

    // --------------------------------------------------------
    // validateLogin(username, password)
    // Queries the 'users' table for a matching row.
    // Returns "student", "admin", or null (invalid credentials).
    // Called by: LoginFrame when the Login button is clicked.
    // --------------------------------------------------------
    public String validateLogin(String username, String password) {
        String role = null;

        // SQL query using PreparedStatement to prevent SQL injection
        String sql = "SELECT role FROM users WHERE username = ? AND password = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            // Bind parameters (replaces '?' placeholders)
            stmt.setString(1, username);
            stmt.setString(2, password);

            ResultSet rs = stmt.executeQuery();

            // If a row is found, the credentials are valid
            if (rs.next()) {
                role = rs.getString("role");  // "student" or "admin"
            }

        } catch (SQLException e) {
            System.err.println("[UserDAO] Login query failed: " + e.getMessage());
        }

        return role;  // Returns null if no match found
    }
}
