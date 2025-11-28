package com.example.University.service.impl;

import com.example.University.entity.University;
import com.example.University.repository.UniversityRepository;
import com.example.University.service.UniversityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UniversityServiceImpl implements UniversityService {

    @Autowired
    private UniversityRepository universityRepository;

    @Override
    public void create(University university) throws Exception {

        if (university.getName() == null || university.getName().length() < 3) {
            throw new Exception("University name must be at least 3 characters long");
        }

        if (university.getAdress() == null || university.getAdress().length() < 5) {
            throw new Exception("Address must contain at least 5 characters");
        }

        if (university.getEmail() == null || !university.getEmail().contains("@")) {
            throw new Exception("Email must be valid");
        }

        universityRepository.create(university);
    }

    @Override
    public University getById(int id) throws Exception {
        University university = universityRepository.getById(id);

        if (university == null) {
            throw new Exception("University not found with id: " + id);
        }

        return university;
    }
}
