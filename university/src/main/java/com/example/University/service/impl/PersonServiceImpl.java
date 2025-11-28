package com.example.University.service.impl;

import com.example.University.entity.Person;
import com.example.University.repository.PersonRepository;
import com.example.University.service.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PersonServiceImpl implements PersonService {

    @Autowired
    private PersonRepository personRepository;

    // ===================== CREATE =====================
    @Override
    public void create(Person person) throws Exception {

        if (person.getName() == null || person.getName().length() < 3) {
            throw new Exception("Person name must be at least 3 characters long");
        }

        if (person.getSurname() == null || person.getSurname().length() < 3) {
            throw new Exception("Person surname must be at least 3 characters long");
        }

        if (person.getIdnp() == null || String.valueOf(person.getIdnp()).length() != 13) {
            throw new Exception("IDNP must contain exactly 13 digits");
        }

        personRepository.create(person);
    }

    // ===================== READ =====================
    @Override
    public Person getById(int id) throws Exception {
        Person person = personRepository.getById(id);

        if (person == null) {
            throw new Exception("Person not found with id: " + id);
        }

        return person;
    }

    // ===================== UPDATE =====================
    @Override
    public void update(int id, Person person) throws Exception {
        // verificăm dacă persoana există
        Person existing = personRepository.getById(id);
        if (existing == null) {
            throw new Exception("Person not found with id: " + id);
        }

        // validări
        if (person.getName() == null || person.getName().length() < 3) {
            throw new Exception("Person name must be at least 3 characters long");
        }

        if (person.getSurname() == null || person.getSurname().length() < 3) {
            throw new Exception("Person surname must be at least 3 characters long");
        }

        if (person.getIdnp() == null || String.valueOf(person.getIdnp()).length() != 13) {
            throw new Exception("IDNP must contain exactly 13 digits");
        }

        // păstrăm același id
        person.setId(id);

        // apelăm repository-ul pentru UPDATE
        personRepository.update(person);
    }

    // ===================== DELETE =====================
    @Override
    public void delete(int id) throws Exception {
        Person existing = personRepository.getById(id);
        if (existing == null) {
            throw new Exception("Person not found with id: " + id);
        }

        personRepository.delete(id);
    }
}
