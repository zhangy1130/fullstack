package com.example.demo.entities;

public class Category {
    private Long id;
    private String name;

    // 构造方法、getter和setter
    public Category(Long id, String name) {
        this.id = id;
        this.name = name;
    }
    // getter和setter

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

}
