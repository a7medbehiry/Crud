package com.crud.crud.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.crud.crud.entity.ProductEntity;
import com.crud.crud.repository.ProductRepository;

@RestController
public class ProductRestController {
    @Autowired
    private ProductRepository productRepository;

    @GetMapping("/products")
    public List<ProductEntity> getAllProducts() {
        return productRepository.findAll();
    }

    @GetMapping("/products/{id}")
    public ProductEntity getProductById(@PathVariable("id") Integer id) {
        return productRepository.findById(id).get();
    }

    @PostMapping("/products")
    public ProductEntity createProduct(@RequestBody ProductEntity product) {
        return productRepository.save(product);
    }

    @PutMapping("/products")
    public ProductEntity updateAllProductInfo(@RequestBody ProductEntity product) {
        return productRepository.save(product);
    }

    @PatchMapping("/products/{id}")
    public ProductEntity updateProduct(@PathVariable("id") Integer id, @RequestBody ProductEntity product) {
        ProductEntity existingProduct = productRepository.findById(id).get();
        existingProduct.setName(product.getName());
        existingProduct.setDescription(product.getDescription());
        existingProduct.setPrice(product.getPrice());
        return productRepository.save(existingProduct);
    }

    @DeleteMapping("/products/{id}")
    public void deleteProduct(@PathVariable("id") Integer id) {
        productRepository.deleteById(id);
    }

    @DeleteMapping("/products")
    public void deleteAllProducts() {
        productRepository.deleteAll();
    }

    
    
}
