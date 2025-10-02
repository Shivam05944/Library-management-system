package com.example.LMS.studentbook;

import com.example.LMS.book.BookDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentBookController {
    @Autowired
    StudentBookService studentBookService;
    @CrossOrigin(origins = "http://localhost:5500")
    @PostMapping("studentBook")
    public String createJoin(@RequestBody StudentBook studentBook) {
        return studentBookService.createJoin(studentBook);
    }
    @CrossOrigin(origins = "http://localhost:5500")
    @GetMapping("studentBookCount/{studentId}")
    public String countBook(@PathVariable Integer studentId) {
        return studentBookService.countBookByStudentId(studentId);
    }
    @CrossOrigin(origins = "http://localhost:5500")
    @GetMapping("studentBookDetails/{studentId}")
    public StudentBookResponse bookDetails(@PathVariable Integer studentId) {
        return studentBookService.showBookDetailsById(studentId);
    }
    @CrossOrigin(origins = "http://localhost:5500")
    @GetMapping("getStudentByDueDate/{studentId}")
    public List<BookDto> dueDetails(@PathVariable Integer studentId) {
        return studentBookService.dueBookDetails(studentId);

    }
}

