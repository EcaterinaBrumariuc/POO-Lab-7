package com.example.University.service;

import com.example.University.entity.Person;

public interface PersonService {

    // CREATE
    void create(Person person) throws Exception;

    // READ
    Person getById(int id) throws Exception;

    // UPDATE
    void update(int id, Person person) throws Exception;

    // DELETE
    void delete(int id) throws Exception;
}
