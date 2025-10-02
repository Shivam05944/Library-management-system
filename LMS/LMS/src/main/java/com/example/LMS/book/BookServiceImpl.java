package com.example.LMS.book;

import com.example.LMS.librarybook.BookLibraryResponce;
import com.example.LMS.librarybook.LibraryBookServiceImpl;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class BookServiceImpl implements BookService {
    @Autowired
    BookRepo bookRepo;
   /* @Autowired
    LibraryBookServiceImpl libraryBookServiceImpl;*/

    @Override
    public List<BookDto> readBook() {
        List<Book> bList = bookRepo.findAll();
        List<BookDto> bo = new ArrayList<>();
        for (Book bookEntity : bList) {
            BookDto b = new BookDto();
            b.setName(bookEntity.getName());
            b.setAuthor(bookEntity.getAuthor());
            b.setId(bookEntity.getId());
            b.setYearofpublication(bookEntity.getYearofpublication());
            b.setCount(bookEntity.getCount());
            bo.add(b);
        }
        return bo;
    }

    @Override
    public String createBook(BookDto book) {
        Book bookEntity = new Book();
        BeanUtils.copyProperties(book, bookEntity);
        bookRepo.save(bookEntity);
        return "saved successfully";
    }

    public BookDto getBookDetailsById(Integer bookId) {
        Book bookEntity = bookRepo.findBookById(bookId);
        BookDto bookDto = new BookDto();
        bookDto.setName(bookEntity.getName());
        bookDto.setAuthor(bookEntity.getAuthor());
        bookDto.setId(bookEntity.getId());
        bookDto.setYearofpublication(bookEntity.getYearofpublication());
        bookDto.setCount(bookEntity.getCount());
        return bookDto;
    }

    @Override
    public BookDto getById(Integer bookId) {
        Optional<Book> bookOptional = bookRepo.findById(bookId);
        if (bookOptional.isPresent()) {
            Book book = bookOptional.get();
            BookDto bookDto = new BookDto();
            bookDto.setName(book.getName());
            bookDto.setAuthor(book.getAuthor());
            // bookDto.setBorrowDate(book.getBorrowDate());
            bookDto.setYearofpublication(book.getYearofpublication());
            bookDto.setCount(book.getCount());
            return bookDto;
        }
        return null;
    }

    @Override
    public List<Book> findBook(String name) {
        List<Book> book = bookRepo.findByName(name);
        return book;

    }
}


