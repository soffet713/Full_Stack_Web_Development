package com.example.eventmanagement.model;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public class Event {


	private long id;

	@NotNull(message = "Event name cannot be left blank")
	@Size(min = 3, message = "Event name must have at least 3 characters")
	private String name;

	@NotNull(message = "Event date cannot be left blank")
	@Future(message = "Event date must be in the future")
	private LocalDate date;

	// no-argument constructor
	public Event() {}

	// Parameterized constructor
	public Event(long id, String name, LocalDate date) {
		this.id = id;
		this.name = name;
		this.date = date;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}
}
