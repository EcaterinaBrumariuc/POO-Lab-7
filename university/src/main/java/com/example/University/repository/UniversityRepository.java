package com.example.University.repository;

import com.example.University.entity.University;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class UniversityRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // CREATE
    public void create(University university) {

        String sql = "INSERT INTO university (id, name, adress, email, website) " +
                "VALUES (?, ?, ?, ?, ?)";

        jdbcTemplate.update(sql,
                university.getId(),
                university.getName(),
                university.getAdress(),
                university.getEmail(),
                university.getWebsite()
        );
    }

    // READ - GET BY ID
    public University getById(int id) {

        String sql = "SELECT * FROM university WHERE id = ?";

        University uni = jdbcTemplate.queryForObject(sql, (rs, rowNum) -> {
            University u = new University();

            u.setId(rs.getInt("id"));
            u.setName(rs.getString("name"));
            u.setAdress(rs.getString("adress"));
            u.setEmail(rs.getString("email"));
            u.setWebsite(rs.getString("website"));

            return u;
        }, id);

        return uni;
    }
}
