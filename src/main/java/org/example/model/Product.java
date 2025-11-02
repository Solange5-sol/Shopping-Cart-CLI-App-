package org.example.model;

public class Product {
    private static int counter = 1;
    private int id;
    private String name;
    private double price;
    private int quantity;

    public Product(String name, double price, int quantity) {
        this.id = counter++;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }
    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }
    @Override
    public String toString() {
        return String.format("[%d] %s - %.2f € x %d", id, name, price, quantity);
    }
}