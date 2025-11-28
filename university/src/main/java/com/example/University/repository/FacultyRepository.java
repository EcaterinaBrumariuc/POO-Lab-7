package com.example.University.repository;

import com.example.University.entity.Faculty;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class FacultyRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // CREATE
    public void create(Faculty faculty) {

        String sql = "INSERT INTO faculty (id, name, universityId) VALUES (?, ?, ?)";

        jdbcTemplate.update(sql,
                faculty.getId(),
                faculty.getName(),
                faculty.getUniversityId()
        );
    }

    // READ – GET BY ID
    public Faculty getById(int id) {

        String sql = "SELECT * FROM faculty WHERE id = ?";

        Faculty faculty = jdbcTemplate.queryForObject(sql, (rs, rowNum) -> {

            Faculty f = new Faculty();

            f.setId(rs.getInt("id"));
            f.setName(rs.getString("name"));
            f.setUniversityId(rs.getInt("universityId"));

            return f;
        }, id);

        return faculty;
    }
}
