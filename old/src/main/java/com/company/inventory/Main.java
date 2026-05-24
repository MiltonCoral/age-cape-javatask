package com.company.inventory;

import com.company.inventory.controller.InventoryController;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        InventoryController controller = new InventoryController();
        controller.showInventoryWindow(primaryStage);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
