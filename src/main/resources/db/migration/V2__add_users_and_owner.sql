CREATE TABLE app_users (
    id BIGSERIAL PRIMARY KEY,
    email VARCHAR(255) UNIQUE NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT now()
);

ALTER TABLE urls ADD COLUMN owner_id BIGINT REFERENCES app_users(id);
CREATE INDEX idx_urls_owner_id ON urls (owner_id);