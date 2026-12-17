package com.smartclassroom.backend.controller;

import com.smartclassroom.backend.entity.Announcement;
import com.smartclassroom.backend.entity.Student;
import com.smartclassroom.backend.repository.AnnouncementRepository;
import com.smartclassroom.backend.repository.StudentRepository;
import com.smartclassroom.backend.service.EmailService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/announcements")
@CrossOrigin(origins = "*")
public class AnnouncementController {

    private final AnnouncementRepository repository;
    private final StudentRepository studentRepository;
    private final EmailService emailService;

    public AnnouncementController(
            AnnouncementRepository repository,
            StudentRepository studentRepository,
            EmailService emailService) {

        this.repository = repository;
        this.studentRepository = studentRepository;
        this.emailService = emailService;
    }


    // ==============================
    // GET ALL ANNOUNCEMENTS
    // ==============================

    @GetMapping
    public List<Announcement> getAllAnnouncements() {

        return repository.findAll();
    }


    // ==============================
    // SAVE ANNOUNCEMENT
    // + SEND EMAIL TO ALL STUDENTS
    // ==============================

    @PostMapping
    public Announcement saveAnnouncement(
            @RequestBody Announcement announcement) {

        // 1. Save announcement
        Announcement savedAnnouncement =
                repository.save(announcement);


        // 2. Get all students
        List<Student> students =
                studentRepository.findAll();


        // 3. Send email to every student's parent
        for (Student student : students) {

            if (student.getParentEmail() != null &&
                    !student.getParentEmail().isBlank()) {

                try {

                    emailService.sendAnnouncementEmail(
                            student.getParentEmail(),
                            savedAnnouncement.getTitle(),
                            savedAnnouncement.getDescription()
                    );

                } catch (Exception e) {

                    System.out.println(
                            "Email failed for: "
                            + student.getParentEmail()
                    );

                    e.printStackTrace();
                }
            }
        }


        return savedAnnouncement;
    }


    // ==============================
    // DELETE ANNOUNCEMENT
    // ==============================

    @DeleteMapping("/{id}")
    public void deleteAnnouncement(
            @PathVariable Long id) {

        repository.deleteById(id);
    }

}