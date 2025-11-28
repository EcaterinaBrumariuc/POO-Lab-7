package com.example.University.repository;

import com.example.University.entity.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class StudentRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // CREATE – inserează în tabela student (id, year, faculty, person_id)
    public void create(Student student) {
        String sql = "INSERT INTO student (id, year, faculty, person_id) " +
                "VALUES (?, ?, ?, ?)";

        jdbcTemplate.update(sql,
                student.getId(),      // id din tabela student
                student.getYear(),    // year
                student.getFaculty(), // faculty
                student.getId()       // person_id = id-ul din person
        );
    }

    // READ – cu JOIN între student și person
    public Student getById(int id) {
        String sql =
                "SELECT s.id, s.year, s.faculty, " +
                        "       p.name, p.surname, p.idnp " +
                        "FROM student s " +
                        "JOIN person p ON s.person_id = p.id " +
                        "WHERE s.id = ?";

        return jdbcTemplate.queryForObject(sql, (rs, rowNum) -> {
            Student student = new Student();

            // câmpuri din Person
            student.setId(rs.getInt("id"));
            student.setName(rs.getString("name"));
            student.setSurname(rs.getString("surname"));
            student.setIdnp(rs.getLong("idnp"));

            // câmpuri din Student
            student.setYear(rs.getInt("year"));
            student.setFaculty(rs.getString("faculty"));

            return student;
        }, id);
    }

    // UPDATE – modifică doar câmpurile specifice studentului (year, faculty)
    public void update(Student student) {
        String sql = "UPDATE student SET year = ?, faculty = ? WHERE id = ?";

        jdbcTemplate.update(sql,
                student.getYear(),
                student.getFaculty(),
                student.getId()
        );
    }

    // DELETE – șterge studentul din tabela student
    public void delete(int id) {
        String sql = "DELETE FROM student WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }
}
