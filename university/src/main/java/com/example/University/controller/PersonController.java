package com.example.University.controller;

import com.example.University.entity.Person;
import com.example.University.service.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/persons")
public class PersonController {

    @Autowired
    private PersonService personService;

    // ===================== CREATE =====================
    @PostMapping
    public ResponseEntity<Map<String, Object>> create(@RequestBody Person person) {

        Map<String, Object> map = new HashMap<>();

        try {
            personService.create(person);

            map.put("id", person.getId());
            map.put("name", person.getName());
            map.put("surname", person.getSurname());
            map.put("idnp", person.getIdnp());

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
            Person person = personService.getById(id);

            map.put("id", person.getId());
            map.put("name", person.getName());
            map.put("surname", person.getSurname());
            map.put("idnp", person.getIdnp());

            return ResponseEntity.ok(map);

        } catch (Exception e) {
            map.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(map);
        }
    }

    // ===================== UPDATE =====================
    // PUT /api/persons/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> update(@PathVariable int id,
                                                      @RequestBody Person person) {

        Map<String, Object> map = new HashMap<>();

        try {
            personService.update(id, person);

            map.put("message", "Person updated successfully");
            map.put("id", id);

            return ResponseEntity.ok(map);

        } catch (Exception e) {
            map.put("error", e.getMessage());
            // poate fi fie date invalide, fie persoană inexistentă
            return ResponseEntity.badRequest().body(map);
        }
    }

    // ===================== DELETE =====================
    // DELETE /api/persons/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> delete(@PathVariable int id) {

        Map<String, Object> map = new HashMap<>();

        try {
            personService.delete(id);

            map.put("message", "Person deleted successfully");
            map.put("id", id);

            return ResponseEntity.ok(map);

        } catch (Exception e) {
            map.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(map);
        }
    }
}
