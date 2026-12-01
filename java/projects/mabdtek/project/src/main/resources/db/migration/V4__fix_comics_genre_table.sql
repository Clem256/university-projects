DROP TABLE comics_genre;

CREATE TABLE comics_genre (
    id SERIAL PRIMARY KEY,
    comics_id VARCHAR(255) NOT NULL REFERENCES comics(ean),
    genre_id INTEGER NOT NULL REFERENCES genre(id)
);
