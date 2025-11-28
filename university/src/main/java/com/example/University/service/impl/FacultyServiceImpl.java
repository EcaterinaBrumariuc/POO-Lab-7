package com.example.University.service.impl;

import com.example.University.entity.Faculty;
import com.example.University.repository.FacultyRepository;
import com.example.University.service.FacultyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FacultyServiceImpl implements FacultyService {

    @Autowired
    private FacultyRepository facultyRepository;

    @Override
    public void create(Faculty faculty) throws Exception {

        if (faculty.getName() == null || faculty.getName().length() < 3) {
            throw new Exception("Faculty name must be at least 3 characters long");
        }

        if (faculty.getUniversityId() == null) {
            throw new Exception("Faculty must be associated with a university (universityId cannot be null)");
        }

        facultyRepository.create(faculty);
    }

    @Override
    public Faculty getById(int id) throws Exception {
        Faculty faculty = facultyRepository.getById(id);

        if (faculty == null) {
            throw new Exception("Faculty not found with id: " + id);
        }

        return faculty;
    }
}
