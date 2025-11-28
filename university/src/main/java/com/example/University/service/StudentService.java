package com.example.University.service;

import com.example.University.entity.Student;

public interface StudentService {
    void create(Student student) throws Exception;
    Student getById(int id) throws Exception;

    void update(int id, Student student) throws Exception;  // UPDATE
    void delete(int id) throws Exception;                  // DELETE
}
