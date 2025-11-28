package com.example.University.repository;

import com.example.University.entity.Person;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class PersonRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // ===================== CREATE =====================
    public void create(Person person) {
        String sql = "INSERT INTO person (id, name, surname, idnp) VALUES (?, ?, ?, ?)";

        jdbcTemplate.update(sql,
                person.getId(),
                person.getName(),
                person.getSurname(),
                person.getIdnp()
        );
    }

    // ===================== READ =====================
    public Person getById(int id) {
        String sql = "SELECT * FROM person WHERE id = ?";

        return jdbcTemplate.queryForObject(sql, (rs, rowNum) -> {
            Person p = new Person();
            p.setId(rs.getInt("id"));
            p.setName(rs.getString("name"));
            p.setSurname(rs.getString("surname"));
            p.setIdnp(rs.getLong("idnp"));
            return p;
        }, id);
    }

    // ===================== UPDATE =====================
    public void update(Person person) {
        String sql = "UPDATE person SET name = ?, surname = ?, idnp = ? WHERE id = ?";

        jdbcTemplate.update(sql,
                person.getName(),
                person.getSurname(),
                person.getIdnp(),
                person.getId()
        );
    }

    // ===================== DELETE =====================
    public void delete(int id) {
        String sql = "DELETE FROM person WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }
}
