CREATE TABLE IF NOT EXISTS book (
    id    SERIAL PRIMARY KEY,
    isbn  VARCHAR(13)  UNIQUE NOT NULL,
    title VARCHAR(255) NOT NULL,
    author VARCHAR(255) NOT NULL,
    year  INT          NOT NULL CHECK (year >= 1800)
);
