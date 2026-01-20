package com.libroflow.controller;

import com.libroflow.SceneManager;
import com.libroflow.model.User;
import com.libroflow.service.UserService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import java.net.URL;
import java.util.ResourceBundle;

public class UserManagementController implements Initializable {

    @FXML
    private TableView<User> userTable;
    @FXML
    private TableColumn<User, String> colUsername;
    @FXML
    private TableColumn<User, String> colRole;
    @FXML
    private TableColumn<User, Boolean> colActive;

    private ObservableList<User> userList = FXCollections.observableArrayList();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        colUsername.setCellValueFactory(new PropertyValueFactory<>("username"));
        colRole.setCellValueFactory(new PropertyValueFactory<>("role"));
        colActive.setCellValueFactory(new PropertyValueFactory<>("active"));

        loadData();
    }

    private void loadData() {
        userList.setAll(UserService.getAllUsers());
        userTable.setItems(userList);
    }

    @FXML
    public void toggleBlockUser() {
        User selected = userTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            boolean newStatus = !selected.isActive();
            if (UserService.updateUserStatus(selected.getId(), newStatus)) {
                loadData();
            }
        }
    }

    @FXML
    public void removeUser() {
        User selected = userTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            UserService.deleteUser(selected.getId());
            loadData();
        }
    }

    @FXML
    public void onBack() {
        SceneManager.switchScene("/fxml/AdminDashboard.fxml", "Admin Dashboard");
    }
}
