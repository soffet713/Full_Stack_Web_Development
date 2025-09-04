package com.example.eventmanagement.controller;

import com.example.eventmanagement.model.Event;
import com.example.eventmanagement.service.EventService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/events")
public class EventController {

	@Autowired
	private EventService eventService;

	@GetMapping("/{id}")
	public ResponseEntity<Event> getEventById(@PathVariable long id) {
		Event event = eventService.getEventById(id);
		return new ResponseEntity<>(event, HttpStatus.OK);
	}

	@PostMapping
	public ResponseEntity<Event> addEvent(@Valid @RequestBody Event event) {
		Event newEvent = eventService.addEvent(event);
		return new ResponseEntity<>(newEvent, HttpStatus.CREATED);
	}
}
