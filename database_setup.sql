-- ============================================================
-- ONLINE EXAMINATION SYSTEM - DATABASE SETUP
-- Run this script in MySQL before starting the application
-- ============================================================

-- Step 1: Create and select the database
CREATE DATABASE IF NOT EXISTS examdb;
USE examdb;

-- ============================================================
-- TABLE 1: users
-- Stores login credentials and roles for students and admins
-- ============================================================
CREATE TABLE IF NOT EXISTS users (
    id       INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50)  NOT NULL UNIQUE,
    password VARCHAR(50)  NOT NULL,
    role     VARCHAR(10)  NOT NULL DEFAULT 'student'  -- 'admin' or 'student'
);

-- ============================================================
-- TABLE 2: questions
-- Stores all MCQ questions with four options and correct answer
-- ============================================================
CREATE TABLE IF NOT EXISTS questions (
    id            INT AUTO_INCREMENT PRIMARY KEY,
    question      TEXT        NOT NULL,
    optionA       VARCHAR(255) NOT NULL,
    optionB       VARCHAR(255) NOT NULL,
    optionC       VARCHAR(255) NOT NULL,
    optionD       VARCHAR(255) NOT NULL,
    correctAnswer CHAR(1)     NOT NULL   -- Stores 'A', 'B', 'C', or 'D'
);

-- ============================================================
-- TABLE 3: results
-- Stores exam results for each student attempt
-- ============================================================
CREATE TABLE IF NOT EXISTS results (
    id         INT AUTO_INCREMENT PRIMARY KEY,
    username   VARCHAR(50) NOT NULL,
    score      INT         NOT NULL,
    total      INT         NOT NULL,
    exam_date  TIMESTAMP   DEFAULT CURRENT_TIMESTAMP
);

-- ============================================================
-- SAMPLE DATA: Insert demo users
-- ============================================================
INSERT INTO users (username, password, role) VALUES
('admin',   'admin123',   'admin'),
('student1','pass123',    'student'),
('student2','pass456',    'student');

-- ============================================================
-- SAMPLE DATA: Insert 10 demo questions (Java/General topics)
-- ============================================================
INSERT INTO questions (question, optionA, optionB, optionC, optionD, correctAnswer) VALUES
('What is the size of an int in Java?',
 '8 bits', '16 bits', '32 bits', '64 bits', 'C'),

('Which keyword is used to create a class in Java?',
 'object', 'class', 'define', 'new', 'B'),

('What does JVM stand for?',
 'Java Virtual Machine', 'Java Visual Monitor', 'Java Verified Module', 'None', 'A'),

('Which of these is NOT a Java primitive type?',
 'int', 'boolean', 'String', 'char', 'C'),

('What is the default value of a boolean in Java?',
 'true', 'false', '0', 'null', 'B'),

('Which symbol is used for single-line comments in Java?',
 '/* */', '//', '#', '--', 'B'),

('What is the parent class of all Java classes?',
 'Base', 'Super', 'Object', 'Main', 'C'),

('Which method is the entry point of a Java program?',
 'start()', 'run()', 'main()', 'init()', 'C'),

('What does OOP stand for?',
 'Object Oriented Programming', 'Open Object Processing', 'Ordered Object Protocol', 'None', 'A'),

('Which collection allows duplicate elements?',
 'Set', 'HashMap', 'List', 'TreeSet', 'C');
