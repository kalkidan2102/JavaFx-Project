package com.libroflow.controller;

import com.libroflow.SceneManager;
import com.libroflow.service.OrderService;
import com.libroflow.service.UserService;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.text.Text;
import java.net.URL;
import java.util.ResourceBundle;

public class AdminDashboardController implements Initializable {

    @FXML
    private Text userCount;

    @FXML
    private Text salesCount;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        int users = UserService.getUserCount();
        double sales = OrderService.getTotalSales();

        userCount.setText(String.valueOf(users));
        salesCount.setText(String.format("$%.2f", sales));
    }

    @FXML
    public void users() {
        SceneManager.switchScene("/fxml/UserManagement.fxml", "User Management");
    }

    @FXML
    public void inventory() {
        SceneManager.switchScene("/fxml/Inventory.fxml", "Inventory Management");
    }

    @FXML
    public void orders() {
        SceneManager.switchScene("/fxml/OrderManagement.fxml", "Order Management");
    }

    @FXML
    public void logout() {
        com.libroflow.SessionManager.logout();
        SceneManager.switchScene("/fxml/Login.fxml", "Login");
    }
}
