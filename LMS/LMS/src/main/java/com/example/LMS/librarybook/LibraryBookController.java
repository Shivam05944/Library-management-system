package com.example.LMS.librarybook;

import com.example.LMS.book.BookServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class LibraryBookController {

    @Autowired
    LibraryBookService libraryBookService;
    @Autowired
    BookServiceImpl bookServiceImpl;

    @CrossOrigin(origins = "http://localhost:5500")
    @PostMapping("librarybooks")
    public String createJoin(@RequestBody LibraryBookDto libraryBookDto) {
        return libraryBookService.save(libraryBookDto);
    }
    @CrossOrigin(origins = "http://localhost:5500")
    @GetMapping("countBooks/{libraryId}")
    public Integer getAllBooks(@PathVariable Integer libraryId) {
        return libraryBookService.countBooksByLibraryId(libraryId);
    }
    @CrossOrigin(origins = "http://localhost:5500")
    @GetMapping("libraryBook/{bookId}")
    public BookLibraryResponce getAllByBookId(@PathVariable Integer bookId) {
        return libraryBookService.getLibraryIdByBookId(bookId);
    }


 /*  @GetMapping("librarybooks/{bookId}")
    public List<LibraryBookDto> getAllLibraryBooks() {
        return libraryBookService.readLibrary();
    }*/
}
