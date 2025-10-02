package com.example.LMS.student;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {
    @Autowired(required = true)
    StudentService studentService;

    @CrossOrigin(origins = "http://localhost:5500")
    @GetMapping("students")
    public List<StudentDto> getAllStudent() {
        return studentService.showStudent();
    }

    @CrossOrigin(origins = "http://localhost:5500")
    @PostMapping("students")
    public String createStudent(@RequestBody StudentDto student) {
        return studentService.createStudent(student);
    }


}
