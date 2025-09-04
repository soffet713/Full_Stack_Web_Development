package com.example.libraryprojectintroduction.repository;

import com.example.libraryprojectintroduction.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {
}
