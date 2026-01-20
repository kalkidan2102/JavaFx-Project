package com.libroflow;

import javafx.application.Application;
import javafx.stage.Stage;
import com.libroflow.service.DatabaseService;

public class App extends Application {

    @Override
    public void start(Stage stage) {
        DatabaseService.initDatabase();
        SceneManager.init(stage);
        SceneManager.switchScene("/fxml/Login.fxml", "LibroFlow Login");
    }

    public static void main(String[] args) {
        launch();
    }
}
