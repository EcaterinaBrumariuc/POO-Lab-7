CREATE TABLE student (
    id SERIAL PRIMARY KEY,
    year INT NOT NULL,
    faculty VARCHAR(100) NOT NULL,
    person_id INT NOT NULL REFERENCES person(id)
);