-- SQLite
CREATE TABLE  IF NOT EXISTS  Users(
    id INTEGER PRIMARY KEY,
    email TEXT,
    description TEXT,
    date TEXT
);

INSERT INTO Users (email, description, date) VALUES
    ('anna.kowalska@example.com', 'Konto użytkownika Anny', '2026-01-10'),
    ('jan.nowak@example.com', 'Konto użytkownika Jana', '2026-01-11'),
    ('ewa.wisniewska@example.com', 'Konto użytkowniczki Ewy', '2026-01-12'),
    ('piotr.zielinski@example.com', 'Konto użytkownika Piotra', '2026-01-13'),
    ('maria.wojcik@example.com', 'Konto użytkowniczki Marii', '2026-01-14'),
    ('tomasz.kaminscki@example.com', 'Konto użytkownika Tomasza', '2026-01-15'),
    ('katarzyna.lewandowska@example.com', 'Konto użytkowniczki Katarzyny', '2026-01-16'),
    ('pawel.dabrowski@example.com', 'Konto użytkownika Pawła', '2026-01-17'),
    ('magdalena.kaczmarek@example.com', 'Konto użytkowniczki Magdaleny', '2026-01-18'),
    ('michal.szymanski@example.com', 'Konto użytkownika Michała', '2026-01-19');
