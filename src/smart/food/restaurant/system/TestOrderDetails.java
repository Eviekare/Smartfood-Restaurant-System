/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package smart.food.restaurant.system;

import Database.connection.system.OrderDAO;
import java.util.List;

/**
 *
 * @author Administrator
 */
public class TestOrderDetails {
        public static void main(String[] args) {
        // Create an instance of OrderDAO
        OrderDAO orderDAO = new OrderDAO();

        // Test with an order ID (use an actual order ID from your database)
        int testOrderId = 3; // Replace with a valid ID in your orders table

        // Call the getOrderDetails method
        List<OrderDetail> orderDetails = orderDAO.getOrderDetails(testOrderId);

        // Print the results
        if (orderDetails.isEmpty()) {
            System.out.println("No order details found for order ID: " + testOrderId);
        } else {
            for (OrderDetail detail : orderDetails) {
                System.out.println(detail); // This uses the toString() method of OrderDetail
            }
        }
    }
}
    

