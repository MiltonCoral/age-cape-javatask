package com.company.inventory.util;

import com.company.inventory.model.Product;

public class ProductFormValidator {

    public static String validate(Product p) {
        if (p.getName() == null || p.getName().trim().isEmpty()) {
            return "Name is required";
        }
        if (p.getQuantity() < 0) {
            return "Quantity cannot be negative";
        }
        if (p.getPrice() < 0) {
            return "Price cannot be negative";
        }
        if (p.getCategory() == null || p.getCategory().trim().isEmpty()) {
            return "Category is required";
        }
        return null;
    }
}
