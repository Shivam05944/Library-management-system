package com.example.LMS.register;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MyAppUserRepo extends JpaRepository<MyAppUser,Long> {
    Optional<MyAppUser> findByUsername(String username);
    Optional<MyAppUser> findByEmail(String email);
}
