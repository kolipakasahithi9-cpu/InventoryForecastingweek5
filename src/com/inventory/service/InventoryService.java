package com.inventory.service;

import java.util.ArrayList;

import com.inventory.dao.InventoryDAO;
import com.inventory.model.Inventory;

public class InventoryService {

    InventoryDAO dao = new InventoryDAO();

    // Add Product
    public void addProduct(Inventory inventory) {
        dao.addProduct(inventory);
    }

    // View Products
    public ArrayList<Inventory> viewProducts() {
        return dao.viewProducts();
    }

    // Search Product
    public Inventory searchProduct(int id) {
        return dao.searchProduct(id);
    }

    // Update Product
    public void updateProduct(Inventory inventory) {
        dao.updateProduct(inventory);
    }

    // Delete Product
    public void deleteProduct(int id) {
        dao.deleteProduct(id);
    }

}