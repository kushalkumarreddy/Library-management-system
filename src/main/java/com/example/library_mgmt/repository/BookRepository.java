package com.example.library_mgmt.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.library_mgmt.entity.Book;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {

    List<Book> findByGenre(String genre);

    List<Book> findByAuthorId(Long authorId);
}