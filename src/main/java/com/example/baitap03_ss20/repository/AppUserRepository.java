package com.example.baitap03_ss20.repository;

import com.example.baitap03_ss20.entity.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AppUserRepository
        extends JpaRepository<AppUser, Long> {

    Optional<AppUser> findByUsername(
            String username
    );
}