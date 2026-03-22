package com.ayush.firstApp;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentService {

    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    public StudentDTO addStudent(CreateStudentRequest request) {
        Student student = new Student(
                request.getName(),
                request.getAge(),
                request.getCollege()
        );
        Student saved = repo.save(student);
        return new StudentDTO(saved.getId(), saved.getName(), saved.getCollege());
    }

    public List<StudentDTO> getAllStudents() {
        return repo.findAll().stream()
                .map(s -> new StudentDTO(s.getId(), s.getName(), s.getCollege()))
                .collect(Collectors.toList());
    }

    public Student getStudentById(int id) {
        return repo.findById(id).orElse(null);
    }

    public void deleteStudent(int id) {
        repo.deleteById(id);
    }

    public Student updateStudent(int id, Student newStudent) {
        Student oldStudent = repo.findById(id).orElse(null);
        if (oldStudent == null) return null;
        oldStudent.setName(newStudent.getName());
        oldStudent.setAge(newStudent.getAge());
        oldStudent.setCollege(newStudent.getCollege());
        return repo.save(oldStudent);
    }
}
