package com.libroflow.controller;

import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;
import javafx.fxml.Initializable;
import com.libroflow.SceneManager;
import java.net.URL;
import java.util.ResourceBundle;

public class LoginController implements Initializable {

    @FXML
    private TextField username;

    @FXML
    private PasswordField password;

    @FXML
    private Text errorText;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // Init
    }

    @FXML
    private void onLogin() {
        if (username == null || password == null) {
            System.err.println("Controls not injected!");
            return;
        }

        String user = username.getText();
        String pass = password.getText();

        // Check against database
        com.libroflow.model.User userObj = com.libroflow.service.AuthService.login(user, pass);

        if (userObj != null) {
            com.libroflow.SessionManager.setCurrentUser(userObj);
            String role = userObj.getRole();
            errorText.setText("Login Successful! Role: " + role);
            if ("ADMIN".equalsIgnoreCase(role)) {
                SceneManager.switchScene("/fxml/AdminDashboard.fxml", "Admin Dashboard");
            } else {
                // Assuming CustomerDashboard.fxml exists
                SceneManager.switchScene("/fxml/CustomerDashboard.fxml", "Customer Dashboard");
            }
        } else {
            errorText.setText("Invalid credentials");
        }
    }

    @FXML
    private void onRegister() {
        SceneManager.switchScene("/fxml/Register.fxml", "Register New User");
    }
}
