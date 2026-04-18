package com.vidya.ecommerce.model;

public class Product {
    private int id;
    private String name;
    private String description;
    private double price;
    private String category;
    private String emoji;
    private int stock;
    private double rating;

    public Product() {}

    public Product(int id, String name, String description,
                   double price, String category, String emoji,
                   int stock, double rating) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.category = category;
        this.emoji = emoji;
        this.stock = stock;
        this.rating = rating;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public double getPrice() { return price; }
    public String getCategory() { return category; }
    public String getEmoji() { return emoji; }
    public int getStock() { return stock; }
    public double getRating() { return rating; }
}