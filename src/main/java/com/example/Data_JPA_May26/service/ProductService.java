package com.example.Data_JPA_May26.service;

import com.example.Data_JPA_May26.entity.Category;
import com.example.Data_JPA_May26.entity.Product;
import com.example.Data_JPA_May26.projection.ProductView;
import com.example.Data_JPA_May26.repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepository repo;

    public List<Product> getAllProducts() {
        return repo.findAll();
        // select * from products;
    }

//    public String addProduct(Product product) {
//        repo.save(product);
//        return "Product added successfully";
//    }

    public List<Product> getProductsByPagination(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("name").descending());
        Page<Product> productPage = repo.findAll(pageable);
        // select * from products order by name desc limit size offset page*size;

        System.out.println(productPage);

        return productPage.getContent();
    }


    @Transactional
    public Product createProduct(Product product, boolean triggerFailure) {
        Product savedProduct = repo.save(product);
        if (triggerFailure) {
            throw new RuntimeException("Simulated error occurred after saving " + product.getName());
        }

        return savedProduct;
    }

    public List<ProductView> getProductsByCategory(String category) {
        return repo.findByCategory(category);
    }

    public String addProduct(Product product) {

        if (product.getCategory() != null) {
            Category category = product.getCategory();
            category.addProduct(product);
        }
        repo.save(product);
        return "Product added successfully";
    }

}
