-- Drop Database if exists to start fresh
DROP DATABASE IF EXISTS student_attendance_db;

-- Create Database
CREATE DATABASE IF NOT EXISTS student_attendance_db;
USE student_attendance_db;

-- Create Users Table
CREATE TABLE users (
    user_id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(100) NOT NULL,
    role ENUM('teacher', 'student') NOT NULL,
    email VARCHAR(100) NOT NULL
);

-- Create Students Table
CREATE TABLE students (
    student_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    teacher_id INT NOT NULL,
    user_id INT,
    FOREIGN KEY (teacher_id) REFERENCES users(user_id),
    FOREIGN KEY (user_id) REFERENCES users(user_id)
);

-- Create Subjects Table
CREATE TABLE subjects (
    subject_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    teacher_id INT NOT NULL,
    FOREIGN KEY (teacher_id) REFERENCES users(user_id)
);

-- Create Student_Subject Enrollment Table (Many-to-Many)
CREATE TABLE student_subject_enrollment (
    enrollment_id INT PRIMARY KEY AUTO_INCREMENT,
    student_id INT NOT NULL,
    subject_id INT NOT NULL,
    FOREIGN KEY (student_id) REFERENCES students(student_id) ON DELETE CASCADE,
    FOREIGN KEY (subject_id) REFERENCES subjects(subject_id) ON DELETE CASCADE,
    UNIQUE (student_id, subject_id)
);

-- Create Attendance Table
CREATE TABLE attendance (
    attendance_id INT PRIMARY KEY AUTO_INCREMENT,
    student_id INT NOT NULL,
    subject_id INT NOT NULL,
    date DATE NOT NULL,
    status ENUM('Present', 'Absent') NOT NULL,
    FOREIGN KEY (student_id) REFERENCES students(student_id) ON DELETE CASCADE,
    FOREIGN KEY (subject_id) REFERENCES subjects(subject_id) ON DELETE CASCADE,
    UNIQUE (student_id, subject_id, date)
);

-- Insert Sample Data

-- Insert Teachers (User Role)
INSERT INTO users (username, password, role, email) VALUES
('teacher1', 'pass123', 'teacher', 'teacher1@school.com'),
('teacher2', 'pass456', 'teacher', 'teacher2@school.com');

-- Insert Students (User Role)
INSERT INTO users (username, password, role, email) VALUES
('student1', 'student123', 'student', 'student1@school.com'),
('student2', 'student123', 'student', 'student2@school.com'),
('student3', 'student123', 'student', 'student3@school.com'),
('student4', 'student123', 'student', 'student4@school.com'),
('student5', 'student123', 'student', 'student5@school.com');

-- Insert Student Details
INSERT INTO students (name, email, teacher_id, user_id) VALUES
('Raj Kumar', 'raj@school.com', 1, 3),
('Priya Singh', 'priya@school.com', 1, 4),
('Arjun Patel', 'arjun@school.com', 1, 5),
('Sneha Sharma', 'sneha@school.com', 2, 6),
('Vikram Singh', 'vikram@school.com', 2, 7);

-- Insert Subjects
INSERT INTO subjects (name, teacher_id) VALUES
('Mathematics', 1),
('Science', 1),
('English', 1),
('History', 2),
('Geography', 2);

-- Insert Student-Subject Enrollments
INSERT INTO student_subject_enrollment (student_id, subject_id) VALUES
(1, 1), (1, 2), (1, 3),
(2, 1), (2, 2), (2, 3),
(3, 1), (3, 2), (3, 3),
(4, 4), (4, 5),
(5, 4), (5, 5);

-- Insert Sample Attendance Records
INSERT INTO attendance (student_id, subject_id, date, status) VALUES
(1, 1, '2024-11-01', 'Present'),
(1, 1, '2024-11-02', 'Present'),
(1, 1, '2024-11-03', 'Absent'),
(1, 1, '2024-11-04', 'Present'),
(1, 1, '2024-11-05', 'Present'),
(1, 2, '2024-11-01', 'Present'),
(1, 2, '2024-11-02', 'Present'),
(1, 2, '2024-11-03', 'Present'),
(1, 2, '2024-11-04', 'Absent'),
(1, 2, '2024-11-05', 'Present'),
(1, 3, '2024-11-01', 'Present'),
(1, 3, '2024-11-02', 'Absent'),
(1, 3, '2024-11-03', 'Present'),
(1, 3, '2024-11-04', 'Present'),
(1, 3, '2024-11-05', 'Present'),
(2, 1, '2024-11-01', 'Present'),
(2, 1, '2024-11-02', 'Absent'),
(2, 1, '2024-11-03', 'Present'),
(2, 1, '2024-11-04', 'Present'),
(2, 1, '2024-11-05', 'Present'),
(2, 2, '2024-11-01', 'Absent'),
(2, 2, '2024-11-02', 'Absent'),
(2, 2, '2024-11-03', 'Present'),
(2, 2, '2024-11-04', 'Present'),
(2, 2, '2024-11-05', 'Present'),
(2, 3, '2024-11-01', 'Present'),
(2, 3, '2024-11-02', 'Present'),
(2, 3, '2024-11-03', 'Absent'),
(2, 3, '2024-11-04', 'Present'),
(2, 3, '2024-11-05', 'Present'),
(3, 1, '2024-11-01', 'Absent'),
(3, 1, '2024-11-02', 'Absent'),
(3, 1, '2024-11-03', 'Present'),
(3, 1, '2024-11-04', 'Absent'),
(3, 1, '2024-11-05', 'Present'),
(3, 2, '2024-11-01', 'Absent'),
(3, 2, '2024-11-02', 'Absent'),
(3, 2, '2024-11-03', 'Present'),
(3, 2, '2024-11-04', 'Absent'),
(3, 2, '2024-11-05', 'Present'),
(3, 3, '2024-11-01', 'Present'),
(3, 3, '2024-11-02', 'Present'),
(3, 3, '2024-11-03', 'Present'),
(3, 3, '2024-11-04', 'Present'),
(3, 3, '2024-11-05', 'Present'),
(4, 4, '2024-11-01', 'Present'),
(4, 4, '2024-11-02', 'Present'),
(4, 4, '2024-11-03', 'Present'),
(4, 4, '2024-11-04', 'Present'),
(4, 4, '2024-11-05', 'Present'),
(4, 5, '2024-11-01', 'Absent'),
(4, 5, '2024-11-02', 'Present'),
(4, 5, '2024-11-03', 'Present'),
(4, 5, '2024-11-04', 'Present'),
(4, 5, '2024-11-05', 'Absent'),
(5, 4, '2024-11-01', 'Present'),
(5, 4, '2024-11-02', 'Absent'),
(5, 4, '2024-11-03', 'Absent'),
(5, 4, '2024-11-04', 'Present'),
(5, 4, '2024-11-05', 'Absent'),
(5, 5, '2024-11-01', 'Present'),
(5, 5, '2024-11-02', 'Present'),
(5, 5, '2024-11-03', 'Present'),
(5, 5, '2024-11-04', 'Present'),
(5, 5, '2024-11-05', 'Present');

-- Create Views for Easy Reporting

-- View: Attendance Percentage per Student per Subject
CREATE VIEW student_attendance_summary AS
SELECT 
    s.student_id,
    s.name,
    sub.subject_id,
    sub.name as subject_name,
    COUNT(a.attendance_id) as total_classes,
    SUM(CASE WHEN a.status = 'Present' THEN 1 ELSE 0 END) as present_count,
    ROUND((SUM(CASE WHEN a.status = 'Present' THEN 1 ELSE 0 END) * 100.0 / COUNT(a.attendance_id)), 2) as attendance_percentage
FROM students s
LEFT JOIN student_subject_enrollment sse ON s.student_id = sse.student_id
LEFT JOIN subjects sub ON sse.subject_id = sub.subject_id
LEFT JOIN attendance a ON s.student_id = a.student_id AND sub.subject_id = a.subject_id
GROUP BY s.student_id, s.name, sub.subject_id, sub.name;

-- View: Students at Risk (< 75% attendance)
CREATE VIEW students_at_risk AS
SELECT 
    s.student_id,
    s.name,
    sub.name as subject_name,
    ROUND((SUM(CASE WHEN a.status = 'Present' THEN 1 ELSE 0 END) * 100.0 / COUNT(a.attendance_id)), 2) as attendance_percentage
FROM students s
LEFT JOIN student_subject_enrollment sse ON s.student_id = sse.student_id
LEFT JOIN subjects sub ON sse.subject_id = sub.subject_id
LEFT JOIN attendance a ON s.student_id = a.student_id AND sub.subject_id = a.subject_id
GROUP BY s.student_id, s.name, sub.name
HAVING attendance_percentage < 75;

-- View: Top Regular Students (>= 90% attendance)
CREATE VIEW top_regular_students AS
SELECT 
    s.student_id,
    s.name,
    sub.name as subject_name,
    ROUND((SUM(CASE WHEN a.status = 'Present' THEN 1 ELSE 0 END) * 100.0 / COUNT(a.attendance_id)), 2) as attendance_percentage
FROM students s
LEFT JOIN student_subject_enrollment sse ON s.student_id = sse.student_id
LEFT JOIN subjects sub ON sse.subject_id = sub.subject_id
LEFT JOIN attendance a ON s.student_id = a.student_id AND sub.subject_id = a.subject_id
GROUP BY s.student_id, s.name, sub.name
HAVING attendance_percentage >= 90
ORDER BY attendance_percentage DESC;
