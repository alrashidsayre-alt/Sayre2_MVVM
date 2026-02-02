package com.example.mvvm.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.mvvm.data.Product;
import com.example.mvvm.data.ProductRepository;

import java.util.List;

/**
 * ViewModel that exposes catalog data to the UI.
 */
public class CatalogViewModel extends ViewModel {

    private final ProductRepository repository = new ProductRepository();

    private final MutableLiveData<List<Product>> products = new MutableLiveData<>();

    public CatalogViewModel() {
        loadProducts();
    }

    private void loadProducts() {
        // In a real app this might be asynchronous
        products.setValue(repository.getFeaturedProducts());
    }

    public LiveData<List<Product>> getProducts() {
        return products;
    }
}

