package com.example.LMS.librarybook;

import com.example.LMS.book.Book;
import com.example.LMS.book.BookDto;
import com.example.LMS.book.BookRepo;
import com.example.LMS.book.BookServiceImpl;
import com.example.LMS.library.Library;
import com.example.LMS.library.LibraryDto;
import com.example.LMS.library.LibraryService;
import com.example.LMS.library.LibraryServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class LibraryBookServiceImpl implements LibraryBookService {
    @Autowired
    LibraryBookRepo libraryBookRepo;
    @Autowired
    BookServiceImpl bookServiceImpl;
    @Autowired
    LibraryServiceImpl libraryServiceImpl;
    @Autowired
    BookRepo bookRepo;

    @Autowired
    private LibraryService libraryService;


    @Override
    public String save(LibraryBookDto dto) {

        Optional<Book> bookOpt = bookRepo.findById(dto.getBookId());
        Book book = bookOpt.get();
        if (dto.getBookCount() > book.getCount()) {
            throw new IllegalArgumentException("Limit exceed");
        }
        book.setCount(book.getCount() - dto.getBookCount());
        bookRepo.save(book);
        LibraryBook bookEntity = new LibraryBook();
        //BeanUtils.copyProperties(bookEntity, dto);
        bookEntity.setBookId(dto.getBookId());
        bookEntity.setLibraryId(dto.getLibraryId());
        bookEntity.setBookCount(dto.getBookCount());
        libraryBookRepo.save(bookEntity);
        return "Saved successfully";
    }

    @Override
    public Integer countBooksByLibraryId(Integer libraryId) {
        return libraryBookRepo.countByLibraryId(libraryId);
    }

    @Override
    public BookLibraryResponce getLibraryIdByBookId(Integer bookId) {
        List<LibraryDto> libraryDtos = new ArrayList<>();
        BookLibraryResponce bookLibraryResponse = new BookLibraryResponce();
        List<LibraryBook> bookList = libraryBookRepo.findAllByBookId(bookId);
        BookDto bookDto = bookServiceImpl.getBookDetailsById(bookId);
        List<LibraryBookDto> books = new ArrayList<>();
        for (LibraryBook libraryBook : bookList) {
            LibraryDto byId = libraryService.getById(libraryBook.getLibraryId());
            libraryDtos.add(byId);
        }
        bookLibraryResponse.setLibraries(libraryDtos);
        bookLibraryResponse.setBook(bookDto);
        return bookLibraryResponse;
    }

}

   /* @Override
    public List<LibraryBookDto> readLibrary() {
        List<LibraryBook> bookList = libraryBookRepo.findAll();
        List<LibraryBookDto> books = new ArrayList<>();
        for (LibraryBook libraryBook : bookList) {
            LibraryBookDto b = new LibraryBookDto();
            b.setLibraryId(libraryBook.getLibraryId());
            b.setBookId(libraryBook.getBookId());
            b.setId(libraryBook.getId());
            books.add(b);
        }
        return books;
    }*/




