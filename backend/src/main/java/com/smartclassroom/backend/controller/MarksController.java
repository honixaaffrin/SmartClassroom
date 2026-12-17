package com.smartclassroom.backend.controller;

import com.smartclassroom.backend.entity.Marks;
import com.smartclassroom.backend.entity.Student;
import com.smartclassroom.backend.repository.MarksRepository;
import com.smartclassroom.backend.repository.StudentRepository;
import com.smartclassroom.backend.service.EmailService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/marks")
@CrossOrigin(origins = "*")
public class MarksController {

    private final MarksRepository repository;
    private final StudentRepository studentRepository;
    private final EmailService emailService;

    public MarksController(
            MarksRepository repository,
            StudentRepository studentRepository,
            EmailService emailService) {

        this.repository = repository;
        this.studentRepository = studentRepository;
        this.emailService = emailService;
    }

    // ==============================
    // GET ALL MARKS
    // ==============================

    @GetMapping
    public List<Marks> getAllMarks() {
        return repository.findAll();
    }


    // ==============================
    // SAVE NEW MARKS
    // ==============================

    @PostMapping
    public Marks saveMarks(@RequestBody Marks marks) {

        Marks savedMarks = repository.save(marks);

        Student student =
                studentRepository.findByRollNo(
                        marks.getRollNo()
                );

        if (student != null &&
                student.getParentEmail() != null &&
                !student.getParentEmail().isBlank()) {

            try {

                emailService.sendMarksEmail(
                        student.getParentEmail(),
                        student.getName(),
                        marks.getSubject(),
                        marks.getExam(),
                        marks.getMarks()
                );

                System.out.println(
                        "Marks email sent to "
                        + student.getParentEmail()
                );

            } catch (Exception e) {

                System.out.println(
                        "Marks email could not be sent: "
                        + e.getMessage()
                );
            }
        }

        return savedMarks;
    }


    // ==============================
    // EDIT / UPDATE MARKS
    // ==============================

    @PutMapping("/{id}")
    public Marks updateMarks(
            @PathVariable Long id,
            @RequestBody Marks marks) {

        Marks existingMarks =
                repository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Mark not found"
                                )
                        );

        existingMarks.setRollNo(
                marks.getRollNo()
        );

        existingMarks.setStudentName(
                marks.getStudentName()
        );

        existingMarks.setSubject(
                marks.getSubject()
        );

        existingMarks.setExam(
                marks.getExam()
        );

        existingMarks.setMarks(
                marks.getMarks()
        );

        return repository.save(existingMarks);
    }


    // ==============================
    // DELETE MARKS
    // ==============================

    @DeleteMapping("/{id}")
    public void deleteMarks(
            @PathVariable Long id) {

        if (!repository.existsById(id)) {

            throw new RuntimeException(
                    "Mark not found"
            );
        }

        repository.deleteById(id);
    }
}