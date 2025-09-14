package com.example.demo.entities;

public class Product {
    private Long id;
    private String name;
    private Double price;
    private Long categoryId;
    private String image;

    // private String imageUrl;
    // constructor
    // public Product(Long id, String name, Double price, Long categoryId, String
    // imageUrl) {
    public Product(Long id, String name, Double price, Long categoryId, String image) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.categoryId = categoryId;
        // this.imageUrl = imageUrl;
        this.image = image;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }

    // public String getImageUrl() {
    // return imageUrl;
    // }
    // public void setImageUrl(String imageUrl) {
    // this.imageUrl = imageUrl;
    // }
    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    // 构造方法、getter和setter
}
