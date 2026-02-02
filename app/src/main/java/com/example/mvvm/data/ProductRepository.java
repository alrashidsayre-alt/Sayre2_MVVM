package com.example.mvvm.data;

import com.example.mvvm.R;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Simple in-memory repository that provides a list of products.
 * In a real app this could be backed by a database or network API.
 */
public class ProductRepository {

    public List<Product> getFeaturedProducts() {
        List<Product> products = new ArrayList<>();

        // Using existing images as placeholders for toy products
        products.add(new Product(
                R.drawable.brairot_squalo,
                "Tralalelo Tralala",
                "₱1,900.00"
        ));

        products.add(new Product(
                R.drawable.al_tungtung,
                "Al Tungtung",
                "₱999.00"
        ));

        products.add(new Product(
                R.drawable.cappuccino_assassino,
                "Capuccino Assassino",
                "₱5700.00"
        ));

        return Collections.unmodifiableList(products);
    }
}

