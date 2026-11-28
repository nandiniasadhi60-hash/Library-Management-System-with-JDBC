
-- ==========================================
-- Library Management System
-- Database: library_db
-- ==========================================

CREATE DATABASE IF NOT EXISTS library_db;

USE library_db;

-- ==========================================
-- 1. Books Table
-- ==========================================

CREATE TABLE IF NOT EXISTS books (
    book_id INT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(150) NOT NULL,
    author VARCHAR(100) NOT NULL,
    category VARCHAR(100),
    quantity INT NOT NULL DEFAULT 0
);

-- ==========================================
-- 2. Members Table
-- ==========================================

CREATE TABLE IF NOT EXISTS members (
    member_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100),
    phone VARCHAR(20)
);

-- ==========================================
-- 3. Borrow Records Table
-- ==========================================

CREATE TABLE IF NOT EXISTS borrow_records (
    record_id INT PRIMARY KEY AUTO_INCREMENT,
    book_id INT NOT NULL,
    member_id INT NOT NULL,
    borrow_date DATE NOT NULL,
    return_date DATE DEFAULT NULL,

    FOREIGN KEY (book_id)
        REFERENCES books(book_id),

    FOREIGN KEY (member_id)
        REFERENCES members(member_id)
);

-- ==========================================
-- Sample Book Data
-- ==========================================

INSERT INTO books (title, author, category, quantity)
VALUES
('Python Programming', 'John Smith', 'Programming', 5),
('Java Programming', 'James Gosling', 'Programming', 3),
('Database Management Systems', 'Raghu Ramakrishnan', 'Database', 4);

-- ==========================================
-- Sample Member Data
-- ==========================================

INSERT INTO members (name, email, phone)
VALUES
('Nandini', 'nandini@example.com', '9876543210'),
('Pavani', 'pavani@example.com', '9876501234');

-- ==========================================
-- Display Tables
-- ==========================================

SHOW TABLES;

SELECT * FROM books;

SELECT * FROM members;
