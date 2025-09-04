package com.coffeshop.menu.controller;

import com.coffeshop.menu.model.Product;
import com.coffeshop.menu.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ProductController {

	@Autowired
	private ProductService productService;

	@GetMapping("/")
	public String viewHomePage(Model model) {
		model.addAttribute("listProducts", productService.getAllProducts());
		return "menu";
	}

	@GetMapping("/showNewProductForm")
	public String showNewProductForm(Model model) {
		Product product = new Product();
		model.addAttribute("product", product);
		return "add-new-product";
	}

	@PostMapping("/addNewProduct")
	public String addNewProduct(@ModelAttribute("product") Product product) {
		productService.addNewProduct(product);
		return "redirect:/";
	}

	@PostMapping("/saveProduct")
	public String saveProduct(@ModelAttribute("product") Product product) {

		//save product to database
		productService.saveProduct(product);
		return "redirect:/";
	}

	@GetMapping("/showFormForUpdate/{id}")
	public String showFormForUpdate(@PathVariable int id, Model model) {
		Product product = productService.getProductById(id);
		model.addAttribute("product", product);
		return "update-product";
	}

	@GetMapping("/deleteProduct/{id}")
	public String deleteProduct(@PathVariable int id) {
		this.productService.deleteProductById(id);
		return "redirect:/";
	}
	/*
	private List<Product> productsList = List.of(
			new Product(1, "Espresso", 2.99),
			new Product(2, "House Drip Coffee", 3.00),
			new Product(3, "Café Latte", 5.50),
			new Product(4, "Cappuccino", 5.00),
			new Product(5, "Mocha", 6.50),
			new Product(6, "Cold Brew", 6.00),
			new Product(7, "Matcha Latte", 5.75),
			new Product(8, "Chai Latte", 5.25),
			new Product(9, "Hot Chocolate", 4.00),
			new Product(10, "Seasonal Smoothie", 6.25),
			new Product(11, "Croissant", 3.49),
			new Product(12, "Blueberry Muffin", 3.75),
			new Product(13, "Cinnamon Scone", 4.25),
			new Product(14, "Avocado Toast", 9.00),
			new Product(15, "Breakfast Sandwich", 8.00),
			new Product(16, "Grilled Chicken Panini", 7.50),
			new Product(17, "Turkey & Brie Sandwich", 7.75),
			new Product(18, "Veggie Wrap", 7.00),
			new Product(19, "Soup of the Day", 6.00),
			new Product(20, "Greek Yogurt Parfait", 5.75)
	);

	@RequestMapping("/") // This maps to the URL http://localhost:8080/products/
	@ResponseBody
	public String home() {
		return "Welcome to the Coffee Shop!";
	}


	@RequestMapping("/list") // This maps to the URL http://localhost:8080/products/list
	public String listProducts(Model productListModel) { // Model argument is used to pass data to the view
		productListModel.addAttribute("products", productsList); // Add the productsList to the model
		return "menu";  // This returns the view name, that is, the JSP file name
	}

	@RequestMapping("/list") // This maps to the URL http://localhost:8080/products/list
	public String listProducts(Model productListModel) { // Model argument is used to pass data to the view
		productListModel.addAttribute("products", productsList); // Add the productsList to the model
		return "menu";  // This returns the view name, that is, the HTML file name
	}

	@RequestMapping("/details/{id}") // This maps to the URL http://localhost:8080/products/details/{id}
	@ResponseBody
	public String getProductDetailsByID(@PathVariable int id){
		for (Product product : productsList) {
			if (product.getId() == id) {
				return "<strong>Requested Product Details: </strong> <hr> Product ID: " + product.getId() +
					   "<br> Name: " + product.getName() + "<br> Price: $" + product.getPrice();
			}
		}
		return "Product not found!";
	}

	@RequestMapping("/add")  // Maps to the URL http://localhost:8080/add
	public String showProductForm(Model productAddFormModel) {
		productAddFormModel.addAttribute("product", new Product());  // Add a new product instance to the model
		return "add-new-product";
	}

	@PostMapping("/addNewProduct")  // Handles the form submission
	public String addProduct(Product product) {
		productsList.add(product);  // Adds the submitted product to productsList
		System.out.println(productsList);  // Logs the updated product list
		return "redirect:/";  // Redirects back to the main product list view
	}

	*/
}
