CREATE TABLE faculty (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    universityId INT NOT NULL,
     CONSTRAINT fk_student_id FOREIGN KEY(universityId) REFERENCES university(id)

);