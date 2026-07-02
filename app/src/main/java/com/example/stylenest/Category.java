package com.example.stylenest;

import java.util.List;

public class Category {
    private String name;
    private int imageResId;
    private List<String> highlights;

    public Category(String name, int imageResId, List<String> highlights) {
        this.name = name;
        this.imageResId = imageResId;
        this.highlights = highlights;
    }

    public String getName() { return name; }
    public int getImageResId() { return imageResId; }
    public List<String> getHighlights() { return highlights; }
}
