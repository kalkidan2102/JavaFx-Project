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
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import java.net.URL;
import java.util.ResourceBundle;

public class InventoryController implements Initializable {

    @FXML
    private TableView<Book> inventoryTable;
    @FXML
    private TableColumn<Book, Integer> colId;
    @FXML
    private TableColumn<Book, String> colTitle;
    @FXML
    private TableColumn<Book, String> colAuthor;
    @FXML
    private TableColumn<Book, Double> colPrice;
    @FXML
    private TableColumn<Book, Integer> colStock;

    @FXML
    private TextField titleField;
    @FXML
    private TextField authorField;
    @FXML
    private TextField priceField;
    @FXML
    private TextField stockField;

    private ObservableList<Book> bookList = FXCollections.observableArrayList();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colTitle.setCellValueFactory(new PropertyValueFactory<>("title"));
        colAuthor.setCellValueFactory(new PropertyValueFactory<>("author"));
        colPrice.setCellValueFactory(new PropertyValueFactory<>("price"));
        colStock.setCellValueFactory(new PropertyValueFactory<>("stock"));

        loadData();

        inventoryTable.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                titleField.setText(newSelection.getTitle());
                authorField.setText(newSelection.getAuthor());
                priceField.setText(String.valueOf(newSelection.getPrice()));
                stockField.setText(String.valueOf(newSelection.getStock()));
            }
        });
    }

    private void loadData() {
        bookList.setAll(BookService.getAllBooks());
        inventoryTable.setItems(bookList);
    }

    @FXML
    public void addBook() {
        try {
            String title = titleField.getText();
            String author = authorField.getText();
            double price = Double.parseDouble(priceField.getText());
            int stock = Integer.parseInt(stockField.getText());

            if (BookService.addBook(title, author, price, stock)) {
                loadData();
                clearFields();
            } else {
                System.err.println("Failed to add book");
            }
        } catch (NumberFormatException e) {
            System.err.println("Invalid number format involved in adding book");
        }
    }

    @FXML
    public void updateStock() {
        Book selected = inventoryTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            String text = stockField.getText();
            try {
                int newStock = Integer.parseInt(text.trim());
                if (BookService.updateStock(selected.getId(), newStock)) {
                    loadData();
                    stockField.clear();
                }
            } catch (NumberFormatException e) {
                System.err.println("Invalid stock format. Input was: '" + text + "'");
            }
        } else {
            System.err.println("No book selected for update.");
        }
    }

    @FXML
    public void deleteBook() {
        Book selected = inventoryTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            try {
                if (BookService.deleteBook(selected.getId())) {
                    loadData();
                } else {
                    System.err.println("Failed to remove book. It may be referenced in orders.");
                }
            } catch (Exception e) {
                System.err.println("Critical error removing book: " + e.getMessage());
            }
        }
    }

    private void clearFields() {
        titleField.clear();
        authorField.clear();
        priceField.clear();
        stockField.clear();
    }

    @FXML
    public void onBack() {
        SceneManager.switchScene("/fxml/AdminDashboard.fxml", "Admin Dashboard");
    }
}
