package com.example.University.service;

import com.example.University.entity.University;

public interface UniversityService {
    void create(University university) throws Exception;
    University getById(int id) throws Exception;
}
