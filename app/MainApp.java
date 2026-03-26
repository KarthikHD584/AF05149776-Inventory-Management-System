package app;

import model.Product;
import service.ProductService;
import util.InputHelper;

public class MainApp {

    public static void main(String[] args) {

        ProductService service = new ProductService();

        while (true) {
            System.out.println("\n=== Inventory System ===");
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Update Product");
            System.out.println("4. Delete Product");
            System.out.println("5. Exit");

            int choice = InputHelper.getInt("Choose: ");

            switch (choice) {
                case 1:
                    String name = InputHelper.getString("Name: ");
                    int qty = InputHelper.getInt("Quantity: ");
                    double price = InputHelper.getDouble("Price: ");
                    service.addProduct(new Product(name, qty, price));
                    break;

                case 2:
                    service.showProducts();
                    break;

                case 3:
                    int id = InputHelper.getInt("ID: ");
                    String newName = InputHelper.getString("New Name: ");
                    int newQty = InputHelper.getInt("New Quantity: ");
                    double newPrice = InputHelper.getDouble("New Price: ");
                    service.updateProduct(new Product(id, newName, newQty, newPrice));
                    break;

                case 4:
                    int delId = InputHelper.getInt("ID: ");
                    service.deleteProduct(delId);
                    break;

                case 5:
                    System.out.println("Goodbye!");
                    System.exit(0);
            }
        }
    }
}