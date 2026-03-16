// ============================================================
// FILE: src/dao/QuestionDAO.java
// LAYER: Data Access Object (DAO) — Backend Logic
// PURPOSE: Handles all database operations related to the
//          'questions' table. Fetches questions and maps
//          each row to a Question model object.
// ============================================================
package dao;

import database.DBConnection;
import model.Question;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class QuestionDAO {

    // --------------------------------------------------------
    // getAllQuestions()
    // Fetches all questions from the database and returns them
    // as a List<Question>. Questions are returned in random
    // order using MySQL's ORDER BY RAND().
    // Called by: ExamFrame when the exam session starts.
    // --------------------------------------------------------
    public List<Question> getAllQuestions() {
        List<Question> questions = new ArrayList<>();

        // Randomise question order each exam attempt
        String sql = "SELECT * FROM questions ORDER BY RAND()";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            // Map each database row → Question object
            while (rs.next()) {
                Question q = new Question(
                    rs.getInt("id"),
                    rs.getString("question"),
                    rs.getString("optionA"),
                    rs.getString("optionB"),
                    rs.getString("optionC"),
                    rs.getString("optionD"),
                    rs.getString("correctAnswer")
                );
                questions.add(q);
            }

        } catch (SQLException e) {
            System.err.println("[QuestionDAO] Failed to fetch questions: " + e.getMessage());
        }

        return questions;
    }

    // --------------------------------------------------------
    // getLimitedQuestions(limit)
    // Same as above but fetches only 'limit' random questions.
    // Useful if you want a 5-question or 10-question exam.
    // Called by: ExamFrame (optional variant)
    // --------------------------------------------------------
    public List<Question> getLimitedQuestions(int limit) {
        List<Question> questions = new ArrayList<>();

        String sql = "SELECT * FROM questions ORDER BY RAND() LIMIT ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, limit);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Question q = new Question(
                    rs.getInt("id"),
                    rs.getString("question"),
                    rs.getString("optionA"),
                    rs.getString("optionB"),
                    rs.getString("optionC"),
                    rs.getString("optionD"),
                    rs.getString("correctAnswer")
                );
                questions.add(q);
            }

        } catch (SQLException e) {
            System.err.println("[QuestionDAO] Failed to fetch limited questions: " + e.getMessage());
        }

        return questions;
    }
}
