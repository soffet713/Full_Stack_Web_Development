package com.example.shoppingcart.service;

import com.example.shoppingcart.model.Product;
import com.example.shoppingcart.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    // Get all products
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // Get a product by ID
    public Product getProductById(Long id) {
        return productRepository.findById(id).orElse(null);
    }

    // Add a new product
    public Product addProduct(Product product) {
        return productRepository.save(product);
    }

    // Update an existing product
    public Product updateProduct(Long id, Product productDetails) {
        Product existingProduct = productRepository.findById(id).orElse(null);
        if (existingProduct != null) {

			existingProduct.setTitle(productDetails.getTitle());
			existingProduct.setPrice(productDetails.getPrice());
			existingProduct.setDescription(productDetails.getDescription());
			existingProduct.setCategory(productDetails.getCategory());
			existingProduct.setImage(productDetails.getImage());
			existingProduct.setRating(productDetails.getRating());
            return productRepository.save(existingProduct);
        }
        return null;
    }

    // Delete a product by ID
    public String deleteProduct(Long id) {
        if (productRepository.existsById(id)) {
            productRepository.deleteById(id);
            return "Product deleted with id " + id;
        } else {
            return "Product not found with id " + id;
        }
    }
}
