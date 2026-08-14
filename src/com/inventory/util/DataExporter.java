package com.inventory.util;

import java.io.FileWriter;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class DataExporter {

    public static void exportData() {

    	String filePath = "D:\\PATJFS\\InventoryForecasting\\data\\inventory.csv";

        try {

            Connection con = DBConnection.getConnection();

            Statement stmt = con.createStatement();

            String sql = "SELECT id, product_name, category, stock, price, sales, date FROM inventory";

            ResultSet rs = stmt.executeQuery(sql);

            FileWriter writer = new FileWriter(filePath);

            writer.append("id,product_name,category,stock,price,sales,date\n");

            while (rs.next()) {

                writer.append(String.valueOf(rs.getInt("id")));
                writer.append(",");

                writer.append(rs.getString("product_name"));
                writer.append(",");

                writer.append(rs.getString("category"));
                writer.append(",");

                writer.append(String.valueOf(rs.getInt("stock")));
                writer.append(",");

                writer.append(String.valueOf(rs.getDouble("price")));
                writer.append(",");

                writer.append(String.valueOf(rs.getInt("sales")));
                writer.append(",");

                writer.append(rs.getString("date"));

                writer.append("\n");
            }

            writer.flush();
            writer.close();

            System.out.println("Inventory data exported successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        exportData();
    }
}