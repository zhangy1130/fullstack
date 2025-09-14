package com.example.demo.service.impl;

import com.example.demo.entities.Product;
import com.example.demo.mapper.ProductMapper;
import com.example.demo.service.ProductService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {
    
    @Autowired
    private ProductMapper productMapper;
    
    @Override
    public List<Product> findAll() {
        return productMapper.findAll();
    }
    
    @Override
    public Product findById(Long id) {
        return productMapper.findById(id);
    }
    
    @Override
    public List<Product> findByCategoryId(Long categoryId) {
        return productMapper.findByCategoryId(categoryId);
    }
    
    @Override
    public List<Product> findByNameContaining(String name) {
        return productMapper.findByNameContaining(name);
    }
    
    @Override
    public List<Product> findProductsByMultipleCriteria(
            Long productId, 
            Long categoryId, 
            String productName, 
            String categoryName) {
        return null; //productMapper.findProductsByMultipleCriteria(productId, categoryId, productName, categoryName);
    }
    
    @Override
    public Product save(Product product) {
        productMapper.insert(product);
        return product;
    }
    
    @Override
    public Product update(Long id, Product product) {
        Product existingProduct = productMapper.findById(id);
        if (existingProduct != null) {
            product.setId(id);
            productMapper.update(product);
            return product;
        }
        return null;
    }
    
    @Override
    public void deleteById(Long id) {
        productMapper.deleteById(id);
    }
}