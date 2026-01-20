package com.libroflow.controller;

import com.libroflow.SceneManager;
import com.libroflow.service.AuthService;
import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;

public class RegistrationController {

    @FXML
    private TextField nameField;
    @FXML
    private TextField emailField;
    @FXML
    private TextField usernameField;
    @FXML
    private TextField phoneField;
    @FXML
    private PasswordField passwordField;
    @FXML
    private PasswordField confirmField;
    @FXML
    private Text statusText;

    @FXML
    public void onRegister() {
        String name = nameField.getText();
        String email = emailField.getText();
        String username = usernameField.getText();
        String phone = phoneField.getText();
        String pass = passwordField.getText();
        String confirm = confirmField.getText();

        if (username.isEmpty() || pass.isEmpty()) {
            statusText.setText("Username and Password are required.");
            return;
        }

        if (!pass.equals(confirm)) {
            statusText.setText("Passwords do not match.");
            return;
        }

        boolean success = AuthService.registerUser(name, username, email, phone, pass);
        if (success) {
            statusText.setText("Registration successful! Redirecting...");
            SceneManager.switchScene("/fxml/Login.fxml", "Login");
        } else {
            statusText.setText("Registration failed. Username may exist.");
        }
    }

    @FXML
    public void onClear() {
        if (nameField != null)
            nameField.clear();
        if (emailField != null)
            emailField.clear();
        if (usernameField != null)
            usernameField.clear();
        if (phoneField != null)
            phoneField.clear();
        if (passwordField != null)
            passwordField.clear();
        if (confirmField != null)
            confirmField.clear();
        if (statusText != null)
            statusText.setText("");
    }

    @FXML
    public void onBack() {
        SceneManager.switchScene("/fxml/Login.fxml", "Login");
    }
}
