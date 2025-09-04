package com.coffeshop.menu.controller;

import com.coffeshop.menu.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

	@Autowired
	private ProductService productService;

	@GetMapping("/home")
	public String home(Model model) {
		return "Welcome to the public home page!";
	}

	@GetMapping("/secure")
	public String secure() {
		return "You are viewing a secure page!";
	}
}
