package com.example.LMS.library;

import com.example.LMS.librarybook.LibraryBookServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class LibraryServiceImpl implements LibraryService {
    @Autowired
    LibraryRepo libraryRepo;
    @Override
    public List<LibraryDto> showLibrary() {
        List<Library> libList = libraryRepo.findAll();
        List<LibraryDto> lib = new ArrayList<>();
        for (Library libraryEntity : libList) {
            LibraryDto l = new LibraryDto();
            l.setDepartment(libraryEntity.getDepartment());
            l.setLocation(libraryEntity.getLocation());
            l.setId(libraryEntity.getId());
            lib.add(l);
        }
        return lib;
    }

    @Override
    public String createLibrary(LibraryDto library) {
        Library libraryEntity = new Library();
       // BeanUtils.copyProperties(library, libraryEntity);
        //System.out.println("dept "+ library.getDepartment());
        libraryEntity.setDepartment(library.getDepartment());
        libraryEntity.setLocation(library.getLocation());
        libraryRepo.save(libraryEntity);
        return "Saved successfully";
    }
@Override
public LibraryDto getById(Integer libraryId) {
    Optional<Library> libraryOptional = libraryRepo.findById(String.valueOf(libraryId));
    if(libraryOptional.isPresent()) {
        Library library = libraryOptional.get();
        LibraryDto libraryDto = new LibraryDto();
        libraryDto.setDepartment(library.getDepartment());
        libraryDto.setId(library.getId());
        libraryDto.setLocation(library.getLocation());
        return libraryDto;
    }
    return null;
    }
}
