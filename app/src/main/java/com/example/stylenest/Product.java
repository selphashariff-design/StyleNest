package com.example.stylenest;

import java.util.Arrays;
import java.util.List;

public class Product {
    private String id;
    private String name;
    private String category;
    private String subCategory;
    private double price;
    private int imageResId;
    private String description;
    private List<String> sizes;

    public Product(String id, String name, String category, String subCategory, double price, int imageResId, String description) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.subCategory = subCategory;
        this.price = price;
        this.imageResId = imageResId;
        this.description = description;
        this.sizes = Arrays.asList("S", "M", "L", "XL");
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public String getSubCategory() { return subCategory; }
    public double getPrice() { return price; }
    public int getImageResId() { return imageResId; }
    public String getDescription() { return description; }
    public List<String> getSizes() { return sizes; }
}
