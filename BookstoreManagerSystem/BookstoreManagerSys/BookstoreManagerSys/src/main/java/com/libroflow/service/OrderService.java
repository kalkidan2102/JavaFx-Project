package com.libroflow.service;

import com.libroflow.model.Order;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class OrderService {

    public static List<Order> getOrdersByUser(int userId) {
        List<Order> list = new ArrayList<>();
        String sql = "SELECT * FROM orders WHERE user_id = ? ORDER BY created_at DESC";
        try (Connection c = DatabaseService.getConnection();
                PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Order(
                            rs.getInt("id"),
                            rs.getInt("user_id"),
                            rs.getDouble("total_amount"),
                            rs.getString("status"),
                            rs.getString("created_at") != null ? rs.getString("created_at") : ""));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public static List<Order> getAllOrders() {
        List<Order> list = new ArrayList<>();
        String sql = "SELECT * FROM orders ORDER BY created_at DESC";
        try (Connection c = DatabaseService.getConnection();
                PreparedStatement ps = c.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Order(
                        rs.getInt("id"),
                        rs.getInt("user_id"),
                        rs.getDouble("total_amount"),
                        rs.getString("status"),
                        rs.getString("created_at") != null ? rs.getString("created_at") : ""));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public static boolean updateOrderStatus(int orderId, String newStatus) {
        String currentStatusSql = "SELECT status FROM orders WHERE id = ?";
        String updateSql = "UPDATE orders SET status = ? WHERE id = ?";
        String getItemsSql = "SELECT book_id, quantity FROM order_items WHERE order_id = ?";
        String reduceStockSql = "UPDATE books SET stock_quantity = stock_quantity - ? WHERE id = ?";
        String restoreStockSql = "UPDATE books SET stock_quantity = stock_quantity + ? WHERE id = ?";

        try (Connection c = DatabaseService.getConnection()) {
            c.setAutoCommit(false);
            try {
                String currentStatus = "";
                try (PreparedStatement ps = c.prepareStatement(currentStatusSql)) {
                    ps.setInt(1, orderId);
                    try (ResultSet rs = ps.executeQuery()) {
                        if (rs.next())
                            currentStatus = rs.getString("status");
                    }
                }

                // If becoming COMPLETED: reduce stock
                if ("COMPLETED".equalsIgnoreCase(newStatus) && !"COMPLETED".equalsIgnoreCase(currentStatus)) {
                    try (PreparedStatement psItems = c.prepareStatement(getItemsSql);
                            PreparedStatement psReduce = c.prepareStatement(reduceStockSql)) {
                        psItems.setInt(1, orderId);
                        try (ResultSet rs = psItems.executeQuery()) {
                            while (rs.next()) {
                                psReduce.setInt(1, rs.getInt("quantity"));
                                psReduce.setInt(2, rs.getInt("book_id"));
                                psReduce.addBatch();
                            }
                        }
                        psReduce.executeBatch();
                    }
                }

                // If WAS completed but now something else: restore stock
                if (!"COMPLETED".equalsIgnoreCase(newStatus) && "COMPLETED".equalsIgnoreCase(currentStatus)) {
                    try (PreparedStatement psItems = c.prepareStatement(getItemsSql);
                            PreparedStatement psRestore = c.prepareStatement(restoreStockSql)) {
                        psItems.setInt(1, orderId);
                        try (ResultSet rs = psItems.executeQuery()) {
                            while (rs.next()) {
                                psRestore.setInt(1, rs.getInt("quantity"));
                                psRestore.setInt(2, rs.getInt("book_id"));
                                psRestore.addBatch();
                            }
                        }
                        psRestore.executeBatch();
                    }
                }

                try (PreparedStatement ps = c.prepareStatement(updateSql)) {
                    ps.setString(1, newStatus);
                    ps.setInt(2, orderId);
                    ps.executeUpdate();
                }

                c.commit();
                return true;
            } catch (Exception e) {
                c.rollback();
                e.printStackTrace();
                return false;
            } finally {
                c.setAutoCommit(true);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean createOrder(int userId, double totalAmount, List<com.libroflow.model.Book> items) {
        String orderSql = "INSERT INTO orders (user_id, total_amount, status) VALUES (?, ?, 'PENDING') RETURNING id";
        String itemSql = "INSERT INTO order_items (order_id, book_id, quantity, price_at_time) VALUES (?, ?, ?, ?)";

        try (Connection c = DatabaseService.getConnection()) {
            c.setAutoCommit(false);
            try {
                int orderId;
                try (PreparedStatement ops = c.prepareStatement(orderSql)) {
                    ops.setInt(1, userId);
                    ops.setDouble(2, totalAmount);
                    try (ResultSet rs = ops.executeQuery()) {
                        if (rs.next()) {
                            orderId = rs.getInt(1);
                        } else {
                            throw new SQLException("Failed to get order ID");
                        }
                    }
                }

                try (PreparedStatement ips = c.prepareStatement(itemSql)) {
                    for (com.libroflow.model.Book book : items) {
                        ips.setInt(1, orderId);
                        ips.setInt(2, book.getId());
                        ips.setInt(3, 1); // For now, quantity is always 1 per item
                        ips.setDouble(4, book.getPrice());
                        ips.addBatch();
                    }
                    ips.executeBatch();
                }

                c.commit();
                return true;
            } catch (Exception e) {
                c.rollback();
                e.printStackTrace();
                return false;
            } finally {
                c.setAutoCommit(true);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static double getTotalSales() {
        String sql = "SELECT SUM(total_amount) FROM orders WHERE status = 'COMPLETED'";
        try (Connection c = DatabaseService.getConnection();
                PreparedStatement ps = c.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return rs.getDouble(1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0.0;
    }
}
