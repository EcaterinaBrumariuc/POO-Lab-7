package com.example.University.service;

import com.example.University.entity.Faculty;

public interface FacultyService {
    void create(Faculty faculty) throws Exception;
    Faculty getById(int id) throws Exception;
}
