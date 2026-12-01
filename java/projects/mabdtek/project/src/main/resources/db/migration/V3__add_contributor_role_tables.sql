CREATE TABLE contributor_role (
    id SERIAL PRIMARY KEY,
    contributor_id INTEGER NOT NULL REFERENCES contributor(id),
    role VARCHAR(255) NOT NULL
);

CREATE TABLE comics_contributor_role (
    id SERIAL PRIMARY KEY,
    contributorrole_id INTEGER NOT NULL REFERENCES contributor_role(id),
    comics_id VARCHAR(255) NOT NULL REFERENCES comics(ean)
);
