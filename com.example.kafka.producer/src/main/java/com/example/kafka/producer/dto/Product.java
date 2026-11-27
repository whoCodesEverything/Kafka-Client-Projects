package com.example.kafka.producer.dto;

public class Product {
    public  String title;
    public String description;
    public String color;
    public  int price;
    public  boolean isInStock;

    public Product(String title, String description, String color, int price, boolean isInStock) {
        this.title = title;
        this.description = description;
        this.color = color;
        this.price = price;
        this.isInStock = isInStock;
    }
}
