CREATE TABLE IF NOT EXISTS copy (
    id      SERIAL PRIMARY KEY,
    book_id INT         NOT NULL REFERENCES book(id) ON DELETE CASCADE,
    barcode VARCHAR(32) UNIQUE NOT NULL,
    status  VARCHAR(16) NOT NULL DEFAULT 'available'
            CHECK (status IN ('available', 'on_loan', 'reserved')),
    version INT         NOT NULL DEFAULT 0
);
