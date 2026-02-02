package com.example.mvvm.data;

/**
 * Domain model representing a single product in the catalog.
 * This is intentionally different from the original FoodItems class.
 */
public class Product {

    private final int imageResId;
    private final String name;
    private final String priceLabel;

    public Product(int imageResId, String name, String priceLabel) {
        this.imageResId = imageResId;
        this.name = name;
        this.priceLabel = priceLabel;
    }

    public int getImageResId() {
        return imageResId;
    }

    public String getName() {
        return name;
    }

    public String getPriceLabel() {
        return priceLabel;
    }
}

