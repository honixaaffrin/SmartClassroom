package com.smartclassroom.backend.service;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    // ==============================
    // ATTENDANCE EMAIL
    // ==============================

    public void sendAbsentEmail(
            String parentEmail,
            String studentName) {

        if (parentEmail == null || parentEmail.isBlank()) {
            return;
        }

        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo(parentEmail);

        message.setFrom("honixaaffrin@gmail.com");

        message.setSubject("Student Attendance Alert");

        message.setText(
                "Dear Parent,\n\n" +
                "This is to inform you that " +
                studentName +
                " was marked absent today.\n\n" +
                "Please make sure your ward attends classes regularly.\n\n" +
                "Regards,\n" +
                "Smart Classroom"
        );

        mailSender.send(message);
    }


    // ==============================
    // MARKS EMAIL
    // ==============================

    public void sendMarksEmail(
            String parentEmail,
            String studentName,
            String subject,
            String exam,
            int marks) {

        if (parentEmail == null || parentEmail.isBlank()) {
            return;
        }

        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo(parentEmail);

        message.setFrom("honixaaffrin@gmail.com");


        String performanceMessage;

        if (marks >= 80) {

            message.setSubject(
                    "Excellent Performance - " + subject
            );

            performanceMessage =
                    "Excellent performance! " +
                    "Please encourage your ward to continue " +
                    "the same effort and aim even higher.";

        } else if (marks >= 60) {

            message.setSubject(
                    "Good Performance - " + subject
            );

            performanceMessage =
                    "Good effort! With a little more practice " +
                    "and regular preparation, your ward can " +
                    "achieve even better marks.";

        } else if (marks >= 40) {

            message.setSubject(
                    "Marks Update - " + subject
            );

            performanceMessage =
                    "Your ward needs to focus more on this subject. " +
                    "Regular practice and revision can help " +
                    "improve the marks.";

        } else {

            message.setSubject(
                    "Study Improvement Required - " + subject
            );

            performanceMessage =
                    "Your ward needs to study more regularly and " +
                    "give extra attention to this subject. " +
                    "Please encourage and support your ward to " +
                    "improve in the next assessment.";
        }


        message.setText(
                "Dear Parent,\n\n" +

                "The marks of your ward have been updated.\n\n" +

                "Student Name: " +
                studentName + "\n" +

                "Subject: " +
                subject + "\n" +

                "Exam: " +
                exam + "\n" +

                "Marks: " +
                marks +
                "/100\n\n" +

                performanceMessage + "\n\n" +

                "Please continue to support and encourage " +
                "your ward in their studies.\n\n" +

                "Regards,\n" +
                "Smart Classroom"
        );

        mailSender.send(message);
    }


    // ==============================
    // ASSIGNMENT EMAIL
    // ==============================

    public void sendAssignmentEmail(
            String parentEmail,
            String studentName,
            String title,
            String description,
            String date) {

        if (parentEmail == null || parentEmail.isBlank()) {
            return;
        }

        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo(parentEmail);

        message.setFrom("honixaaffrin@gmail.com");

        message.setSubject(
                "New Assignment - Smart Classroom"
        );

        message.setText(
                "Dear Parent,\n\n" +

                "A new assignment has been given to your ward.\n\n" +

                "Student Name: " +
                studentName + "\n\n" +

                "Assignment: " +
                title + "\n\n" +

                "Description:\n" +
                description + "\n\n" +

                "Due Date: " +
                date + "\n\n" +

                "Please make sure your ward completes " +
                "the assignment on time.\n\n" +

                "Regards,\n" +
                "Smart Classroom"
        );

        mailSender.send(message);
    }


    // ==============================
    // ANNOUNCEMENT EMAIL
    // ==============================

    public void sendAnnouncementEmail(
            String recipientEmail,
            String title,
            String description) {

        if (recipientEmail == null || recipientEmail.isBlank()) {
            return;
        }

        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo(recipientEmail);

        message.setFrom("honixaaffrin@gmail.com");

        message.setSubject(
                "New Announcement - Smart Classroom"
        );

        message.setText(
                "Dear Parent,\n\n" +

                "A new announcement has been posted by the teacher.\n\n" +

                "Announcement: " +
                title + "\n\n" +

                "Details:\n" +
                description + "\n\n" +

                "Please check the Smart Classroom system " +
                "for more details.\n\n" +

                "Regards,\n" +
                "Smart Classroom"
        );

        mailSender.send(message);
    }

}