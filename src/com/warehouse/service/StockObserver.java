package com.warehouse.service;

import com.warehouse.model.Product;

public interface StockObserver {
    void onLowStock(Product product);
}
