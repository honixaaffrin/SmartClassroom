package com.smartclassroom.backend.repository;

import com.smartclassroom.backend.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {

    Student findByRollNo(String rollNo);

}