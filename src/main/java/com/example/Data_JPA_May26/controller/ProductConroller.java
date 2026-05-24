package com.example.Data_JPA_May26.controller;

import com.example.Data_JPA_May26.entity.Product;
import com.example.Data_JPA_May26.projection.ProductView;
import com.example.Data_JPA_May26.service.ProductService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductConroller {

    @Autowired
    private ProductService service;

    @GetMapping("/products")
    public List<Product> getAllProducts()
    {
        return service.getAllProducts();
    }

    @PostMapping("/products")
    public String addProduct(@RequestBody Product product)
    {
        return service.addProduct(product);
    }

    @PostMapping("/products/transactional")
    public Product addProduct(@RequestBody Product product, @RequestParam boolean failureFlag) {
        return service.createProduct(product, failureFlag);
    }

    @GetMapping("/products/pagination")
    public List<Product> getProductsByPagination(@RequestParam int page, @RequestParam int size) {
        return service.getProductsByPagination(page, size);
    }

    @GetMapping("/product/category")
    public List<ProductView> getProductsByCategory(@RequestParam String category) {
        return service.getProductsByCategory(category);
    }

}
