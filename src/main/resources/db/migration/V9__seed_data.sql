-- ============================================================
-- V9: Seed demo data for BookHaven
-- All PII is obviously fake / for development only.
-- ============================================================

-- -------------------------------------------------------
-- 1. Users
-- -------------------------------------------------------
INSERT INTO users (name, email, password, status, created_at, updated_at)
VALUES
    ('Admin User',  'admin@bookhaven.com',  '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'ACTIVE',   '2024-01-01 00:00:00+00', '2024-01-01 00:00:00+00'),
    ('Staff User',  'staff@bookhaven.com',  '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'ACTIVE',   '2024-01-02 00:00:00+00', '2024-01-02 00:00:00+00'),
    ('Alice Member','member1@example.com',  '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'ACTIVE',   '2024-02-01 00:00:00+00', '2024-02-01 00:00:00+00'),
    ('Bob Member',  'member2@example.com',  '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'ACTIVE',   '2024-02-15 00:00:00+00', '2024-02-15 00:00:00+00'),
    ('Carol Member','member3@example.com',  '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'INACTIVE', '2024-03-01 00:00:00+00', '2024-03-01 00:00:00+00');

-- -------------------------------------------------------
-- 2. Roles
-- -------------------------------------------------------
INSERT INTO roles (user_id, role)
VALUES
    (1, 'STAFF'),
    (1, 'MEMBER'),
    (2, 'STAFF'),
    (3, 'MEMBER'),
    (4, 'MEMBER'),
    (5, 'MEMBER');

-- -------------------------------------------------------
-- 3. Books
-- -------------------------------------------------------
INSERT INTO book (isbn, title, author, year)
VALUES
    ('9780061120084', 'To Kill a Mockingbird',          'Harper Lee',           1960),
    ('9780451524935', 'Nineteen Eighty-Four',            'George Orwell',        1949),
    ('9780743273565', 'The Great Gatsby',                'F. Scott Fitzgerald',  1925),
    ('9780316769488', 'The Catcher in the Rye',          'J.D. Salinger',        1951),
    ('9780140449136', 'Crime and Punishment',             'Fyodor Dostoevsky',    1866);

-- -------------------------------------------------------
-- 4. Copies  (2 per book = 10 total)
-- -------------------------------------------------------
INSERT INTO copy (book_id, barcode, status, version)
VALUES
    (1, 'BH-MOCK-001', 'available', 0),
    (1, 'BH-MOCK-002', 'on_loan',   0),
    (2, 'BH-1984-001', 'available', 0),
    (2, 'BH-1984-002', 'on_loan',   0),
    (3, 'BH-GATS-001', 'reserved',  0),
    (3, 'BH-GATS-002', 'available', 0),
    (4, 'BH-CTCH-001', 'on_loan',   0),
    (4, 'BH-CTCH-002', 'available', 0),
    (5, 'BH-CRIM-001', 'reserved',  0),
    (5, 'BH-CRIM-002', 'available', 0);

-- -------------------------------------------------------
-- 5. Loans  (3 active, 1 returned — at least 1 overdue)
-- -------------------------------------------------------
-- Loan 1: Alice borrows copy 2 (Mockingbird) — OVERDUE (due 2024-05-25, before 2024-06-10)
INSERT INTO loan (copy_id, member_id, borrowed_at, due_at, returned_at)
VALUES
    (2, 3, '2024-05-11', '2024-05-25', NULL);

-- Loan 2: Bob borrows copy 4 (1984) — active, not yet due
INSERT INTO loan (copy_id, member_id, borrowed_at, due_at, returned_at)
VALUES
    (4, 4, '2024-06-01', '2024-06-15', NULL);

-- Loan 3: Alice borrows copy 7 (Catcher) — active, not yet due
INSERT INTO loan (copy_id, member_id, borrowed_at, due_at, returned_at)
VALUES
    (7, 3, '2024-06-03', '2024-06-17', NULL);

-- Loan 4: Bob borrowed & returned copy 8 (Catcher) — used for fines
INSERT INTO loan (copy_id, member_id, borrowed_at, due_at, returned_at)
VALUES
    (8, 4, '2024-04-01', '2024-04-15', '2024-04-20');

-- -------------------------------------------------------
-- 6. Holds  (2 active)
-- -------------------------------------------------------
INSERT INTO hold (book_id, member_id, queued_at, status)
VALUES
    (3, 3, '2024-06-05 10:00:00+00', 'active'),
    (5, 4, '2024-06-07 14:30:00+00', 'active');

-- -------------------------------------------------------
-- 7. Fines
-- -------------------------------------------------------
-- Paid fine on returned loan 4 (Bob's late return)
INSERT INTO fine (loan_id, amount_minor, paid)
VALUES
    (4, 500, TRUE);

-- Unpaid fine on overdue loan 1 (Alice's overdue Mockingbird)
INSERT INTO fine (loan_id, amount_minor, paid)
VALUES
    (1, 250, FALSE);
