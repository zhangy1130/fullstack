package com.example.demo.controller;

import com.example.demo.entities.Product;
import com.example.demo.service.ProductService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "*")
public class ProductController {
    
    @Autowired
    private ProductService productService;
    
    /**
     * 复合条件查询产品
     * @param productId 产品ID（精确匹配）
     * @param categoryId 分类ID（精确匹配）
     * @param productName 产品名称（模糊匹配）
     * @param categoryName 分类名称（模糊匹配）
     * @return 符合条件的产品列表
     */
    @GetMapping("/search")
    public ResponseEntity<List<Product>> searchProducts(
            @RequestParam(required = false) Long productId,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) String productName,
            @RequestParam(required = false) String categoryName) {
        
        List<Product> products = productService.findProductsByMultipleCriteria(
            productId, categoryId, productName, categoryName);
        
        return ResponseEntity.ok(products);
    }
    
    /**
     * 获取所有产品列表（保持原有功能）
     * @param categoryId 可选的分类ID筛选参数
     * @param search 可选的搜索关键字参数
     * @return 产品列表
     */
    @GetMapping
    public ResponseEntity<List<Product>> getProducts(
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) String search) {
        
        List<Product> filteredProducts;
        
        if (categoryId != null && search != null && !search.trim().isEmpty()) {
            // 同时有分类和搜索条件
            filteredProducts = productService.findAll().stream()
                .filter(p -> p.getCategoryId().equals(categoryId))
                .filter(p -> p.getName().toLowerCase().contains(search.toLowerCase()))
                .toList();
        } else if (categoryId != null) {
            // 只有分类条件
            filteredProducts = productService.findByCategoryId(categoryId);
        } else if (search != null && !search.trim().isEmpty()) {
            // 只有搜索条件
            filteredProducts = productService.findByNameContaining(search);
        } else {
            // 无条件，返回所有产品
            filteredProducts = productService.findAll();
        }
        
        return ResponseEntity.ok(filteredProducts);
    }
    
    /**
     * 根据ID获取产品详情
     * @param id 产品ID
     * @return 产品对象
     */
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        Product product = productService.findById(id);
        if (product != null) {
            return ResponseEntity.ok(product);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * 创建新产品
     * @param product 产品对象
     * @return 创建的产品对象
     */
    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody Product product) {
        Product savedProduct = productService.save(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedProduct);
    }
    
    /**
     * 更新产品信息
     * @param id 产品ID
     * @param product 产品对象
     * @return 更新后的产品对象
     */
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long id, @RequestBody Product product) {
        Product updatedProduct = productService.update(id, product);
        if (updatedProduct != null) {
            return ResponseEntity.ok(updatedProduct);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * 删除产品
     * @param id 产品ID
     * @return 删除结果
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        Product product = productService.findById(id);
        if (product != null) {
            productService.deleteById(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}