/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package smart.food.restaurant.system;

import java.sql.Timestamp;
 import java.time.LocalDateTime;

/**
 *
 * @author Administrator
 */
public class Order { 
    private int order_id;
    private int user_id;
    private int table_number;
    private String status;  // 'Pending', 'Preparing', 'Completed', or 'Cancelled'
    private double total_price;
    private LocalDateTime created_at;  // Timestamp when the order was created

    // Constructor
    public Order(int order_id, int waiter_id, int table_number, String status, double total_price, LocalDateTime created_at) {
        this.order_id = order_id;
        this.user_id = waiter_id;
        this.table_number = table_number;
        this.status = status;
        this.total_price = total_price;
        this.created_at = created_at;
    }

    public Order(int aInt, int aInt0, int aInt1, String string, Timestamp timestamp) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    // Getters and Setters
    public int getOrderId() {
        return order_id;
    }

    public void setOrderId(int order_id) {
        this.order_id = order_id;
    }

    public int getWaiterId() {
        return user_id;
    }

    public void setWaiterId(int waiter_id) {
        this.user_id = waiter_id;
    }

    public int getTableNumber() {
        return table_number;
    }

    public void setTableNumber(int table_number) {
        this.table_number = table_number;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getTotalPrice() {
        return total_price;
    }

    public void setTotalPrice(double total_price) {
        this.total_price = total_price;
    }

    public LocalDateTime getCreatedAt() {
        return created_at;
    }

    public void setCreatedAt(LocalDateTime created_at) {
        this.created_at = created_at;
    }

    @Override
    public String toString() {
        return "Order{" +
                "orderId=" + order_id +
                ", waiterId=" + user_id +
                ", tableNumber=" + table_number +
                ", status='" + status + '\'' +
                ", totalPrice=" + total_price +
                ", createdAt=" + created_at +
                '}';
    }

    public int getUserId() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}

    
    
    

