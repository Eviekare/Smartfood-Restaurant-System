package Database.connection.system;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import smart.food.restaurant.system.Order;
import smart.food.restaurant.system.OrderDetail;
import smart.food.restaurant.system.MenuItems;

public class OrderDAO {
    private Connection connection;
    
    public OrderDAO() {
        this.connection = DBConnection.getConnection();
    }

    // Insert a new order and its details
    public int insertOrder(Order order, List<OrderDetail> orderDetails) {
        int orderId = -1;
        String orderQuery = "INSERT INTO orders (table_number, user_id, status, created_at) VALUES (?, ?, ?, NOW())";
        String orderDetailQuery = "INSERT INTO order_details (order_id, item_id, quantity, subtotal) VALUES (?, ?, ?, ?)";
        
        try {
            connection.setAutoCommit(false);
            
            // Insert order
            PreparedStatement orderStmt = connection.prepareStatement(orderQuery, Statement.RETURN_GENERATED_KEYS);
            orderStmt.setInt(1, order.getTableNumber());
            orderStmt.setInt(2, order.getWaiterId());
            orderStmt.setString(3, "Pending");
            orderStmt.executeUpdate();
            
            ResultSet rs = orderStmt.getGeneratedKeys();
            if (rs.next()) {
                orderId = rs.getInt(1);
            }
            
            // Insert order details
            PreparedStatement detailStmt = connection.prepareStatement(orderDetailQuery);
            for (OrderDetail detail : orderDetails) {
                detailStmt.setInt(1, orderId);
                detailStmt.setInt(2, detail.getMenuItemId());
                detailStmt.setInt(3, detail.getQuantity());
                detailStmt.setDouble(4, detail.getPrice());
                detailStmt.executeUpdate();
            }
            
            connection.commit();
            return orderId;
        } catch (SQLException e) {
            try {
                connection.rollback();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            e.printStackTrace();
            return -1;
        } finally {
            try {
                connection.setAutoCommit(true);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    // Fetch all pending orders
    public List<Order> getPendingOrders() {
        List<Order> orders = new ArrayList<>();
        String query = "SELECT * FROM orders WHERE status = 'Pending' ORDER BY order_time DESC";
        
        try (PreparedStatement stmt = connection.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Order order = new Order(
                        rs.getInt("id"),
                        rs.getInt("table_number"),
                        rs.getInt("waiter_id"),
                        rs.getString("status"),
                        rs.getTimestamp("order_time")
                );
                orders.add(order);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return orders;
    }
    
    // Update order status
    public boolean updateOrderStatus(int orderId, String status) {
        String query = "UPDATE orders SET status = ? WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setString(1, status);
            stmt.setInt(2, orderId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
        
    }
    
    public List<OrderDetail> getAllOrderDetails() {
    List<OrderDetail> orderDetails = new ArrayList<>();
    String query = "SELECT * FROM order_details";

    try (PreparedStatement stmt = connection.prepareStatement(query);
         ResultSet rs = stmt.executeQuery()) {
        while (rs.next()) {
            OrderDetail detail = new OrderDetail(
                rs.getInt("order_detail_id"),
                rs.getInt("order_id"),
                rs.getInt("item_id"),
                rs.getInt("quantity"),
                rs.getDouble("subtotal")
            );
            orderDetails.add(detail);
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return orderDetails;
}


    public List<OrderDetail> getOrderDetails(int testOrderId) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}