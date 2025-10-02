package com.example.LMS.library;

import java.util.List;

public interface LibraryService {
    List<LibraryDto> showLibrary();

    String createLibrary(LibraryDto library);

    LibraryDto getById(Integer libraryId);
}
