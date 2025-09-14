package com.example.demo.entities;

public class CustomerInfo {
    private String name;
    private String email;
    private String address;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public CustomerInfo(String name, String email, String address) {
        this.name = name;
        this.email = email;
        this.address = address;
    }

    // 构造方法、getter和setter
}
