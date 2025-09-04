package com.example.libraryprojectintroduction.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.util.Date;

@Entity
public class Book {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	private String title;
	private String author;
	private Date publicationDate;
	private boolean isAvailable;

	// Getter and Setter methods
	public String getTitle() { return title; }

	public void setTitle(String title) { this.title = title; }

	public String getAuthor() { return author; }

	public void setAuthor(String author) { this.author = author; }

	public Date getPublicationDate() { return publicationDate; }

	public void setPublicationDate(Date publicationDate) { this.publicationDate = publicationDate; }

	public boolean isAvailable() { return isAvailable; }

	public void setAvailable(boolean available) { isAvailable = available; }

	public Book(String title, String author, Date publicationDate, boolean isAvailable) {
		this.title = title;
		this.author = author;
		this.publicationDate = publicationDate;
		this.isAvailable = isAvailable;
	}
}
