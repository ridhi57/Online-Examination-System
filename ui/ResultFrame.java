// ============================================================
// FILE: src/ui/ResultFrame.java
// LAYER: Frontend (Java Swing GUI)
// PURPOSE: Displays the student's final exam result after
//          submission. Shows score, percentage, and a
//          pass/fail status message. Provides an Exit button.
// COMPONENTS USED: JFrame, JLabel, JButton, JProgressBar
// ============================================================
package ui;

import javax.swing.*;
import java.awt.*;

public class ResultFrame extends JFrame {

    // --------------------------------------------------------
    // Constructor
    // Receives the computed score from ExamFrame.
    // --------------------------------------------------------
    public ResultFrame(String username, int score, int total) {
        setTitle("Exam Result — " + username);
        setSize(420, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        initComponents(username, score, total);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setVisible(true);
    }

    // --------------------------------------------------------
    // initComponents()
    // Builds the result display screen.
    // --------------------------------------------------------
    private void initComponents(String username, int score, int total) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(25, 40, 25, 40));

        // ---- Calculate percentage ----
        double percentage = (total > 0) ? ((double) score / total) * 100 : 0;
        boolean passed    = percentage >= 50.0;  // Pass mark = 50%

        // ---- Title ----
        JLabel titleLabel = new JLabel("Exam Completed!", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(new Color(30, 80, 160));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // ---- Student name ----
        JLabel nameLabel = new JLabel("Student: " + username, SwingConstants.CENTER);
        nameLabel.setFont(new Font("Arial", Font.PLAIN, 13));
        nameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // ---- Score label ----
        JLabel scoreLabel = new JLabel(
            "Score: " + score + " / " + total, SwingConstants.CENTER);
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 24));
        scoreLabel.setForeground(new Color(30, 80, 160));
        scoreLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // ---- Percentage label ----
        JLabel percentLabel = new JLabel(
            String.format("Percentage: %.1f%%", percentage), SwingConstants.CENTER);
        percentLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        percentLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // ---- Score progress bar (visual representation) ----
        JProgressBar scoreBar = new JProgressBar(0, total);
        scoreBar.setValue(score);
        scoreBar.setStringPainted(false);
        scoreBar.setPreferredSize(new Dimension(300, 18));
        scoreBar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 18));
        scoreBar.setForeground(passed ? new Color(50, 180, 50) : new Color(200, 50, 50));

        // ---- Pass / Fail status label ----
        JLabel statusLabel = new JLabel(
            passed ? "✔ PASSED" : "✘ FAILED", SwingConstants.CENTER);
        statusLabel.setFont(new Font("Arial", Font.BOLD, 18));
        statusLabel.setForeground(passed ? new Color(30, 140, 30) : Color.RED);
        statusLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // ---- Motivational message ----
        String message = passed
            ? "Great job! Keep it up."
            : "Don't give up. Try again!";
        JLabel msgLabel = new JLabel(message, SwingConstants.CENTER);
        msgLabel.setFont(new Font("Arial", Font.ITALIC, 12));
        msgLabel.setForeground(Color.GRAY);
        msgLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // ---- Exit button ----
        JButton exitButton = new JButton("Exit");
        exitButton.setBackground(new Color(30, 80, 160));
        exitButton.setForeground(Color.WHITE);
        exitButton.setFont(new Font("Arial", Font.BOLD, 13));
        exitButton.setFocusPainted(false);
        exitButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        exitButton.addActionListener(e -> System.exit(0));

        // ---- Assemble panel ----
        panel.add(titleLabel);
        panel.add(Box.createVerticalStrut(8));
        panel.add(nameLabel);
        panel.add(Box.createVerticalStrut(16));
        panel.add(scoreLabel);
        panel.add(Box.createVerticalStrut(8));
        panel.add(percentLabel);
        panel.add(Box.createVerticalStrut(10));
        panel.add(scoreBar);
        panel.add(Box.createVerticalStrut(12));
        panel.add(statusLabel);
        panel.add(Box.createVerticalStrut(6));
        panel.add(msgLabel);
        panel.add(Box.createVerticalStrut(18));
        panel.add(exitButton);

        add(panel);
    }
}
