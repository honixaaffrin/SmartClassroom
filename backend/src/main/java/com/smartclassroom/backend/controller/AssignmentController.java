package com.smartclassroom.backend.controller;

import com.smartclassroom.backend.entity.Assignment;
import com.smartclassroom.backend.entity.Student;
import com.smartclassroom.backend.repository.AssignmentRepository;
import com.smartclassroom.backend.repository.StudentRepository;
import com.smartclassroom.backend.service.EmailService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/assignments")
@CrossOrigin(origins = "*")
public class AssignmentController {

    private final AssignmentRepository assignmentRepository;
    private final StudentRepository studentRepository;
    private final EmailService emailService;


    public AssignmentController(
            AssignmentRepository assignmentRepository,
            StudentRepository studentRepository,
            EmailService emailService) {

        this.assignmentRepository = assignmentRepository;
        this.studentRepository = studentRepository;
        this.emailService = emailService;
    }


    // Get all assignments
    @GetMapping
    public List<Assignment> getAllAssignments() {

        return assignmentRepository.findAll();
    }


    // Save assignment and send email to all parents
    @PostMapping
    public Assignment saveAssignment(
            @RequestBody Assignment assignment) {


        // First save assignment
        Assignment savedAssignment =
                assignmentRepository.save(assignment);


        // Get all students
        List<Student> students =
                studentRepository.findAll();


        // Send assignment email to every parent
        for (Student student : students) {

            String parentEmail =
                    student.getParentEmail();


            if (parentEmail != null &&
                    !parentEmail.isBlank()) {

                try {

                    emailService.sendAssignmentEmail(
                            parentEmail,
                            student.getName(),
                            assignment.getTitle(),
                            assignment.getDescription(),
                            assignment.getDate()
                    );

                } catch (Exception e) {

                    System.out.println(
                            "Assignment email could not be sent to "
                            + parentEmail
                            + ": "
                            + e.getMessage()
                    );
                }
            }
        }


        return savedAssignment;
    }


    // Delete assignment
    @DeleteMapping("/{id}")
    public void deleteAssignment(
            @PathVariable Long id) {

        assignmentRepository.deleteById(id);
    }
}