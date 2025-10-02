package com.example.LMS.librarybook;

import com.example.LMS.book.BookDto;
import com.example.LMS.library.LibraryDto;

import java.util.List;

public class LibraryBookDto {
    private Integer libraryId;
    private Integer bookId;
    private Integer id;
    private BookDto bookDetails;
    private LibraryDto libraryDetails;
    private Integer bookCount;

    public Integer getBookCount() {
        return bookCount;
    }

    public void setBookCount(Integer bookCount) {
        this.bookCount = bookCount;
    }

    public LibraryDto getLibraryDetails() {
        return libraryDetails;
    }

    public void setLibraryDetails(LibraryDto libraryDetails) {
        this.libraryDetails = libraryDetails;
    }

    public BookDto getBookDetails() {
        return bookDetails;
    }

    public void setBookDetails(BookDto bookDetails) {
        this.bookDetails = bookDetails;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getLibraryId() {
        return libraryId;
    }

    public void setLibraryId(Integer libraryId) {
        this.libraryId = libraryId;
    }

    public Integer getBookId() {
        return bookId;
    }

    public void setBookId(Integer bookId) {
        this.bookId = bookId;
    }
}
