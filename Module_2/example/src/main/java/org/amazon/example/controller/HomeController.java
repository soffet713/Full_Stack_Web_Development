package org.amazon.example.controller;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

	@GetMapping("/")
	public String home(Model model) {
		return "Welcome to the public home page!";
	}

	@GetMapping("/secure")
	public String secure() {
		return "You are viewing a secure page!";
	}
}
