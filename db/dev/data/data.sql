SET search_path to library;

-- ============================
-- Reset sequences (optional)
-- ============================
ALTER SEQUENCE author_sid_seq RESTART WITH 1;
ALTER SEQUENCE book_sid_seq RESTART WITH 1;

-- ============================
-- Insert Authors
-- ============================
INSERT INTO author (first_name, last_name) VALUES
('George', 'Orwell'),
('J.K.', 'Rowling'),
('J.R.R.', 'Tolkien'),
('F. Scott', 'Fitzgerald'),
('Leo', 'Tolstoy');

-- ============================
-- Insert Books
-- ============================
INSERT INTO book (title, isbn, publication_date, author_sid) VALUES
('1984', '9780451524935', '1949-06-08', 1),
('Animal Farm', '9780451526342', '1945-08-17', 1),

('Harry Potter and the Philosopher''s Stone', '9780747532699', '1997-06-26', 2),
('Harry Potter and the Chamber of Secrets', '9780747538486', '1998-07-02', 2),

('The Hobbit', '9780261103344', '1937-09-21', 3),
('The Lord of the Rings', '9780261102385', '1954-07-29', 3),

('The Great Gatsby', '9780743273565', '1925-04-10', 4),

('War and Peace', '9780199232765', '1869-01-01', 5),
('Anna Karenina', '9780143035008', '1877-01-01', 5);

