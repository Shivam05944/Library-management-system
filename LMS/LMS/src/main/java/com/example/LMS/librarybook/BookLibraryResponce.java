package com.example.LMS.librarybook;

import com.example.LMS.book.BookDto;
import com.example.LMS.library.LibraryDto;

import java.util.List;

public class BookLibraryResponce {
    private BookDto book;
    private List<LibraryDto> libraries;

    public BookDto getBook() {
        return book;
    }

    public void setBook(BookDto book) {
        this.book = book;
    }

    public List<LibraryDto> getLibraries() {
        return libraries;
    }

    public void setLibraries(List<LibraryDto> libraries) {
        this.libraries = libraries;
    }



}
