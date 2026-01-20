package com.libroflow.controller;

import com.libroflow.SceneManager;
import com.libroflow.SessionManager;
import com.libroflow.model.Book;
import com.libroflow.service.BookService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.net.URL;
import java.util.ResourceBundle;

public class MyBooksController implements Initializable {

    @FXML
    private TableView<Book> bookTable;
    @FXML
    private TableColumn<Book, String> colTitle;
    @FXML
    private TableColumn<Book, String> colAuthor;

    private ObservableList<Book> bookList = FXCollections.observableArrayList();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        colTitle.setCellValueFactory(new PropertyValueFactory<>("title"));
        colAuthor.setCellValueFactory(new PropertyValueFactory<>("author"));

        loadData();
    }

    private void loadData() {
        if (SessionManager.getCurrentUser() != null) {
            bookList.setAll(BookService.getPurchasedBooks(SessionManager.getCurrentUser().getId()));
            bookTable.setItems(bookList);
        }
    }

    @FXML
    public void onBack() {
        SceneManager.switchScene("/fxml/CustomerDashboard.fxml", "Customer Dashboard");
    }
}
