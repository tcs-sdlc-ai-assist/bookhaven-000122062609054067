CREATE TABLE IF NOT EXISTS loan (
    id          SERIAL PRIMARY KEY,
    copy_id     INT    NOT NULL REFERENCES copy(id) ON DELETE CASCADE,
    member_id   BIGINT NOT NULL,
    borrowed_at DATE   NOT NULL,
    due_at      DATE   NOT NULL,
    returned_at DATE,
    CONSTRAINT loan_copy_active UNIQUE (copy_id, returned_at)
);
