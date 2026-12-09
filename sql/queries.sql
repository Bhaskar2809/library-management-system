USE library_db;

-- 1. Books currently issued, with the borrower (JOIN)
SELECT b.title, m.name, l.issue_date
FROM loans l
JOIN books b ON b.book_id = l.book_id
JOIN members m ON m.member_id = l.member_id
WHERE l.return_date IS NULL
ORDER BY l.issue_date;

-- 2. Books available right now (subquery)
SELECT title FROM books
WHERE book_id NOT IN (SELECT book_id FROM loans WHERE return_date IS NULL);

-- 3. Total loans per member, including members with none (LEFT JOIN, GROUP BY)
SELECT m.name, COUNT(l.loan_id) AS total_loans
FROM members m
LEFT JOIN loans l ON l.member_id = m.member_id
GROUP BY m.member_id, m.name
ORDER BY total_loans DESC;

-- 4. Books borrowed more than once (HAVING)
SELECT b.title, COUNT(*) AS times_borrowed
FROM books b
JOIN loans l ON l.book_id = b.book_id
GROUP BY b.book_id, b.title
HAVING COUNT(*) > 1;
