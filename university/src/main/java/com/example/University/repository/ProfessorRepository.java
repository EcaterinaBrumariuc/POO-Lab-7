package com.example.University.repository;

import com.example.University.entity.Professor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class ProfessorRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // ===================== CREATE =====================
    public void create(Professor professor) {
        String sql = "INSERT INTO professor (id, experience, course, person_id) " +
                "VALUES (?, ?, ?, ?)";

        jdbcTemplate.update(sql,
                professor.getId(),          // id profesor
                professor.getExperience(),  // experiență
                professor.getCourse(),      // curs
                professor.getId()           // person_id = id din Person
        );
    }

    // ===================== READ (JOIN cu PERSON) =====================
    public Professor getById(int id) {
        String sql =
                "SELECT pr.id, pr.experience, pr.course, " +
                        "       p.name, p.surname, p.idnp " +
                        "FROM professor pr " +
                        "JOIN person p ON pr.person_id = p.id " +
                        "WHERE pr.id = ?";

        return jdbcTemplate.queryForObject(sql, (rs, rowNum) -> {
            Professor prof = new Professor();

            // Person
            prof.setId(rs.getInt("id"));
            prof.setName(rs.getString("name"));
            prof.setSurname(rs.getString("surname"));
            prof.setIdnp(rs.getLong("idnp"));

            // Professor
            prof.setExperience(rs.getInt("experience"));
            prof.setCourse(rs.getString("course"));

            return prof;
        }, id);
    }

    // ===================== UPDATE =====================
    public void update(Professor professor) {
        String sql = "UPDATE professor SET experience = ?, course = ? WHERE id = ?";

        jdbcTemplate.update(sql,
                professor.getExperience(),
                professor.getCourse(),
                professor.getId()
        );
    }

    // ===================== DELETE =====================
    public void delete(int id) {
        String sql = "DELETE FROM professor WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }
}
