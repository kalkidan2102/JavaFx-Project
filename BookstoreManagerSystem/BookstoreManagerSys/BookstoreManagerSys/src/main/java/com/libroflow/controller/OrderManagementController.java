package com.libroflow.controller;

import com.libroflow.SceneManager;
import com.libroflow.model.Order;
import com.libroflow.service.OrderService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import java.net.URL;
import java.util.ResourceBundle;

public class OrderManagementController implements Initializable {

    @FXML
    private TableView<Order> orderTable;
    @FXML
    private TableColumn<Order, Integer> colId;
    @FXML
    private TableColumn<Order, Integer> colUser;
    @FXML
    private TableColumn<Order, Double> colAmount;
    @FXML
    private TableColumn<Order, String> colStatus;
    @FXML
    private TableColumn<Order, String> colDate;

    @FXML
    private ComboBox<String> statusCombo;

    private ObservableList<Order> orderList = FXCollections.observableArrayList();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colUser.setCellValueFactory(new PropertyValueFactory<>("userId"));
        colAmount.setCellValueFactory(new PropertyValueFactory<>("totalAmount"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("createdAt"));

        statusCombo.setItems(FXCollections.observableArrayList("PENDING", "COMPLETED", "CANCELLED"));

        loadData();
    }

    private void loadData() {
        orderList.setAll(OrderService.getAllOrders());
        orderTable.setItems(orderList);
    }

    @FXML
    public void updateStatus() {
        Order selected = orderTable.getSelectionModel().getSelectedItem();
        String newStatus = statusCombo.getValue();
        if (selected != null && newStatus != null) {
            if (OrderService.updateOrderStatus(selected.getId(), newStatus)) {
                loadData();
            }
        }
    }

    @FXML
    public void onBack() {
        SceneManager.switchScene("/fxml/AdminDashboard.fxml", "Admin Dashboard");
    }
}
