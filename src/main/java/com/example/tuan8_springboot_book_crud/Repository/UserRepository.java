package com.example.tuan8_springboot_book_crud.Repository;

import com.example.tuan8_springboot_book_crud.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
    boolean existsByUsername(String username);
}