CREATE INDEX IF NOT EXISTS idx_copy_book_id       ON copy(book_id);
CREATE INDEX IF NOT EXISTS idx_loan_copy_id       ON loan(copy_id);
CREATE INDEX IF NOT EXISTS idx_loan_member_id     ON loan(member_id);
CREATE INDEX IF NOT EXISTS idx_hold_book_id_queued ON hold(book_id, queued_at);
CREATE INDEX IF NOT EXISTS idx_fine_loan_id       ON fine(loan_id);
CREATE INDEX IF NOT EXISTS idx_roles_user_id      ON roles(user_id);
