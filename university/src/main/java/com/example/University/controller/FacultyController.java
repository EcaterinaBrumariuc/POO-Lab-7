package com.example.University.controller;

import com.example.University.entity.Faculty;
import com.example.University.service.FacultyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/faculties")
public class FacultyController {

    @Autowired
    private FacultyService facultyService;

    @PostMapping
    public ResponseEntity<Map<String, Object>> create(@RequestBody Faculty faculty) {

        Map<String, Object> map = new HashMap<>();

        try {
            facultyService.create(faculty);

            map.put("id", faculty.getId());
            map.put("name", faculty.getName());
            map.put("universityId", faculty.getUniversityId());

            return ResponseEntity.status(HttpStatus.CREATED).body(map);

        } catch (Exception e) {
            map.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(map);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getById(@PathVariable int id) {

        Map<String, Object> map = new HashMap<>();

        try {
            Faculty faculty = facultyService.getById(id);

            map.put("id", faculty.getId());
            map.put("name", faculty.getName());
            map.put("universityId", faculty.getUniversityId());

            return ResponseEntity.ok(map);

        } catch (Exception e) {
            map.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(map);
        }
    }
}
