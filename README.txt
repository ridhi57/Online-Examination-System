==============================================================
  ONLINE EXAMINATION SYSTEM — SETUP GUIDE
  Tech Stack: Java Swing + JDBC + MySQL
==============================================================

PROJECT STRUCTURE
-----------------
OnlineExamSystem/
│
├── database_setup.sql          ← Run this first in MySQL
│
└── src/
    ├── Main.java               ← Application entry point
    │
    ├── model/
    │   └── Question.java       ← Data model (POJO)
    │
    ├── database/
    │   └── DBConnection.java   ← JDBC connection manager
    │
    ├── dao/
    │   ├── UserDAO.java        ← Login verification
    │   ├── QuestionDAO.java    ← Fetch questions
    │   └── ResultDAO.java      ← Save exam results
    │
    └── ui/
        ├── LoginFrame.java     ← Login screen (Swing)
        ├── ExamFrame.java      ← Exam screen (Swing)
        └── ResultFrame.java    ← Result screen (Swing)

==============================================================
  STEP-BY-STEP SETUP
==============================================================

STEP 1 — Set up MySQL database
--------------------------------
1. Open MySQL Workbench or command line.
2. Run the file:  database_setup.sql
   This creates the 'examdb' database, all 3 tables,
   and inserts sample users and questions.

Default credentials added:
  Admin   → username: admin    | password: admin123
  Student → username: student1 | password: pass123
  Student → username: student2 | password: pass456

STEP 2 — Configure DB credentials
-----------------------------------
Open: src/database/DBConnection.java
Edit these lines to match your MySQL setup:
  private static final String URL      = "jdbc:mysql://localhost:3306/examdb";
  private static final String USER     = "root";
  private static final String PASSWORD = "root";

STEP 3 — Add MySQL JDBC Driver
--------------------------------
Download: mysql-connector-java-8.x.x.jar
  (from https://dev.mysql.com/downloads/connector/j/)

In your IDE (IntelliJ / Eclipse):
  - Right-click project → Build Path → Add External JARs
  - Select the mysql-connector-java jar file.

STEP 4 — Compile & Run
------------------------
In IDE:
  Run Main.java

From command line:
  javac -cp .;mysql-connector-java-8.x.x.jar src/**/*.java src/Main.java
  java  -cp .;mysql-connector-java-8.x.x.jar Main

==============================================================
  HOW THE SYSTEM WORKS
==============================================================

1. Student opens app → LoginFrame appears
2. Enters username + password → checked via UserDAO
3. On success → ExamFrame opens
4. 10 random questions loaded from DB (randomised each time)
5. Student answers one question at a time
6. ⏱ 5-minute countdown timer runs on screen
7. 🔒 Anti-cheat: switching windows = auto-submit
8. On submit → score calculated → saved via ResultDAO
9. ResultFrame shows: score, percentage, PASS/FAIL

==============================================================
  CUSTOMISATION
==============================================================

Change exam time:
  ExamFrame.java → EXAM_DURATION_SECONDS = 300 (seconds)

Change number of questions:
  ExamFrame.java → MAX_QUESTIONS = 10

Change pass mark:
  ResultFrame.java → percentage >= 50.0

Add more questions:
  Insert rows into the 'questions' table in MySQL.

==============================================================
