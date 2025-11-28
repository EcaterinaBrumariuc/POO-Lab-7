package com.example.University.controller;

import com.example.University.entity.Student;
import com.example.University.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    // ===================== CREATE =====================
    @PostMapping
    public ResponseEntity<Map<String, Object>> create(@RequestBody Student student) {

        Map<String, Object> map = new HashMap<>();

        try {
            studentService.create(student);

            map.put("id", student.getId());
            map.put("name", student.getName());
            map.put("surname", student.getSurname());
            map.put("idnp", student.getIdnp());
            map.put("year", student.getYear());
            map.put("faculty", student.getFaculty());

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
            Student student = studentService.getById(id);

            map.put("id", student.getId());
            map.put("name", student.getName());
            map.put("surname", student.getSurname());
            map.put("idnp", student.getIdnp());
            map.put("year", student.getYear());
            map.put("faculty", student.getFaculty());

            return ResponseEntity.ok(map);

        } catch (Exception e) {
            map.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(map);
        }
    }

    // ===================== UPDATE =====================
    // PUT /api/students/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> update(@PathVariable int id,
                                                      @RequestBody Student student) {

        Map<String, Object> map = new HashMap<>();

        try {
            studentService.update(id, student);

            map.put("message", "Student updated successfully");
            map.put("id", id);

            return ResponseEntity.ok(map);

        } catch (Exception e) {
            map.put("error", e.getMessage());
            // dacă id-ul nu există sau datele sunt invalide
            return ResponseEntity.badRequest().body(map);
        }
    }

    // ===================== DELETE =====================
    // DELETE /api/students/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> delete(@PathVariable int id) {

        Map<String, Object> map = new HashMap<>();

        try {
            studentService.delete(id);

            map.put("message", "Student deleted successfully");
            map.put("id", id);

            return ResponseEntity.ok(map);

        } catch (Exception e) {
            map.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(map);
        }
    }
}
