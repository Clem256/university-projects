CREATE TABLE read_status (
    id SERIAL PRIMARY KEY,
    user_id INTEGER NOT NULL REFERENCES users(id),
    comics_id VARCHAR(255) NOT NULL REFERENCES comics(ean),
    read BOOLEAN
);
