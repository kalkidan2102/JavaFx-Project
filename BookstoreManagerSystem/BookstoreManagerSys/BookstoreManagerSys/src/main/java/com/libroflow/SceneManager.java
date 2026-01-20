package com.libroflow;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class SceneManager {

    private static Stage mainStage;

    public static void init(Stage stage) {
        mainStage = stage;
    }

    public static void switchScene(String fxml, String title) {
        try {
            // Ensure path starts with / relative to classes root (resources)
            // If the passed string is "/fxml/Login.fxml", it works.
            FXMLLoader loader = new FXMLLoader(SceneManager.class.getResource(fxml));
            Parent root = loader.load();
            
            // Create scene if needed, or update root
            if (mainStage.getScene() == null) {
                mainStage.setScene(new Scene(root));
            } else {
                mainStage.getScene().setRoot(root);
            }
            
            if (title != null) {
                mainStage.setTitle(title);
            }
            mainStage.show();
        } catch (IOException e) {
            System.err.println("Error loading scene: " + fxml);
            e.printStackTrace();
        }
    }
}
