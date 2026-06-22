CREATE TABLE IF NOT EXISTS fine (
    id           SERIAL  PRIMARY KEY,
    loan_id      INT     NOT NULL REFERENCES loan(id) ON DELETE CASCADE,
    amount_minor INT     NOT NULL CHECK (amount_minor >= 0),
    paid         BOOLEAN NOT NULL DEFAULT FALSE
);
