package com.example.LMS.librarybook;

import com.example.LMS.library.Library;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface LibraryBookRepo extends JpaRepository<LibraryBook, Integer> {
    Integer countByLibraryId(Integer libraryId);


    List<LibraryBook> findAllByBookId(Integer bookId);

    List<Library> findByBookId(Integer bookId);
}
