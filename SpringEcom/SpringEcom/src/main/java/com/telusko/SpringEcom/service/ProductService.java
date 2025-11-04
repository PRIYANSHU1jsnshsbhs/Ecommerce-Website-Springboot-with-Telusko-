package com.telusko.SpringEcom.service;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.telusko.SpringEcom.model.Product;
import com.telusko.SpringEcom.repository.ProductRepository;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public List<Product> getAllProducts() {
        // Implementation to fetch products from the database
        return productRepository.findAll();
    }

    public Product getProductById(int id) {
        // Implementation to fetch a product by its ID from the database
        Product emptyProduct = new Product();
        emptyProduct.setId(-1);
        return productRepository.findById(id).orElse(emptyProduct);
    }

    public Product addOrUpdateProduct(Product product, MultipartFile image) throws IOException {
        // If updating an existing product (has ID), fetch existing data to preserve image if not changed
        if (product.getId() != null) {
            Product existingProduct = productRepository.findById(product.getId()).orElse(null);
            
            // Only update image fields if a new image is provided
            if (image != null && !image.isEmpty()) {
                product.setImageName(image.getOriginalFilename());
                product.setImageType(image.getContentType());
                product.setImageData(image.getBytes());
            } else if (existingProduct != null) {
                // Preserve existing image data
                product.setImageName(existingProduct.getImageName());
                product.setImageType(existingProduct.getImageType());
                product.setImageData(existingProduct.getImageData());
            }
        } else {
            // For new products, image is required
            if (image != null && !image.isEmpty()) {
                product.setImageName(image.getOriginalFilename());
                product.setImageType(image.getContentType());
                product.setImageData(image.getBytes());
            }
        }
        return productRepository.save(product);
    }

    // public Product updateProduct(Product product, MultipartFile image) throws IOException {
    //     product.setImageName(image.getOriginalFilename());
    //     product.setImageType(image.getContentType());
    //     product.setImageData(image.getBytes());
    //     return productRepository.save(product);
    // }

    public void deleteProduct(int id) {
        productRepository.deleteById(id);
    }

    public List<Product> searchProducts(String keyword) {
        return productRepository.searchProducts(keyword);
    }
}
