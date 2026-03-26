package service;

import dao.ProductDAO;
import model.Product;

import java.util.List;

public class ProductService {

    private ProductDAO dao = new ProductDAO();

    public void addProduct(Product p) {
        if (dao.addProduct(p)) {
            System.out.println("✔ Product added successfully");
        } else {
            System.out.println("✖ Failed to add product");
        }
    }

    public void showProducts() {
        List<Product> list = dao.getAllProducts();

        if (list.isEmpty()) {
            System.out.println("No products found");
            return;
        }

        for (Product p : list) {
            System.out.println(p.getId() + " | " + p.getName() +
                    " | Qty: " + p.getQuantity() +
                    " | Price: " + p.getPrice());
        }
    }

    public void updateProduct(Product p) {
        if (dao.updateProduct(p)) {
            System.out.println("✔ Updated successfully");
        } else {
            System.out.println("✖ Update failed");
        }
    }

    public void deleteProduct(int id) {
        if (dao.deleteProduct(id)) {
            System.out.println("✔ Deleted successfully");
        } else {
            System.out.println("✖ Delete failed");
        }
    }
}