CREATE DATABASE IF NOT EXISTS library_db;
USE library_db;

DROP TABLE IF EXISTS loans;
DROP TABLE IF EXISTS books;
DROP TABLE IF EXISTS members;

CREATE TABLE members (
    member_id INT PRIMARY KEY,
    name      VARCHAR(100) NOT NULL,
    role      VARCHAR(10)  NOT NULL CHECK (role IN ('STUDENT', 'FACULTY'))
);

CREATE TABLE books (
    book_id INT PRIMARY KEY,
    title   VARCHAR(150) NOT NULL,
    author  VARCHAR(100) NOT NULL
);

CREATE TABLE loans (
    loan_id     INT PRIMARY KEY AUTO_INCREMENT,
    book_id     INT  NOT NULL,
    member_id   INT  NOT NULL,
    issue_date  DATE NOT NULL,
    return_date DATE,
    FOREIGN KEY (book_id)   REFERENCES books(book_id),
    FOREIGN KEY (member_id) REFERENCES members(member_id)
);

INSERT INTO members VALUES
    (1, 'Asha', 'STUDENT'), (2, 'Ravi', 'STUDENT'), (3, 'Dr. Meena', 'FACULTY');

INSERT INTO books VALUES
    (101, 'Java Basics', 'K. Rao'), (102, 'Data Structures', 'S. Iyer'),
    (103, 'Database Systems', 'P. Nair'), (104, 'Operating Systems', 'M. Das');

INSERT INTO loans (book_id, member_id, issue_date, return_date) VALUES
    (101, 1, '2026-11-02', '2026-11-12'), (102, 1, '2026-11-20', NULL),
    (103, 3, '2026-12-01', NULL),         (101, 2, '2026-11-15', '2026-11-25');
