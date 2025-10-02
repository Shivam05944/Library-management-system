package com.example.LMS.studentbook;

import com.example.LMS.book.BookDto;

import java.util.List;

public interface StudentBookService {
    String createJoin(StudentBook studentBook);

    String countBookByStudentId(Integer studentId);

    StudentBookResponse showBookDetailsById(Integer studentId);

    List<BookDto> dueBookDetails(Integer studentId);
}
