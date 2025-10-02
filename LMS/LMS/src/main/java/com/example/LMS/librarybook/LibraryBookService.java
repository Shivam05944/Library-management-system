package com.example.LMS.librarybook;

import com.example.LMS.library.Library;

import java.util.List;

public interface LibraryBookService {
    String save(LibraryBookDto libraryBook);

    /* List<LibraryBookDto> readLibrary();*/

    Integer countBooksByLibraryId(Integer libraryId);


    BookLibraryResponce getLibraryIdByBookId(Integer bookId);

}
