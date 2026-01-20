package com.libroflow.service;

import com.libroflow.model.Book;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class CartService {
    private static final ObservableList<Book> cartItems = FXCollections.observableArrayList();

    public static void addToCart(Book book) {
        cartItems.add(book);
    }

    public static void removeFromCart(Book book) {
        cartItems.remove(book);
    }

    public static void clearCart() {
        cartItems.clear();
    }

    public static ObservableList<Book> getCartItems() {
        return cartItems;
    }

    public static double getTotal() {
        return cartItems.stream().mapToDouble(Book::getPrice).sum();
    }
}
