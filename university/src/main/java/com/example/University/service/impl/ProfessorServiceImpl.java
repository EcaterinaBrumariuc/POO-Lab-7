package com.example.University.service.impl;

import com.example.University.entity.Professor;
import com.example.University.repository.ProfessorRepository;
import com.example.University.service.ProfessorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProfessorServiceImpl implements ProfessorService {

    @Autowired
    private ProfessorRepository professorRepository;

    @Override
    public void create(Professor professor) throws Exception {

        // validări simple
        if (professor.getCourse() == null || professor.getCourse().length() < 3) {
            throw new Exception("Course name must be at least 3 characters long");
        }

        if (professor.getExperience() == null || professor.getExperience() < 0) {
            throw new Exception("Experience must be a positive number");
        }

        // ID-ul profesorului = ID-ul din Person (moștenire)
        if (professor.getId() == null) {
            throw new Exception("Professor must have a valid person ID");
        }

        // aici presupunem că persoana există deja în tabela person
        professorRepository.create(professor);
    }

    @Override
    public Professor getById(int id) throws Exception {
        Professor professor = professorRepository.getById(id);

        if (professor == null) {
            throw new Exception("Professor not found with id: " + id);
        }

        return professor;
    }

    // ===================== UPDATE =====================
    @Override
    public void update(int id, Professor professor) throws Exception {
        // verificăm dacă există profesorul
        Professor existing = professorRepository.getById(id);
        if (existing == null) {
            throw new Exception("Professor not found with id: " + id);
        }

        // validăm câmpurile care pot fi modificate
        if (professor.getCourse() == null || professor.getCourse().length() < 3) {
            throw new Exception("Course name must be at least 3 characters long");
        }

        if (professor.getExperience() == null || professor.getExperience() < 0) {
            throw new Exception("Experience must be a positive number");
        }

        // păstrăm același id
        professor.setId(id);

        // actualizăm doar datele specifice profesorului (experience, course)
        professorRepository.update(professor);
    }

    // ===================== DELETE =====================
    @Override
    public void delete(int id) throws Exception {
        Professor existing = professorRepository.getById(id);
        if (existing == null) {
            throw new Exception("Professor not found with id: " + id);
        }

        // ștergem profesorul din tabela professor
        professorRepository.delete(id);

        // dacă vrei să ștergi și persoana corespunzătoare, o faci din PersonService/Repository,
        // dar doar dacă ești sigură că nu mai este folosită și în altă parte (ex. ca student)
    }
}
