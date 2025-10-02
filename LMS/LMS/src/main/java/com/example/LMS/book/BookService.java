package com.example.LMS.book;

import com.example.LMS.librarybook.BookLibraryResponce;

import java.util.List;

public interface BookService {
    List<BookDto> readBook();

    String createBook(BookDto book);
    BookDto getBookDetailsById(Integer bookId);

    BookDto getById(Integer bookId);

    List<Book> findBook(String name);
}
