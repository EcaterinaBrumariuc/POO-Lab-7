CREATE TABLE professor (
    id SERIAL PRIMARY KEY,
    experience INT NOT NULL,
    course VARCHAR(100) NOT NULL,
    person_id INT NOT NULL,
    CONSTRAINT fk_person_id FOREIGN KEY(person_id) REFERENCES person(id)
);