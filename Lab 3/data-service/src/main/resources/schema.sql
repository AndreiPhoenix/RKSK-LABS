CREATE TABLE IF NOT EXISTS user_event (
    id BIGSERIAL PRIMARY KEY,
    event_type VARCHAR(255) NOT NULL,
    event_time TIMESTAMP NOT NULL
);

CREATE INDEX IF NOT EXISTS idx_userevent_time ON user_event(event_time);
CREATE INDEX IF NOT EXISTS idx_userevent_type ON user_event(event_type);