package com.smartclassroom.backend.controller;

import com.smartclassroom.backend.entity.Student;
import com.smartclassroom.backend.repository.StudentRepository;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "*")
public class StudentController {

    private final StudentRepository repository;

    public StudentController(StudentRepository repository) {
        this.repository = repository;
    }

    // Get all students
    @GetMapping
    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    // Add student
    @PostMapping
    public Student addStudent(@RequestBody Student student) {
        return repository.save(student);
    }

    // Update student
    @PutMapping("/{id}")
    public Student updateStudent(
            @PathVariable Long id,
            @RequestBody Student student) {

        Student existingStudent =
                repository.findById(id).orElseThrow();

        existingStudent.setRollNo(student.getRollNo());
        existingStudent.setName(student.getName());
        existingStudent.setParentEmail(student.getParentEmail());

        return repository.save(existingStudent);
    }

    // Delete student
    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable Long id) {
        repository.deleteById(id);
    }
}