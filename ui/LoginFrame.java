// ============================================================
// FILE: src/ui/LoginFrame.java
// LAYER: Frontend (Java Swing GUI)
// PURPOSE: The first screen the user sees. Accepts username
//          and password, validates against the database via
//          UserDAO, then launches ExamFrame on success.
// COMPONENTS USED: JFrame, JLabel, JTextField,
//                  JPasswordField, JButton, JPanel
// ============================================================
package ui;

import dao.UserDAO;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class LoginFrame extends JFrame {

    // --- Swing components ---
    private JTextField     usernameField;
    private JPasswordField passwordField;
    private JButton        loginButton;
    private JLabel         statusLabel;    // Shows error messages

    // --------------------------------------------------------
    // Constructor: builds and displays the login window
    // --------------------------------------------------------
    public LoginFrame() {
        setTitle("Online Examination System — Login");
        setSize(420, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);   // Center on screen
        setResizable(false);

        initComponents();              // Build the UI
        setVisible(true);
    }

    // --------------------------------------------------------
    // initComponents()
    // Creates and arranges all Swing components on the frame.
    // --------------------------------------------------------
    private void initComponents() {
        // ---- Main panel with GridBagLayout for neat alignment ----
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(240, 248, 255));  // Light blue tint
        panel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(8, 5, 8, 5);

        // ---- Title label ----
        JLabel titleLabel = new JLabel("Online Examination System", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel.setForeground(new Color(30, 80, 160));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(titleLabel, gbc);

        // ---- Username row ----
        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Username:"), gbc);

        usernameField = new JTextField(15);
        gbc.gridx = 1; gbc.gridy = 1;
        panel.add(usernameField, gbc);

        // ---- Password row ----
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("Password:"), gbc);

        passwordField = new JPasswordField(15);
        gbc.gridx = 1; gbc.gridy = 2;
        panel.add(passwordField, gbc);

        // ---- Login button ----
        loginButton = new JButton("Login");
        loginButton.setBackground(new Color(30, 80, 160));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFont(new Font("Arial", Font.BOLD, 13));
        loginButton.setFocusPainted(false);
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        panel.add(loginButton, gbc);

        // ---- Status/error label ----
        statusLabel = new JLabel("", SwingConstants.CENTER);
        statusLabel.setForeground(Color.RED);
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        panel.add(statusLabel, gbc);

        add(panel);

        // ---- Attach action listener to Login button ----
        loginButton.addActionListener(this::handleLogin);

        // Allow pressing Enter in password field to trigger login
        passwordField.addActionListener(this::handleLogin);
    }

    // --------------------------------------------------------
    // handleLogin(event)
    // Triggered when Login button is clicked or Enter pressed.
    // Validates fields → calls UserDAO → opens ExamFrame.
    // --------------------------------------------------------
    private void handleLogin(ActionEvent e) {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();

        // --- Basic empty-field validation ---
        if (username.isEmpty() || password.isEmpty()) {
            statusLabel.setText("Please enter username and password.");
            return;
        }

        // --- Authenticate against the database ---
        UserDAO userDAO = new UserDAO();
        String role = userDAO.validateLogin(username, password);

        if (role != null) {
            // Valid credentials — close login window, open exam
            statusLabel.setText("");
            dispose();                              // Close LoginFrame
            new ExamFrame(username);                // Open ExamFrame
        } else {
            // Invalid credentials
            statusLabel.setText("Invalid username or password!");
            passwordField.setText("");
        }
    }
}
