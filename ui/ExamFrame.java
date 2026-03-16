// ============================================================
// FILE: src/ui/ExamFrame.java
// LAYER: Frontend (Java Swing GUI) + Core Backend Logic
// PURPOSE: The main exam window. Displays one question at a
//          time, manages the countdown timer, scores answers,
//          and implements the anti-cheating window-focus
//          detection feature.
//
// KEY FEATURES IMPLEMENTED HERE:
//   ✔ Question display with radio buttons
//   ✔ Next / Submit navigation
//   ✔ Countdown timer (auto-submit on expiry)
//   ✔ Anti-cheat: auto-submit if window loses focus
//   ✔ Score calculation
//   ✔ Saves result via ResultDAO
// ============================================================
package ui;

import dao.QuestionDAO;
import dao.ResultDAO;
import model.Question;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class ExamFrame extends JFrame {

    // ---- Exam configuration ----
    private static final int EXAM_DURATION_SECONDS = 300;  // 5 minutes
    private static final int MAX_QUESTIONS         = 10;   // Questions to load

    // ---- Student info ----
    private final String username;

    // ---- Question data ----
    private List<Question> questions;
    private int            currentIndex = 0;
    private String[]       userAnswers;   // Stores student's selected answers

    // ---- Score tracking ----
    private int score = 0;

    // ---- Timer ----
    private int     remainingSeconds;
    private Timer   countdownTimer;       // javax.swing.Timer (runs on EDT)

    // ---- Swing components ----
    private JLabel        questionNumberLabel;
    private JLabel        questionTextLabel;
    private JRadioButton  optA, optB, optC, optD;
    private ButtonGroup   buttonGroup;
    private JButton       nextButton;
    private JButton       submitButton;
    private JLabel        timerLabel;
    private JProgressBar  progressBar;

    // --------------------------------------------------------
    // Constructor
    // --------------------------------------------------------
    public ExamFrame(String username) {
        this.username = username;

        setTitle("Online Exam — " + username);
        setSize(650, 420);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);  // Prevent accidental close
        setLocationRelativeTo(null);
        setResizable(false);

        loadQuestions();        // Fetch questions from DB
        initComponents();       // Build the UI
        displayQuestion();      // Show first question
        startTimer();           // Begin countdown
        attachAntiCheat();      // Hook focus listener
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        setVisible(true);
    }

    // --------------------------------------------------------
    // loadQuestions()
    // Fetches randomised questions from the database via
    // QuestionDAO and initialises the answers array.
    // --------------------------------------------------------
    private void loadQuestions() {
        QuestionDAO dao = new QuestionDAO();
        questions   = dao.getLimitedQuestions(MAX_QUESTIONS);
        userAnswers = new String[questions.size()];  // null = unanswered
    }

    // --------------------------------------------------------
    // initComponents()
    // Builds and lays out all Swing components.
    // --------------------------------------------------------
    private void initComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        // ---- TOP PANEL: Question number + Timer ----
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(30, 80, 160));
        topPanel.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));

        questionNumberLabel = new JLabel("Question 1 of " + questions.size());
        questionNumberLabel.setForeground(Color.WHITE);
        questionNumberLabel.setFont(new Font("Arial", Font.BOLD, 13));

        timerLabel = new JLabel("⏱ 05:00", SwingConstants.RIGHT);
        timerLabel.setForeground(Color.YELLOW);
        timerLabel.setFont(new Font("Arial", Font.BOLD, 14));

        topPanel.add(questionNumberLabel, BorderLayout.WEST);
        topPanel.add(timerLabel,          BorderLayout.EAST);

        // ---- PROGRESS BAR ----
        progressBar = new JProgressBar(0, questions.size());
        progressBar.setValue(0);
        progressBar.setStringPainted(true);
        progressBar.setForeground(new Color(30, 80, 160));

        JPanel topWrapper = new JPanel(new BorderLayout(0, 4));
        topWrapper.setBackground(Color.WHITE);
        topWrapper.add(topPanel,     BorderLayout.NORTH);
        topWrapper.add(progressBar,  BorderLayout.SOUTH);

        // ---- CENTER PANEL: Question text + Options ----
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setBackground(Color.WHITE);
        centerPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));

        // Question text
        questionTextLabel = new JLabel("<html>Question text here</html>");
        questionTextLabel.setFont(new Font("Arial", Font.BOLD, 14));
        questionTextLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Radio button options
        optA = new JRadioButton(); optA.setBackground(Color.WHITE);
        optB = new JRadioButton(); optB.setBackground(Color.WHITE);
        optC = new JRadioButton(); optC.setBackground(Color.WHITE);
        optD = new JRadioButton(); optD.setBackground(Color.WHITE);

        Font optFont = new Font("Arial", Font.PLAIN, 13);
        optA.setFont(optFont); optB.setFont(optFont);
        optC.setFont(optFont); optD.setFont(optFont);

        // Group radio buttons so only one can be selected at a time
        buttonGroup = new ButtonGroup();
        buttonGroup.add(optA);
        buttonGroup.add(optB);
        buttonGroup.add(optC);
        buttonGroup.add(optD);

        centerPanel.add(questionTextLabel);
        centerPanel.add(Box.createVerticalStrut(12));
        centerPanel.add(optA);
        centerPanel.add(Box.createVerticalStrut(4));
        centerPanel.add(optB);
        centerPanel.add(Box.createVerticalStrut(4));
        centerPanel.add(optC);
        centerPanel.add(Box.createVerticalStrut(4));
        centerPanel.add(optD);

        // ---- BOTTOM PANEL: Next + Submit buttons ----
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        bottomPanel.setBackground(Color.WHITE);

        nextButton = new JButton("Next →");
        nextButton.setBackground(new Color(30, 80, 160));
        nextButton.setForeground(Color.WHITE);
        nextButton.setFocusPainted(false);
        nextButton.setFont(new Font("Arial", Font.BOLD, 12));

        submitButton = new JButton("Submit Exam");
        submitButton.setBackground(new Color(200, 50, 50));
        submitButton.setForeground(Color.WHITE);
        submitButton.setFocusPainted(false);
        submitButton.setFont(new Font("Arial", Font.BOLD, 12));
        submitButton.setVisible(false);   // Only visible on last question

        bottomPanel.add(nextButton);
        bottomPanel.add(submitButton);

        // ---- Assemble main panel ----
        mainPanel.add(topWrapper,   BorderLayout.NORTH);
        mainPanel.add(centerPanel,  BorderLayout.CENTER);
        mainPanel.add(bottomPanel,  BorderLayout.SOUTH);

        add(mainPanel);

        // ---- Button listeners ----
        nextButton.addActionListener(e -> handleNext());
        submitButton.addActionListener(e -> submitExam());
    }

    // --------------------------------------------------------
    // displayQuestion()
    // Loads question data into the UI components for the
    // question at 'currentIndex'.
    // --------------------------------------------------------
    private void displayQuestion() {
        Question q = questions.get(currentIndex);

        // Update question number label
        questionNumberLabel.setText(
            "Question " + (currentIndex + 1) + " of " + questions.size());

        // Update progress bar
        progressBar.setValue(currentIndex + 1);

        // Update question text (wrapped in HTML for line wrapping)
        questionTextLabel.setText("<html><body style='width:500px'>"
            + "Q" + (currentIndex + 1) + ". " + q.getQuestion()
            + "</body></html>");

        // Set option labels
        optA.setText("A.  " + q.getOptionA());
        optB.setText("B.  " + q.getOptionB());
        optC.setText("C.  " + q.getOptionC());
        optD.setText("D.  " + q.getOptionD());

        // Clear previous selection
        buttonGroup.clearSelection();

        // Restore previously selected answer if student navigates back
        String saved = userAnswers[currentIndex];
        if ("A".equals(saved)) optA.setSelected(true);
        else if ("B".equals(saved)) optB.setSelected(true);
        else if ("C".equals(saved)) optC.setSelected(true);
        else if ("D".equals(saved)) optD.setSelected(true);

        // Show Submit button only on last question
        boolean isLast = (currentIndex == questions.size() - 1);
        nextButton.setVisible(!isLast);
        submitButton.setVisible(isLast);
    }

    // --------------------------------------------------------
    // saveCurrentAnswer()
    // Reads the selected radio button and stores the answer
    // letter in the userAnswers array.
    // --------------------------------------------------------
    private void saveCurrentAnswer() {
        if (optA.isSelected())      userAnswers[currentIndex] = "A";
        else if (optB.isSelected()) userAnswers[currentIndex] = "B";
        else if (optC.isSelected()) userAnswers[currentIndex] = "C";
        else if (optD.isSelected()) userAnswers[currentIndex] = "D";
        // else: remains null (unanswered)
    }

    // --------------------------------------------------------
    // handleNext()
    // Called when "Next" button is clicked.
    // Saves current answer and advances to next question.
    // --------------------------------------------------------
    private void handleNext() {
        saveCurrentAnswer();
        currentIndex++;
        displayQuestion();
    }

    // --------------------------------------------------------
    // submitExam()
    // Called when "Submit" is clicked OR timer hits 0 OR
    // anti-cheat fires. Calculates score, saves to DB,
    // opens ResultFrame.
    // --------------------------------------------------------
    private void submitExam() {
        // Stop the timer
        if (countdownTimer != null) countdownTimer.stop();

        // Save the final answer
        saveCurrentAnswer();

        // --- Calculate score ---
        score = 0;
        for (int i = 0; i < questions.size(); i++) {
            String correct  = questions.get(i).getCorrectAnswer();
            String selected = userAnswers[i];
            if (correct != null && correct.equals(selected)) {
                score++;
            }
        }

        // --- Save result to database ---
        ResultDAO resultDAO = new ResultDAO();
        resultDAO.saveResult(username, score, questions.size());

        // --- Open result screen ---
        dispose();
        new ResultFrame(username, score, questions.size());
    }

    // --------------------------------------------------------
    // startTimer()
    // Initialises a javax.swing.Timer that fires every second.
    // Updates the timerLabel and auto-submits when time is up.
    // --------------------------------------------------------
    private void startTimer() {
        remainingSeconds = EXAM_DURATION_SECONDS;

        countdownTimer = new Timer(1000, e -> {
            remainingSeconds--;

            // Format as MM:SS
            int min = remainingSeconds / 60;
            int sec = remainingSeconds % 60;
            timerLabel.setText(String.format("⏱ %02d:%02d", min, sec));

            // Turn timer red in last 60 seconds
            if (remainingSeconds <= 60) {
                timerLabel.setForeground(Color.RED);
            }

            // Time's up → auto-submit
            if (remainingSeconds <= 0) {
                timerLabel.setText("⏱ 00:00");
                JOptionPane.showMessageDialog(this,
                    "Time is up! The exam will now be submitted.",
                    "Time Over", JOptionPane.WARNING_MESSAGE);
                submitExam();
            }
        });

        countdownTimer.start();
    }

    // --------------------------------------------------------
    // attachAntiCheat()
    // ANTI-CHEAT FEATURE: Detects if the student switches
    // windows or minimizes the application. If so, the exam
    // is automatically submitted.
    // --------------------------------------------------------
    private void attachAntiCheat() {
        addWindowFocusListener(new WindowFocusListener() {

            @Override
            public void windowGainedFocus(WindowEvent e) {
                // Student returned to the exam — no action needed
            }

            @Override
            public void windowLostFocus(WindowEvent e) {
                // ANTI-CHEAT TRIGGERED: window lost focus
                if (countdownTimer != null && countdownTimer.isRunning()) {
                    JOptionPane.showMessageDialog(null,
                        "⚠ You switched windows! The exam is being submitted automatically.",
                        "Anti-Cheat Warning", JOptionPane.ERROR_MESSAGE);
                    submitExam();
                }
            }
        });

        // Also detect minimise (iconified) events
        addWindowStateListener(e -> {
            if ((e.getNewState() & Frame.ICONIFIED) != 0) {
                if (countdownTimer != null && countdownTimer.isRunning()) {
                    JOptionPane.showMessageDialog(null,
                        "⚠ You minimized the window! The exam is being submitted.",
                        "Anti-Cheat Warning", JOptionPane.ERROR_MESSAGE);
                    submitExam();
                }
            }
        });
    }
}
