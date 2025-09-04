package com.quickcart.ecommerce.controller;

import com.quickcart.ecommerce.model.Product;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;
import java.util.ArrayList;

@Controller
public class ProductController {

    @GetMapping({"/", "/products"})
    public String getProducts(Model productModel) {
        List<Product> products = new ArrayList<>();

        Product laptop = new Product(1, "Laptop", "A laptop for work and play", 1500.0);
        Product smartphone = new Product(2, "Smartphone",
                "A smartphone for personal and business use", 1100.0);
        Product headphones = new Product(3, "Headphones",
                "Sound-canceling Headphones that are great for both music and audiobooks", 350.0);

        products.add(laptop);
        products.add(smartphone);
        products.add(headphones);

        productModel.addAttribute("products", products);

        return "products";
    }

}
