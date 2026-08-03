package com.inventory.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import com.inventory.model.Inventory;
import com.inventory.util.DBConnection;

public class InventoryDAO {

    // Add Product
    public void addProduct(Inventory inventory) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO inventory(product_name,category,stock,price,sales,date) VALUES(?,?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, inventory.getProductName());
            ps.setString(2, inventory.getCategory());
            ps.setInt(3, inventory.getStock());
            ps.setDouble(4, inventory.getPrice());
            ps.setInt(5, inventory.getSales());
            ps.setString(6, inventory.getDate());

            ps.executeUpdate();

            System.out.println("Product Added Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    // View Products
    public ArrayList<Inventory> viewProducts() {

        ArrayList<Inventory> list = new ArrayList<>();

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM inventory";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Inventory inventory = new Inventory();

                inventory.setId(rs.getInt("id"));
                inventory.setProductName(rs.getString("product_name"));
                inventory.setCategory(rs.getString("category"));
                inventory.setStock(rs.getInt("stock"));
                inventory.setPrice(rs.getDouble("price"));
                inventory.setSales(rs.getInt("sales"));
                inventory.setDate(rs.getString("date"));

                list.add(inventory);

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return list;

    }

    // Search Product
    public Inventory searchProduct(int id) {

        Inventory inventory = null;

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM inventory WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                inventory = new Inventory();

                inventory.setId(rs.getInt("id"));
                inventory.setProductName(rs.getString("product_name"));
                inventory.setCategory(rs.getString("category"));
                inventory.setStock(rs.getInt("stock"));
                inventory.setPrice(rs.getDouble("price"));
                inventory.setSales(rs.getInt("sales"));
                inventory.setDate(rs.getString("date"));

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return inventory;

    }

    // Update Product
    public void updateProduct(Inventory inventory) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "UPDATE inventory SET product_name=?, category=?, stock=?, price=?, sales=?, date=? WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, inventory.getProductName());
            ps.setString(2, inventory.getCategory());
            ps.setInt(3, inventory.getStock());
            ps.setDouble(4, inventory.getPrice());
            ps.setInt(5, inventory.getSales());
            ps.setString(6, inventory.getDate());
            ps.setInt(7, inventory.getId());

            ps.executeUpdate();

            System.out.println("Product Updated Successfully!");

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

    // Delete Product
    public void deleteProduct(int id) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "DELETE FROM inventory WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();

            System.out.println("Product Deleted Successfully!");

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

}