package com.example.LMS.studentbook;

import com.example.LMS.book.BookDto;
import com.example.LMS.book.BookService;
import com.example.LMS.student.StudentDto;
import com.example.LMS.student.StudentServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class StudentBookServiceImpl implements StudentBookService {
    @Autowired
    private StudentBookRepo studentBookRepo;
    @Autowired
    private StudentServiceImpl studentServiceImpl;
    @Autowired
    private BookService bookService;

    @Override
    public String createJoin(StudentBook studentBook) {
        StudentBook stu = new StudentBook();
        //BeanUtils.copyProperties(studentBook, stu);
        stu.setStudentId(studentBook.getStudentId());
        stu.setBookId(studentBook.getBookId());
        LocalDate borrowDate = LocalDate.now();
        stu.setBorrowDate(borrowDate);
        stu.setDueDate(borrowDate.plusDays(15));
        studentBookRepo.save(stu);
        return "Saved successfully";
    }

    @Override
    public String countBookByStudentId(Integer studentId) {
        return studentBookRepo.countByStudentId(studentId);
    }

    @Override
    public StudentBookResponse showBookDetailsById(Integer studentId) {
        List<BookDto> bookDtos = new ArrayList<>();
        StudentBookResponse studentBookResponse = new StudentBookResponse();
        List<StudentBook> studentList = studentBookRepo.findAllByStudentId(studentId);
        StudentDto studentDto = studentServiceImpl.getStudentDetailsById(studentId);
        for (StudentBook studentBook : studentList) {
            BookDto byId = bookService.getById(studentBook.getBookId());
            byId.setId(studentBook.getId());
            byId.setBorrowDate(studentBook.getBorrowDate());
            byId.setDueDate(studentBook.getDueDate());
            bookDtos.add(byId);
        }
        studentBookResponse.setStudents(studentDto);
        studentBookResponse.setBooks(bookDtos);
        return studentBookResponse;

    }

    @Override
    public List<BookDto> dueBookDetails(Integer studentId) {
        List<StudentBook> studentList = studentBookRepo.findAllByStudentId(studentId);
        List<BookDto> overDueBooks = new ArrayList<>();
        for (StudentBook studentBook : studentList) {
            if (studentBook.getDueDate().isBefore(LocalDate.now())) {
                BookDto bookDto = bookService.getById(studentBook.getBookId());
                bookDto.setId(studentBook.getId());
                bookDto.setBorrowDate(studentBook.getBorrowDate());
                bookDto.setDueDate(studentBook.getDueDate());
                overDueBooks.add(bookDto);
            }

        }
        return overDueBooks;
    }
}



