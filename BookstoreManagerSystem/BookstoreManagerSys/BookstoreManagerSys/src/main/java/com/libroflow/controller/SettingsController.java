package com.libroflow.controller;

import com.libroflow.SceneManager;
import javafx.fxml.FXML;

public class SettingsController {

    @FXML
    public void onBack() {
        // Assuming we want to go back to Admin Dashboard (or potentially Customer, but
        // sticking to logic)
        SceneManager.switchScene("/fxml/AdminDashboard.fxml", "Admin Dashboard");
    }
}
