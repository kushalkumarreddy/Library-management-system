package com.example.library_mgmt.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.library_mgmt.entity.Author;

public interface AuthorRepository extends JpaRepository<Author, Long> {
}