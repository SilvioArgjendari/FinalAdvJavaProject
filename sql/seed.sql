-- Seed data for advjava_project
-- Run: mysql -u root -proot advjava_project < seed.sql
-- NOTE: Assumes an admin user already exists (id=1). Does NOT insert any admin.

-- =============================================
-- USERS (standard users, plain-text passwords; app supports legacy login)
-- All passwords: pass123
-- =============================================

INSERT INTO users (name, surname, email, password, type, deleted) VALUES
('Jane',     'Doe',       'jane@example.com',      'pass123',  'standard', false),
('Marcus',   'Aurelius',  'marcus@example.com',     'pass123',  'standard', false),
('Emily',    'Chen',      'emily@example.com',      'pass123',  'standard', false),
('Liam',     'O''Brien',  'liam@example.com',       'pass123',  'standard', false),
('Sofia',    'Rossi',     'sofia@example.com',      'pass123',  'standard', false);

-- Store the IDs of the newly inserted users for reviews
SET @jane   = LAST_INSERT_ID();
SET @marcus = @jane + 1;
SET @emily  = @jane + 2;
SET @liam   = @jane + 3;
SET @sofia  = @jane + 4;

-- =============================================
-- BOOKS (15 books across various genres)
-- =============================================

INSERT INTO books (title, author, publishing_house, publication_year, genre, date_added, synopsis, thumbnail, deleted) VALUES
('The Silent Patient',       'Alex Michaelides',    'Celadon Books',       '2019', 'Thriller',
 '2025-01-10', 'A famous painter shoots her husband and then never speaks again. A psychotherapist becomes obsessed with uncovering her motive.', NULL, false),

('Dune',                     'Frank Herbert',       'Chilton Books',       '1965', 'Science Fiction',
 '2025-01-15', 'Set in the distant future, the saga of young Paul Atreides and the desert planet Arrakis.', NULL, false),

('Pride and Prejudice',      'Jane Austen',         'T. Egerton',          '1813', 'Romance',
 '2025-02-01', 'The turbulent relationship between Elizabeth Bennet and Fitzwilliam Darcy.', NULL, false),

('1984',                     'George Orwell',       'Secker & Warburg',    '1949', 'Dystopian',
 '2025-02-05', 'A haunting vision of a totalitarian future where Big Brother watches every move.', NULL, false),

('The Name of the Wind',     'Patrick Rothfuss',    'DAW Books',           '2007', 'Fantasy',
 '2025-02-10', 'The tale of Kvothe, an adventurer and musician, told from his own perspective.', NULL, false),

('In the Name of the Rose',  'Umberto Eco',         'Bompiani',            '1980', 'Mystery',
 '2025-02-15', 'A medieval monk investigates a series of murders in an Italian abbey.', NULL, false),

('One Hundred Years of Solitude', 'Gabriel Garcia Marquez', 'Harper & Row', '1967', 'Magical Realism',
 '2025-03-01', 'The multi-generational story of the Buendia family in the town of Macondo.', NULL, false),

('The Road',                 'Cormac McCarthy',     'Alfred A. Knopf',     '2006', 'Literary Fiction',
 '2025-03-05', 'A father and son journey through a post-apocalyptic landscape, struggling to survive.', NULL, false),

('Dracula',                  'Bram Stoker',         'Archibald Constable', '1897', 'Horror',
 '2025-03-10', 'The classic tale of Count Dracula and his attempt to move from Transylvania to England.', NULL, false),

('Wolf Hall',                'Hilary Mantel',       'Fourth Estate',       '2009', 'Historical',
 '2025-03-15', 'The rise of Thomas Cromwell in the court of Henry VIII.', NULL, false),

('Lonesome Dove',            'Larry McMurtry',      'Simon & Schuster',    '1985', 'Western',
 '2025-03-20', 'Two retired Texas Rangers embark on an epic cattle drive from Texas to Montana.', NULL, false),

('Norwegian Wood',           'Haruki Murakami',     'Kodansha',            '1987', 'Bildungsroman',
 '2025-04-01', 'A nostalgic story of loss and sexuality set in 1960s Tokyo.', NULL, false),

('The Left Hand of Darkness','Ursula K. Le Guin',   'Ace Books',           '1969', 'Speculative Fiction',
 '2025-04-05', 'An envoy travels to a planet whose inhabitants can change gender.', NULL, false),

('Middlemarch',              'George Eliot',        'William Blackwood',   '1871', 'Realist Literature',
 '2025-04-10', 'A study of provincial life in a fictional English Midlands town.', NULL, false),

('The Handmaid''s Tale',     'Margaret Atwood',     'McClelland & Stewart','1985', 'Dystopian',
 '2025-04-15', 'A dystopian novel set in a totalitarian society where women have lost all rights.', NULL, false);

SET @book1  = LAST_INSERT_ID();
SET @book2  = @book1 + 1;
SET @book3  = @book1 + 2;
SET @book4  = @book1 + 3;
SET @book5  = @book1 + 4;
SET @book6  = @book1 + 5;
SET @book7  = @book1 + 6;
SET @book8  = @book1 + 7;
SET @book9  = @book1 + 8;
SET @book10 = @book1 + 9;
SET @book11 = @book1 + 10;
SET @book12 = @book1 + 11;
SET @book13 = @book1 + 12;
SET @book14 = @book1 + 13;
SET @book15 = @book1 + 14;

-- =============================================
-- REVIEWS (composite PK: reviewer_id, book_id)
-- Only standard users review books (no admin)
-- =============================================

INSERT INTO reviews (reviewer_id, book_id, review_star, comment) VALUES
-- Jane reviews
(@jane, @book1,  5, 'Absolutely gripping from start to finish. The twist left me speechless.'),
(@jane, @book3,  4, 'A timeless classic. Austen''s wit is as sharp as ever.'),
(@jane, @book7,  5, 'A masterpiece of magical realism. Every page is a wonder.'),
(@jane, @book12, 4, 'Beautifully melancholic. Murakami captures loneliness perfectly.'),

-- Marcus reviews
(@marcus, @book2,  5, 'The world-building is unmatched. Herbert created something truly epic.'),
(@marcus, @book4,  5, 'Terrifyingly relevant even today. Everyone should read this.'),
(@marcus, @book5,  4, 'Rothfuss is a master storyteller. Eagerly awaiting the next book.'),
(@marcus, @book8,  3, 'Beautifully written but relentlessly bleak. Not an easy read.'),
(@marcus, @book13, 4, 'A thought-provoking exploration of gender and politics.'),

-- Emily reviews
(@emily, @book1,  4, 'Very well-crafted mystery. Kept me guessing until the end.'),
(@emily, @book3,  5, 'My favourite book of all time. Darcy is unforgettable.'),
(@emily, @book6,  4, 'A brilliant intellectual mystery. Eco''s erudition is astonishing.'),
(@emily, @book9,  3, 'Atmospheric and creepy, though the pacing drags in places.'),
(@emily, @book10, 5, 'Mantel brings Tudor England to vivid, breathing life.'),
(@emily, @book15, 5, 'Chilling and powerful. Atwood is a prophet.'),

-- Liam reviews
(@liam, @book2,  4, 'A dense but rewarding read. The spice must flow!'),
(@liam, @book5,  5, 'One of the best fantasy novels ever written. Period.'),
(@liam, @book8,  4, 'Sparse prose that hits like a punch. McCarthy at his best.'),
(@liam, @book11, 5, 'The greatest western novel ever. Gus and Call are unforgettable.'),
(@liam, @book14, 3, 'Impressive scope but slow in parts. Rewarding if you persist.'),

-- Sofia reviews
(@sofia, @book4,  4, 'Disturbing and brilliant. The ending haunts me still.'),
(@sofia, @book7,  4, 'Lush and surreal. You feel like you''re dreaming while reading.'),
(@sofia, @book9,  4, 'The epistolary format makes it feel so real and unsettling.'),
(@sofia, @book10, 4, 'Rich historical detail. Cromwell comes alive on every page.'),
(@sofia, @book11, 4, 'A sprawling adventure that never loses its heart.'),
(@sofia, @book12, 5, 'Murakami''s most emotionally honest work. I cried.'),
(@sofia, @book15, 4, 'Frightening because it feels so plausible.');