package com.example.fetch.api.product;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
	@Autowired
	private ProductRepository productRepository;

	public void save(Product product) {
		this.productRepository.save(product);
	}

	public Product createProduct(Product product) {
		return productRepository.save(product);
	}

	public Product updateProductPrice(Long id, Product productDetails) {
		// Find existing product
		Product existingProduct = getProductById(id);

		// Update product values
		if (existingProduct != null) {
			existingProduct.setTitle(productDetails.getTitle());
			existingProduct.setPrice(productDetails.getPrice());
			existingProduct.setDescription(productDetails.getDescription());
			existingProduct.setCategory(productDetails.getCategory());
			existingProduct.setImage(productDetails.getImage());
			existingProduct.setRating(productDetails.getRating());

			// Save updated product
			return productRepository.save(existingProduct);
		}

		return null;

	}

	public List<Product> getAllProducts() {
		return productRepository.findAll();
	}

	public Product getProductById(long id) {
		Optional<Product> optional = productRepository.findById(id);
		Product product = null;

		if (optional.isPresent()) {
			product = optional.get();
		} else {
			throw new RuntimeException("Product not found for id : " + id);
		}

		return product;
	}

	public void deleteProduct(Long id) {
		this.productRepository.deleteById(id);
	}
}
