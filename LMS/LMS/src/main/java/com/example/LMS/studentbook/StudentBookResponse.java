package com.example.LMS.studentbook;

import com.example.LMS.book.BookDto;
import com.example.LMS.student.StudentDto;

import java.util.List;

public class StudentBookResponse {
    public StudentDto students;
    public List<BookDto> books;

    public StudentDto getStudents() {
        return students;
    }

    public void setStudents(StudentDto students) {
        this.students = students;
    }

    public List<BookDto> getBooks() {
        return books;
    }

    public void setBooks(List<BookDto> books) {
        this.books = books;
    }
}
