package org.example.service;

import com.google.gson.reflect.TypeToken;
import org.example.model.Product;
import org.example.util.JsonUtil;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class CartService {
    private final List<Product> cart;

    public CartService() {
        Type type = new TypeToken<List<Product>>() {}.getType();
        List<Product> loaded = JsonUtil.loadFromFile(type);
        this.cart = (loaded != null) ? loaded : new ArrayList<>();
    }

    public void addProduct(Product product) {
        cart.add(product);
        save();
        System.out.println(" Added to cart: " + product);
    }

    public void removeProduct(int id) {
        boolean removed = cart.removeIf(p -> p.getId() == id);
        if (removed) {
            save();
            System.out.println(" Product with ID " + id + " removed.");
        } else {
            System.out.println(" No product found with ID " + id);
        }
    }

    public void calculateTotal() {
        double total = cart.stream()
                .mapToDouble(p -> p.getPrice() * p.getQuantity())
                .sum();
        System.out.printf(" Total: %.2f €%n", total);
    }

    private void save() {
        JsonUtil.saveToFile(cart);
    }
}
