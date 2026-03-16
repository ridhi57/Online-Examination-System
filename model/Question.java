// ============================================================
// FILE: src/model/Question.java
// LAYER: Model (Data Structure)
// PURPOSE: Represents a single quiz question as a Java object.
//          This is a plain POJO (Plain Old Java Object) used to
//          pass question data between the DAO and UI layers.
// ============================================================
package model;

public class Question {

    // --- Fields matching the 'questions' table in MySQL ---
    private int    id;
    private String question;
    private String optionA;
    private String optionB;
    private String optionC;
    private String optionD;
    private String correctAnswer;  // "A", "B", "C", or "D"

    // --------------------------------------------------------
    // Constructor: Builds a Question from database row data
    // --------------------------------------------------------
    public Question(int id, String question,
                    String optionA, String optionB,
                    String optionC, String optionD,
                    String correctAnswer) {
        this.id            = id;
        this.question      = question;
        this.optionA       = optionA;
        this.optionB       = optionB;
        this.optionC       = optionC;
        this.optionD       = optionD;
        this.correctAnswer = correctAnswer;
    }

    // --------------------------------------------------------
    // Getters — used by ExamFrame to display question data
    // --------------------------------------------------------
    public int    getId()            { return id; }
    public String getQuestion()      { return question; }
    public String getOptionA()       { return optionA; }
    public String getOptionB()       { return optionB; }
    public String getOptionC()       { return optionC; }
    public String getOptionD()       { return optionD; }
    public String getCorrectAnswer() { return correctAnswer; }
}
