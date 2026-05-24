package com.company.inventory.controller;

import com.company.inventory.model.Product;
import com.company.inventory.store.InventoryStore;
import com.company.inventory.util.ProductFormValidator;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class InventoryController {

    public void showInventoryWindow(Stage stage) {
        VBox root = new VBox(10);
        root.setStyle("-fx-padding: 20;");

        TextField nameField = new TextField();
        nameField.setPromptText("Product Name");

        TextField qtyField = new TextField();
        qtyField.setPromptText("Quantity");

        TextField priceField = new TextField();
        priceField.setPromptText("Price");

        TextField categoryField = new TextField();
        categoryField.setPromptText("Category");

        Button addBtn = new Button("Add Product");
        Label messageLabel = new Label();

        addBtn.setOnAction(e -> {
            try {
                String name = nameField.getText();
                int qty = Integer.parseInt(qtyField.getText());
                double price = Double.parseDouble(priceField.getText());
                String category = categoryField.getText();

                Product p = new Product(0, name, qty, price, category);

                String error = ProductFormValidator.validate(p);
                if (error != null) {
                    messageLabel.setText("ERROR: " + error);
                    return;
                }

                InventoryStore.addProduct(p);
                messageLabel.setText("Added! Total products: " + InventoryStore.getAllProducts().size());

            } catch (NumberFormatException ex) {
                messageLabel.setText("ERROR: Invalid number format");
            }
        });

        root.getChildren().addAll(
            new Label("Inventory Manager"),
            nameField, qtyField, priceField, categoryField,
            addBtn, messageLabel
        );

        stage.setScene(new Scene(root, 300, 300));
        stage.show();
    }
}
