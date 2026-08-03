package com.inventory.model;

public class Inventory {

    private int id;
    private String productName;
    private String category;
    private int stock;
    private double price;
    private int sales;
    private String date;

    // Default Constructor
    public Inventory() {

    }

    // Parameterized Constructor
    public Inventory(int id, String productName, String category,
                     int stock, double price, int sales, String date) {

        this.id = id;
        this.productName = productName;
        this.category = category;
        this.stock = stock;
        this.price = price;
        this.sales = sales;
        this.date = date;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getSales() {
        return sales;
    }

    public void setSales(int sales) {
        this.sales = sales;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    @Override
    public String toString() {
        return "Inventory [id=" + id +
               ", productName=" + productName +
               ", category=" + category +
               ", stock=" + stock +
               ", price=" + price +
               ", sales=" + sales +
               ", date=" + date + "]";
    }
}