package com.warehouse.service;

import java.util.*;
import com.warehouse.model.Product;

public class Warehouse {
    private Map<String, Product> inventory = new HashMap<String, Product>();
    private List<StockObserver> observers = new ArrayList<StockObserver>();

    public void addObserver(StockObserver observer) { observers.add(observer); }

    private void notifyLowStock(Product p) {
        for (StockObserver obs : observers) obs.onLowStock(p);
    }

    public void addProduct(Product p) {
        inventory.put(p.getProductId(), p);
        System.out.println("Added product: " + p);
    }

    public void receiveShipment(String id, int qty) {
        Product p = inventory.get(id);
        if (p != null) {
            p.increaseQuantity(qty);
            System.out.println("Received shipment: " + qty + " units of " + p.getName());
        } else {
            System.out.println("Invalid Product ID: " + id);
        }
    }

    public void fulfillOrder(String id, int qty) {
        Product p = inventory.get(id);
        if (p != null) {
            try {
                p.decreaseQuantity(qty);
                System.out.println("Fulfilled order: " + qty + " units of " + p.getName());
                if (p.getQuantity() <= p.getReorderThreshold()) notifyLowStock(p);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        } else {
            System.out.println("Invalid Product ID: " + id);
        }
    }

    public void showAllProducts() {
        System.out.println("\n--- Current Inventory ---");
        for (Product p : inventory.values()) System.out.println(p);
    }
}
