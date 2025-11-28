package com.example.University.controller;

import com.example.University.entity.University;
import com.example.University.service.UniversityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/universities")
public class UniversityController {

    @Autowired
    private UniversityService universityService;

    @PostMapping
    public ResponseEntity<Map<String, Object>> create(@RequestBody University university) {

        Map<String, Object> map = new HashMap<>();

        try {
            universityService.create(university);

            map.put("id", university.getId());
            map.put("name", university.getName());
            map.put("adress", university.getAdress());
            map.put("email", university.getEmail());
            map.put("website", university.getWebsite());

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
            University university = universityService.getById(id);

            map.put("id", university.getId());
            map.put("name", university.getName());
            map.put("adress", university.getAdress());
            map.put("email", university.getEmail());
            map.put("website", university.getWebsite());

            return ResponseEntity.ok(map);

        } catch (Exception e) {
            map.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(map);
        }
    }
}
