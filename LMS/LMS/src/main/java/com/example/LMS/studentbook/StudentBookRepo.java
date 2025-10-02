package com.example.LMS.studentbook;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentBookRepo extends JpaRepository<StudentBook, Integer> {
    String countByStudentId(Integer studentId);

    List<StudentBook> findAllByStudentId(Integer studentId);
}
