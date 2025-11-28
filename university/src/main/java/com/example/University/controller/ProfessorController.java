package com.example.University.controller;

import com.example.University.entity.Professor;
import com.example.University.service.ProfessorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/professors")
public class ProfessorController {

    @Autowired
    private ProfessorService professorService;

    // ===================== CREATE =====================
    @PostMapping
    public ResponseEntity<Map<String, Object>> create(@RequestBody Professor professor) {

        Map<String, Object> map = new HashMap<>();

        try {
            professorService.create(professor);

            map.put("id", professor.getId());
            map.put("name", professor.getName());
            map.put("surname", professor.getSurname());
            map.put("idnp", professor.getIdnp());
            map.put("experience", professor.getExperience());
            map.put("course", professor.getCourse());

            return ResponseEntity.status(HttpStatus.CREATED).body(map);

        } catch (Exception e) {
            map.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(map);
        }
    }

    // ===================== READ BY ID =====================
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getById(@PathVariable int id) {

        Map<String, Object> map = new HashMap<>();

        try {
            Professor professor = professorService.getById(id);

            map.put("id", professor.getId());
            map.put("name", professor.getName());
            map.put("surname", professor.getSurname());
            map.put("idnp", professor.getIdnp());
            map.put("experience", professor.getExperience());
            map.put("course", professor.getCourse());

            return ResponseEntity.ok(map);

        } catch (Exception e) {
            map.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(map);
        }
    }

    // ===================== UPDATE =====================
    // PUT /api/professors/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> update(@PathVariable int id,
                                                      @RequestBody Professor professor) {

        Map<String, Object> map = new HashMap<>();

        try {
            professorService.update(id, professor);

            map.put("message", "Professor updated successfully");
            map.put("id", id);

            return ResponseEntity.ok(map);

        } catch (Exception e) {
            map.put("error", e.getMessage());
            // poate fi fie date invalide, fie profesor inexistent
            return ResponseEntity.badRequest().body(map);
        }
    }

    // ===================== DELETE =====================
    // DELETE /api/professors/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> delete(@PathVariable int id) {

        Map<String, Object> map = new HashMap<>();

        try {
            professorService.delete(id);

            map.put("message", "Professor deleted successfully");
            map.put("id", id);

            return ResponseEntity.ok(map);

        } catch (Exception e) {
            map.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(map);
        }
    }
}
