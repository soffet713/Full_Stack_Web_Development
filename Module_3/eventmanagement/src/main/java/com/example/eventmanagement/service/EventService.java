package com.example.eventmanagement.service;

import com.example.eventmanagement.exceptions.ResourceNotFoundException;
import com.example.eventmanagement.model.Event;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class EventService {

	private final Map<Long, Event> events = new HashMap<>();
	private AtomicLong idCounter = new AtomicLong(4);

	public EventService() {
		events.put(1L, new Event(1L, "Java User Group", LocalDate.parse("2025-01-15")));
		events.put(2L, new Event(2L, "Angular User Group", LocalDate.parse("2025-02-01")));
		events.put(3L, new Event(3L, "React User Group", LocalDate.parse("2025-09-10")));
		events.put(4L, new Event(4L, "Spring User Group", LocalDate.parse("2025-11-01")));
	}

	public Event getEventById(long id) {
		Event foundEvent = events.get(id);

		if (foundEvent == null) {
			throw new ResourceNotFoundException("Event with id " + id + " not found.");
		}

		return foundEvent;
	}

	public Event addEvent(Event event) {
//		LocalDate today = LocalDate.now();
//
//		String formattedDate = today.format(DateTimeFormatter.ISO_LOCAL_DATE);
//		if (event.getDate().toString().compareTo(formattedDate) < 0) {
//			throw new BadRequestException("Event date cannot be in the past.");
//		}
		long generatedId = idCounter.incrementAndGet();
		event.setId(generatedId);
		events.put(event.getId(), event);
		return event;
	}
}
