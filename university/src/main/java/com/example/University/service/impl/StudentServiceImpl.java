package com.example.University.service.impl;

import com.example.University.entity.Student;
import com.example.University.repository.PersonRepository;
import com.example.University.repository.StudentRepository;
import com.example.University.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private PersonRepository personRepository;

    @Override
    public void create(Student student) throws Exception {

        // validări simple
        if (student.getName() == null || student.getName().length() < 3) {
            throw new Exception("Student name must be at least 3 characters long");
        }

        if (student.getSurname() == null || student.getSurname().length() < 3) {
            throw new Exception("Student surname must be at least 3 characters long");
        }

        if (student.getIdnp() == null || String.valueOf(student.getIdnp()).length() != 13) {
            throw new Exception("IDNP must contain exactly 13 digits");
        }

        if (student.getYear() == null || student.getYear() <= 0) {
            throw new Exception("Year must be a positive number");
        }

        if (student.getFaculty() == null || student.getFaculty().isEmpty()) {
            throw new Exception("Faculty must not be empty");
        }

        // 1) inserăm mai întâi în tabela PERSON
        personRepository.create(student);

        // 2) apoi inserăm în tabela STUDENT (year, faculty, person_id)
        studentRepository.create(student);
    }

    @Override
    public Student getById(int id) throws Exception {
        Student student = studentRepository.getById(id);

        if (student == null) {
            throw new Exception("Student not found with id: " + id);
        }

        return student;
    }

    // ===================== UPDATE =====================
    @Override
    public void update(int id, Student student) throws Exception {
        // verificăm dacă există studentul
        Student existing = studentRepository.getById(id);
        if (existing == null) {
            throw new Exception("Student not found with id: " + id);
        }

        // validări pentru câmpurile care se pot modifica
        if (student.getYear() == null || student.getYear() <= 0) {
            throw new Exception("Year must be a positive number");
        }

        if (student.getFaculty() == null || student.getFaculty().isEmpty()) {
            throw new Exception("Faculty must not be empty");
        }

        // păstrăm același id
        student.setId(id);

        // actualizăm doar tabela STUDENT (year, faculty)
        studentRepository.update(student);
        // dacă vrei, poți adăuga și update în PERSON (nume, prenume, idnp) în PersonRepository
    }

    // ===================== DELETE =====================
    @Override
    public void delete(int id) throws Exception {
        Student existing = studentRepository.getById(id);
        if (existing == null) {
            throw new Exception("Student not found with id: " + id);
        }

        // întâi ștergem studentul din tabela STUDENT
        studentRepository.delete(id);

        // opțional: poți șterge și din PERSON, dacă știi sigur că acea persoană
        // nu mai este folosită în altă parte (ex. profesor)
        // personRepository.delete(id);
    }
}
