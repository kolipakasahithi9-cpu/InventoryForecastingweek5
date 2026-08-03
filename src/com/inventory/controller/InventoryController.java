package com.inventory.controller;

import java.util.ArrayList;

import com.inventory.model.Inventory;
import com.inventory.service.InventoryService;

public class InventoryController {

    InventoryService service = new InventoryService();

    // Add Product
    public void addProduct(Inventory inventory) {
        service.addProduct(inventory);
    }

    // View Products
    public ArrayList<Inventory> viewProducts() {
        return service.viewProducts();
    }

    // Search Product
    public Inventory searchProduct(int id) {
        return service.searchProduct(id);
    }

    // Update Product
    public void updateProduct(Inventory inventory) {
        service.updateProduct(inventory);
    }

    // Delete Product
    public void deleteProduct(int id) {
        service.deleteProduct(id);
    }

}