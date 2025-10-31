package com.warehouse.model;

public class Product {
    private String productId;
    private String name;
    private int quantity;
    private int reorderThreshold;

    public Product(String productId, String name, int quantity, int reorderThreshold) {
        this.productId = productId;
        this.name = name;
        this.quantity = quantity;
        this.reorderThreshold = reorderThreshold;
    }

    public String getProductId() { return productId; }
    public String getName() { return name; }
    public int getQuantity() { return quantity; }
    public int getReorderThreshold() { return reorderThreshold; }

    public void increaseQuantity(int amount) {
        if (amount > 0) quantity += amount;
    }

    public void decreaseQuantity(int amount) {
        if (amount > quantity) throw new IllegalArgumentException("Insufficient stock for " + name);
        quantity -= amount;
    }

    @Override
    public String toString() {
        return "Product[ID=" + productId + ", Name=" + name + ", Qty=" + quantity + ", Threshold=" + reorderThreshold + "]";
    }
}
