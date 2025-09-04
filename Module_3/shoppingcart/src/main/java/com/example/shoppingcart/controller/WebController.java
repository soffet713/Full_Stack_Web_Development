package com.example.shoppingcart.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class WebController {

	@GetMapping("/")
	public String serveHomePage() {
		return "index.html";
	}

	@GetMapping("/index.html")
	public String serveIndexPage() {
		return "index.html";
	}

	@GetMapping("/product/{id}")
	public String serveProductPage(@PathVariable Long id) {
		return "product.html";
	}

	@GetMapping("/add.html")
	public String serveAddPage() {
		return "add.html";
	}

	@GetMapping("/edit/{id}")
	public String serveEditPage(@PathVariable Long id) {
		return "edit.html";
	}
}
