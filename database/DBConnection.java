// ============================================================
// FILE: src/database/DBConnection.java
// LAYER: Database Layer
// PURPOSE: Manages the JDBC connection to the MySQL database.
//          All DAO classes call DBConnection.getConnection()
//          to get a live Connection object.
//
// REQUIRES: MySQL JDBC Driver (mysql-connector-java.jar)
//           Add it to your project's classpath/build path.
// ============================================================
package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    // --- Database configuration constants ---
    // Modify these values to match your local MySQL setup
    private static final String URL      = "jdbc:mysql://localhost:3306/examdb?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String USER     = "root";      // Your MySQL username
    private static final String PASSWORD = "bklheadphones";      // Your MySQL password

    // --------------------------------------------------------
    // getConnection()
    // Returns a new Connection each time it is called.
    // Called by UserDAO, QuestionDAO, and ResultDAO.
    // --------------------------------------------------------
    public static Connection getConnection() {
        Connection conn = null;
        try {
            // Step 1: Load the MySQL JDBC driver class into memory
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Step 2: Open and return the connection
            conn = DriverManager.getConnection(URL, USER, PASSWORD);

        } catch (ClassNotFoundException e) {
            // Driver JAR is missing from classpath
            System.err.println("[DBConnection] MySQL Driver not found: " + e.getMessage());
        } catch (SQLException e) {
            // Wrong credentials, DB not running, or wrong DB name
            System.err.println("[DBConnection] Connection failed: " + e.getMessage());
        }
        return conn;
    }
}
