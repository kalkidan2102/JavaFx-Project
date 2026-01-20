package com.libroflow.controller;

import com.libroflow.SceneManager;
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

public class BookCatalogController implements Initializable {

    @FXML
    private TableView<Book> bookTable;
    @FXML
    private TableColumn<Book, String> colTitle;
    @FXML
    private TableColumn<Book, String> colAuthor;
    @FXML
    private TableColumn<Book, Double> colPrice;
    @FXML
    private TableColumn<Book, Integer> colStock;

    private ObservableList<Book> bookList = FXCollections.observableArrayList();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        colTitle.setCellValueFactory(new PropertyValueFactory<>("title"));
        colAuthor.setCellValueFactory(new PropertyValueFactory<>("author"));
        colPrice.setCellValueFactory(new PropertyValueFactory<>("price"));
        colStock.setCellValueFactory(new PropertyValueFactory<>("stock"));

        loadData();
    }

    private void loadData() {
        bookList.setAll(BookService.getAllBooks());
        bookTable.setItems(bookList);
    }

    @FXML
    public void addToCart() {
        Book selected = bookTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            com.libroflow.service.CartService.addToCart(selected);
            System.out.println("Added to Cart: " + selected.getTitle());
        }
    }

    @FXML
    public void onBack() {
        SceneManager.switchScene("/fxml/CustomerDashboard.fxml", "Customer Dashboard");
    }
}
