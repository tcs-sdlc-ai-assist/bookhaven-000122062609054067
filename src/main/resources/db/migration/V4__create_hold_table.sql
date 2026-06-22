CREATE TABLE IF NOT EXISTS hold (
    id        SERIAL PRIMARY KEY,
    book_id   INT         NOT NULL REFERENCES book(id) ON DELETE CASCADE,
    member_id BIGINT      NOT NULL,
    queued_at TIMESTAMPTZ NOT NULL DEFAULT now(),
    status    VARCHAR(16) NOT NULL DEFAULT 'active'
              CHECK (status IN ('active', 'fulfilled', 'cancelled'))
);
