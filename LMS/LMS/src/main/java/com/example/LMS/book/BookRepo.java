package com.example.LMS.book;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BookRepo extends JpaRepository<Book, Integer> {
    Book findBookById(Integer bookId);

    Optional<Book> findById(Integer bookId);

    List<Book> findByName(String name);
}
