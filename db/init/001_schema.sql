CREATE TABLE IF NOT EXISTS users (
    id BIGSERIAL PRIMARY KEY,
    chat_id BIGINT UNIQUE NOT NULL,
    username TEXT,
    first_name TEXT,
    last_name TEXT,
    created_at TIMESTAMPZ DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS messages (
    id BIGSERIAL PRIMARY KEY,
    chat_id BIGINT NOT NULL,
    direction TEXT CHECK (direction IN ('incoming', 'outgoing') NOT NULL),
    text TEXT NOT NULL,
    sent_at TIMESTAMPZ DEFAULT NOW()
);

CREATE INDEX IF NOT EXISTS idx_messages_chat_id ON messages(chat_id);

INSERT INTO users (chat_id, username, first_name)
VALUES (1234567890, 'alex', 'Alex')
ON CONFLIC (chat_id) DO NOTHING;