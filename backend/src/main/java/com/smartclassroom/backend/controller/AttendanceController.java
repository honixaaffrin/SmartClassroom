package com.smartclassroom.backend.controller;

import com.smartclassroom.backend.entity.Attendance;
import com.smartclassroom.backend.repository.AttendanceRepository;
import com.smartclassroom.backend.service.EmailService;

import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/attendance")
@CrossOrigin(origins = "*")
public class AttendanceController {

    private final AttendanceRepository repository;
    private final EmailService emailService;

    public AttendanceController(
            AttendanceRepository repository,
            EmailService emailService) {

        this.repository = repository;
        this.emailService = emailService;
    }


    // ==========================================
    // GET ALL ATTENDANCE
    // ==========================================

    @GetMapping
    public List<Attendance> getAllAttendance() {

        return repository.findAll();
    }


    // ==========================================
    // SAVE / UPDATE ATTENDANCE
    // ==========================================

    @PostMapping
    public Attendance saveAttendance(
            @RequestBody Attendance attendance) {

        // If date is empty, use today's date
        if (attendance.getDate() == null) {

            attendance.setDate(
                    LocalDate.now()
            );
        }


        // Find existing records
        List<Attendance> existingRecords =
                repository.findByStudentNameAndDate(
                        attendance.getStudentName(),
                        attendance.getDate()
                );


        Attendance savedAttendance;


        // ==========================================
        // EXISTING RECORD FOUND
        // ==========================================

        if (!existingRecords.isEmpty()) {

            // Use first existing record
            Attendance existing =
                    existingRecords.get(0);

            String oldStatus =
                    existing.getStatus();


            existing.setStatus(
                    attendance.getStatus()
            );

            existing.setParentEmail(
                    attendance.getParentEmail()
            );


            savedAttendance =
                    repository.save(existing);


            // ======================================
            // SEND EMAIL ONLY WHEN CHANGED TO ABSENT
            // ======================================

            if (
                    "Absent".equalsIgnoreCase(
                            attendance.getStatus()
                    )
                    &&
                    !"Absent".equalsIgnoreCase(
                            oldStatus
                    )
            ) {

                try {

                    emailService.sendAbsentEmail(
                            attendance.getParentEmail(),
                            attendance.getStudentName()
                    );

                } catch (Exception e) {

                    System.out.println(
                            "Email could not be sent: "
                            + e.getMessage()
                    );

                }
            }


            // ======================================
            // REMOVE DUPLICATE OLD RECORDS
            // ======================================

            if (existingRecords.size() > 1) {

                for (int i = 1;
                     i < existingRecords.size();
                     i++) {

                    repository.delete(
                            existingRecords.get(i)
                    );
                }
            }


        }

        // ==========================================
        // NEW RECORD
        // ==========================================

        else {

            savedAttendance =
                    repository.save(attendance);


            // Send email if absent
            if (
                    "Absent".equalsIgnoreCase(
                            attendance.getStatus()
                    )
            ) {

                try {

                    emailService.sendAbsentEmail(
                            attendance.getParentEmail(),
                            attendance.getStudentName()
                    );

                } catch (Exception e) {

                    System.out.println(
                            "Email could not be sent: "
                            + e.getMessage()
                    );

                }
            }
        }


        return savedAttendance;
    }
}