package com.libroflow.controller;

import com.libroflow.SceneManager;
import com.libroflow.SessionManager;
import com.libroflow.model.Order;
import com.libroflow.service.OrderService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.net.URL;
import java.util.ResourceBundle;

public class OrderHistoryController implements Initializable {

    @FXML
    private TableView<Order> historyTable;
    @FXML
    private TableColumn<Order, Integer> colId;
    @FXML
    private TableColumn<Order, String> colDate;
    @FXML
    private TableColumn<Order, String> colStatus;
    @FXML
    private TableColumn<Order, Double> colTotal;

    private ObservableList<Order> orderList = FXCollections.observableArrayList();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("createdAt"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        colTotal.setCellValueFactory(new PropertyValueFactory<>("totalAmount"));

        loadData();
    }

    private void loadData() {
        if (SessionManager.getCurrentUser() != null) {
            orderList.setAll(OrderService.getOrdersByUser(SessionManager.getCurrentUser().getId()));
            historyTable.setItems(orderList);
        }
    }

    @FXML
    public void onBack() {
        SceneManager.switchScene("/fxml/CustomerDashboard.fxml", "Customer Dashboard");
    }
}
