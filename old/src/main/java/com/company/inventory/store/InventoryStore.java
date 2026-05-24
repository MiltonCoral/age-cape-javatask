package com.company.inventory.store;

import com.company.inventory.model.Product;
import java.util.ArrayList;
import java.util.List;

public class InventoryStore {
    private static ArrayList<Product> products = new ArrayList<>();
    private static int nextId = 1;

    public static void addProduct(Product p) {
        p.setId(nextId++);
        products.add(p);
    }

    public static List<Product> getAllProducts() {
        return new ArrayList<>(products);
    }

    public static Product findById(int id) {
        for (Product p : products) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    public static boolean updateProduct(int id, Product updated) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId() == id) {
                updated.setId(id);
                products.set(i, updated);
                return true;
            }
        }
        return false;
    }

    public static boolean deleteProduct(int id) {
        return products.removeIf(p -> p.getId() == id);
    }
}
