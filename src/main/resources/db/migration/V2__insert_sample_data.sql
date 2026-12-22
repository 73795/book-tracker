
-- Authors
INSERT INTO authors (first_name, last_name)
VALUES
    ('Nizami', 'Ganjavi'),
    ('Samad', 'Vurgun'),
    ('Mikayil', 'Mushfig');

-- Categories
INSERT INTO categories (name)
VALUES
    ('Romantic Poetry'),
    ('Dramatic Poetry'),
    ('Lyric Poetry');

-- Books
INSERT INTO books (title, isbn, publication_year, author_id, category_id)
VALUES
    ('Leyli va Majnun', NULL, NULL, 1, 1),
    ('Vaqif', NULL, NULL, 2, 2),
    ('Yene o bag olaydi', NULL, NULL, 3, 3);
