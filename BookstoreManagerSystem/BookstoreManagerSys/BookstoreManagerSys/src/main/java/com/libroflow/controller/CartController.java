package com.libroflow.controller;

import com.libroflow.SceneManager;
import com.libroflow.SessionManager;
import com.libroflow.model.Book;
import com.libroflow.service.CartService;
import com.libroflow.service.OrderService;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ListView;
import javafx.scene.text.Text;

import java.net.URL;
import java.util.ResourceBundle;

public class CartController implements Initializable {

    @FXML
    private ListView<Book> cartList;

    @FXML
    private Text totalText;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        cartList.setItems(CartService.getCartItems());
        updateTotal();
    }

    private void updateTotal() {
        totalText.setText(String.format("$%.2f", CartService.getTotal()));
    }

    @FXML
    public void remove() {
        Book selected = cartList.getSelectionModel().getSelectedItem();
        if (selected != null) {
            CartService.removeFromCart(selected);
            updateTotal();
        }
    }

    @FXML
    public void clear() {
        CartService.clearCart();
        updateTotal();
    }

    @FXML
    public void checkout() {
        if (CartService.getCartItems().isEmpty()) {
            System.out.println("Cart is empty!");
            return;
        }

        if (SessionManager.getCurrentUser() == null) {
            System.err.println("No user logged in!");
            return;
        }

        boolean success = OrderService.createOrder(SessionManager.getCurrentUser().getId(), CartService.getTotal(),
                CartService.getCartItems());
        if (success) {
            System.out.println("Checkout successful!");
            CartService.clearCart();
            updateTotal();
            SceneManager.switchScene("/fxml/CustomerDashboard.fxml", "Customer Dashboard");
        } else {
            System.err.println("Checkout failed!");
        }
    }

    @FXML
    public void onBack() {
        SceneManager.switchScene("/fxml/CustomerDashboard.fxml", "Customer Dashboard");
    }
}
