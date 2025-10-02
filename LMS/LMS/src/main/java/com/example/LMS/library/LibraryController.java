package com.example.LMS.library;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class LibraryController {
    @Autowired
    LibraryService libraryService;

    @CrossOrigin(origins = "http://localhost:5500")
    @GetMapping("libraries")
    public List<LibraryDto> getAllLibrary() {
        return libraryService.showLibrary();
    }

    @CrossOrigin(origins = "http://localhost:5500")
    @PostMapping("libraries")
    public String createLibrary(@RequestBody LibraryDto library) {
        return libraryService.createLibrary(library);
    }
}
