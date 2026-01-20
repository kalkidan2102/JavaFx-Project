package com.libroflow.service;

import com.libroflow.model.Book;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookService {

    public static List<Book> getAllBooks() {
        List<Book> books = new ArrayList<>();
        String sql = "SELECT id, title, author, price, stock_quantity FROM books WHERE active = true";

        try (Connection c = DatabaseService.getConnection();
                PreparedStatement ps = c.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                books.add(new Book(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getDouble("price"),
                        rs.getInt("stock_quantity")));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return books;
    }

    public static boolean addBook(String title, String author, double price, int stock) {
        String sql = "INSERT INTO books (title, author, price, stock_quantity) VALUES (?, ?, ?, ?)";
        try (Connection c = DatabaseService.getConnection();
                PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, title);
            ps.setString(2, author);
            ps.setDouble(3, price);
            ps.setInt(4, stock);

            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean updateStock(int bookId, int newStock) {
        String sql = "UPDATE books SET stock_quantity = ? WHERE id = ?";
        try (Connection c = DatabaseService.getConnection();
                PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, newStock);
            ps.setInt(2, bookId);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean deleteBook(int bookId) {
        String sql = "UPDATE books SET active = false WHERE id = ?";
        try (Connection c = DatabaseService.getConnection();
                PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, bookId);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static List<Book> getPurchasedBooks(int userId) {
        List<Book> list = new ArrayList<>();
        String sql = "SELECT DISTINCT b.* FROM books b " +
                "JOIN order_items oi ON b.id = oi.book_id " +
                "JOIN orders o ON o.id = oi.order_id " +
                "WHERE o.user_id = ? AND o.status = 'COMPLETED'";
        try (Connection c = DatabaseService.getConnection();
                PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Book(
                            rs.getInt("id"),
                            rs.getString("title"),
                            rs.getString("author"),
                            rs.getDouble("price"),
                            rs.getInt("stock_quantity")));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
