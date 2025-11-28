package com.example.University.service;

import com.example.University.entity.Professor;

public interface ProfessorService {

    // CREATE
    void create(Professor professor) throws Exception;

    // READ
    Professor getById(int id) throws Exception;

    // UPDATE
    void update(int id, Professor professor) throws Exception;

    // DELETE
    void delete(int id) throws Exception;
}
