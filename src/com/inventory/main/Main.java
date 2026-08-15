
package com.inventory.main;
import com.inventory.util.PythonAPIClient; 

import java.util.ArrayList;
import java.util.Scanner;

import com.inventory.controller.InventoryController;
import com.inventory.model.Inventory;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        InventoryController controller = new InventoryController();

        int choice;
        
        

        do {

        	System.out.println("1. Add Product");
        	System.out.println("2. View Products");
        	System.out.println("3. Search Product");
        	System.out.println("4. Update Product");
        	System.out.println("5. Delete Product");
        	System.out.println("6. Forecast Demand");
        	System.out.println("7. Exit");

        	System.out.print("Enter your choice: ");

        	choice = sc.nextInt();

            switch (choice) {

            case 1:

                Inventory p = new Inventory();

                sc.nextLine();

                System.out.print("Enter Product Name: ");
                p.setProductName(sc.nextLine());

                System.out.print("Enter Category: ");
                p.setCategory(sc.nextLine());

                System.out.print("Enter Stock: ");
                p.setStock(sc.nextInt());

                System.out.print("Enter Price: ");
                p.setPrice(sc.nextDouble());

                System.out.print("Enter Sales: ");
                p.setSales(sc.nextInt());

                sc.nextLine();

                System.out.print("Enter Date (YYYY-MM-DD): ");
                p.setDate(sc.nextLine());

                controller.addProduct(p);

                break;

            case 2:

                ArrayList<Inventory> list = controller.viewProducts();

                System.out.println("\n----- Product List -----");

                for (Inventory item : list) {

                    System.out.println(item);

                }

                break;

            case 3:

                System.out.print("Enter Product ID: ");

                int searchId = sc.nextInt();

                Inventory search = controller.searchProduct(searchId);

                if (search != null) {

                    System.out.println(search);

                } else {

                    System.out.println("Product Not Found");

                }

                break;

            case 4:

                Inventory update = new Inventory();

                System.out.print("Enter Product ID: ");

                update.setId(sc.nextInt());

                sc.nextLine();

                System.out.print("Enter Product Name: ");

                update.setProductName(sc.nextLine());

                System.out.print("Enter Category: ");

                update.setCategory(sc.nextLine());

                System.out.print("Enter Stock: ");

                update.setStock(sc.nextInt());

                System.out.print("Enter Price: ");

                update.setPrice(sc.nextDouble());

                System.out.print("Enter Sales: ");

                update.setSales(sc.nextInt());

                sc.nextLine();

                System.out.print("Enter Date (YYYY-MM-DD): ");

                update.setDate(sc.nextLine());

                controller.updateProduct(update);

                break;

            case 5:

                System.out.print("Enter Product ID: ");

                int deleteId = sc.nextInt();

                controller.deleteProduct(deleteId);

                break;

            case 6:

                System.out.print(
                        "Enter Product ID for Forecast: "
                );

                int forecastId = sc.nextInt();

                Inventory forecastProduct =
                        controller.searchProduct(forecastId);

                if (forecastProduct != null) {

                    System.out.println(
                            "Product Found:"
                    );

                    System.out.println(forecastProduct);

                    System.out.print(
                            "Enter number of days to forecast: "
                    );

                    int days = sc.nextInt();

                    try {

                        String result =
                                PythonAPIClient.getForecast(
                                        forecastProduct.getId(),
                                        forecastProduct.getStock(),
                                        days
                                );

                        System.out.println(
                                "\n========== Forecast Result =========="
                        );

                        System.out.println(result);

                    } catch (Exception e) {

                        System.out.println(
                                "Error connecting to Python API: "
                                        + e.getMessage()
                        );
                    }

                } else {

                    System.out.println(
                            "Product Not Found"
                    );
                }

                break;
            case 7:

                System.out.println("Thank You!");

                break;

            default:

                System.out.println("Invalid Choice");

            }

        } while (choice != 7);

        sc.close();

    }

}