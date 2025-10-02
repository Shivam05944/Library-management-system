package com.example.LMS.book;

import com.example.LMS.librarybook.BookLibraryResponce;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class BookController {
    @Autowired
    BookService bookService;
    @CrossOrigin(origins = "http://localhost:5500")
    @GetMapping("books")
    public List<BookDto> getAllBooks() {
        return bookService.readBook();
    }
    @CrossOrigin(origins = "http://localhost:5500")
    @PostMapping("books")
    public String createBook(@RequestBody BookDto book) {
        return bookService.createBook(book);
    }
    @CrossOrigin(origins = "http://localhost:5500")
    @GetMapping("books/{name}")
    public List<Book> findBook(@PathVariable String name)
    {
        return bookService.findBook(name);
    }
}
