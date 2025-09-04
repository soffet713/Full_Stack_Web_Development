package com.example.libraryprojectintroduction.service;

import com.example.libraryprojectintroduction.model.Book;
import com.example.libraryprojectintroduction.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookService {

	@Autowired
	private BookRepository bookRepository;


	public Book findBookById(long id) {
		return bookRepository.findById(id).orElse(null);
	}

	public Book updateBook(Book book) {
		return bookRepository.save(book);
	}
}
