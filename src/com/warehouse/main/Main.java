package com.warehouse.main;

import com.warehouse.model.Product;
import com.warehouse.service.*;

public class Main {
    public static void main(String[] args) {
        Warehouse warehouse = new Warehouse();
        warehouse.addObserver(new AlertService());

        Product laptop = new Product("P001", "Laptop", 0, 5);
        warehouse.addProduct(laptop);

        warehouse.receiveShipment("P001", 10);
        warehouse.fulfillOrder("P001", 6);
        warehouse.showAllProducts();
    }
}
