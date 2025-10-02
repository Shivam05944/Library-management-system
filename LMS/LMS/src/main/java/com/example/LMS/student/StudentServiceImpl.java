package com.example.LMS.student;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {
    @Autowired
    private StudentRepo studentRepo;

    @Override
    public List<StudentDto> showStudent() {
        List<Student> stuList = studentRepo.findAll();
        List<StudentDto> stu = new ArrayList<>();
        for (Student studentEntity : stuList) {
            StudentDto s = new StudentDto();
            s.setName(studentEntity.getName());
            s.setSection(studentEntity.getSection());
            s.setId(studentEntity.getId());
            stu.add(s);
        }
        return stu;
    }

    @Override
    public String createStudent(StudentDto student) {
        Student studentEntity = new Student();
        BeanUtils.copyProperties(student, studentEntity);
        studentRepo.save(studentEntity);
        return "Saved successfully";
    }

    public StudentDto getStudentDetailsById(Integer studentId) {
        Student student = studentRepo.findStudentById(studentId);
        StudentDto studentDto = new StudentDto();
        studentDto.setName(student.getName());
        studentDto.setSection(student.getSection());
        studentDto.setId(student.getId());
        return studentDto;
    }
}
