package com.libroflow.controller;

import com.libroflow.SceneManager;
import javafx.fxml.FXML;

public class CustomerDashboardController {

    @FXML
    public void catalog() {
        SceneManager.switchScene("/fxml/BookCatalog.fxml", "Book Catalog");
    }

    @FXML
    public void cart() {
        SceneManager.switchScene("/fxml/Cart.fxml", "Shopping Cart");
    }

    @FXML
    public void myBooks() {
        SceneManager.switchScene("/fxml/MyBooks.fxml", "My Purchased Books");
    }

    @FXML
    public void orders() {
        SceneManager.switchScene("/fxml/OrderHistory.fxml", "Order History");
    }

    @FXML
    public void onLogout() {
        com.libroflow.SessionManager.logout();
        SceneManager.switchScene("/fxml/Login.fxml", "Login");
    }
}
