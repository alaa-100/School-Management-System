CREATE DATABASE school_db;
USE school_db;

CREATE TABLE students (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    email VARCHAR(100),
    age INT
);

CREATE TABLE teachers (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    specialization VARCHAR(100)
);

CREATE TABLE subjects (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    teacher_id INT,
    FOREIGN KEY (teacher_id) REFERENCES teachers(id)
);

CREATE TABLE enrollments (
    id INT AUTO_INCREMENT PRIMARY KEY,
    student_id INT,
    subject_id INT,
    FOREIGN KEY (student_id) REFERENCES students(id),
    FOREIGN KEY (subject_id) REFERENCES subjects(id)
);

CREATE TABLE grades (
    id INT AUTO_INCREMENT PRIMARY KEY,
    enrollment_id INT,
    grade VARCHAR(2),
    FOREIGN KEY (enrollment_id) REFERENCES enrollments(id)
);


INSERT INTO students (name, email, age) VALUES
('John Doe', 'john.doe@gmail.com', 20),
('Alice Smith', 'alice.smith@gmail.com', 19),
('Michael Brown', 'michael.brown@gmail.com', 21),
('Emily Davis', 'emily.davis@gmail.com', 22);

INSERT INTO teachers (name, specialization) VALUES
('Robert Wilson', 'Mathematics'),
('Sarah Johnson', 'Computer Science'),
('David Miller', 'Physics');

INSERT INTO subjects (name, teacher_id) VALUES
('Algebra', 1),
('Data Structures', 2),
('Operating Systems', 2),
('Quantum Physics', 3);

INSERT INTO enrollments (student_id, subject_id) VALUES
(1, 1),
(1, 2),
(2, 2),
(2, 3),
(3, 4),
(4, 1);

INSERT INTO grades (enrollment_id, grade) VALUES
(1, 'A'),
(2, 'B'),
(3, 'A'),
(4, 'B'),
(5, 'A'),
(6, 'C');
