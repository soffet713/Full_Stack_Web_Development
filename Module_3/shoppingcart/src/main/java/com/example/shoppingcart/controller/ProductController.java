package com.example.shoppingcart.controller;

import com.example.shoppingcart.model.Product;
import com.example.shoppingcart.service.ProductService;
import org.springframework.beans.factory.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/v1/products")
public class ProductController {
    @Autowired
    private ProductService productService;

    @GetMapping()
    public ResponseEntity<List<Product>> getAllProducts() {
        List<Product> products = productService.getAllProducts();
        return ResponseEntity.ok(products);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        Product existingProduct = productService.getProductById(id);
        if (existingProduct != null) {
            return ResponseEntity.ok(existingProduct);
        }
        // If found, return the product with an HTTP 200 OK status using ResponseEntity.ok().
        // If not found (product is null), return an HTTP 404 NOT FOUND status using ResponseEntity.notFound().build().
        return ResponseEntity.notFound().build();
    }

    @PostMapping("/add")
    public ResponseEntity<Product> addProduct(@ModelAttribute Product product) {
        Product savedProduct = productService.addProduct(product);
        return ResponseEntity.ok(savedProduct);
    }


    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long id, @RequestBody Product productDetails) {
        Product updatedProduct = productService.updateProduct(id, productDetails);
        if (updatedProduct != null) {
            return ResponseEntity.ok(updatedProduct);
        }
        // If found, return the updated product with an HTTP 200 OK status.
        // If not found, return an HTTP 404 NOT FOUND status.
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable Long id) {
        String deleteMessage = productService.deleteProduct(id);
        // If the deletion was successful, return the result message with an HTTP 200 OK status.
        if (deleteMessage.contains("Product deleted")) {
            return ResponseEntity.ok(deleteMessage);
        }
        // If not, return an HTTP 404 NOT FOUND status.
        return ResponseEntity.notFound().build();
    }
}
