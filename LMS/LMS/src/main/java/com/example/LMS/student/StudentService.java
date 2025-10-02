package com.example.LMS.student;

import java.util.List;

public interface StudentService {
    List<StudentDto> showStudent();

    String createStudent(StudentDto student);


}
