package com.example.demo.service;

import com.example.demo.entities.Product;
import java.util.List;

public interface ProductService {
    
    List<Product> findAll();
    
    Product findById(Long id);
    
    List<Product> findByCategoryId(Long categoryId);
    
    List<Product> findByNameContaining(String name);
    
    // 新增复合查询方法
    List<Product> findProductsByMultipleCriteria(
        Long productId, 
        Long categoryId, 
        String productName, 
        String categoryName
    );
    
    Product save(Product product);
    
    Product update(Long id, Product product);
    
    void deleteById(Long id);
}