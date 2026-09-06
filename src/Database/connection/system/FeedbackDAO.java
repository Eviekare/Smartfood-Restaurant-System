/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Database.connection.system;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import smart. food.restaurant.system.Feedback;

/**
 *
 * @author Administrator
 */
public class FeedbackDAO {
    // Method to insert feedback
    public boolean insertFeedback(Feedback feedback) {
        String sql = "INSERT INTO feedback (order_id, submitted_by, rating, comments) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, feedback.getOrderId());
            stmt.setInt(2, feedback.getSubmittedBy());
            stmt.setInt(3, feedback.getRating());
            stmt.setString(4, feedback.getComments());

            int rowsInserted = stmt.executeUpdate();
            return rowsInserted > 0;

        } catch (SQLException e) {
            System.err.println("❌ Error inserting feedback: " + e.getMessage());
            return false;
        }
    }

    // Method to retrieve all feedback
    public List<Feedback> getAllFeedback() {
        List<Feedback> feedbackList = new ArrayList<>();
        String sql = "SELECT * FROM feedback";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Feedback feedback = new Feedback(
                    rs.getInt("feedback_id"),
                    rs.getInt("order_id"),
                    rs.getInt("submitted_by"),
                    rs.getInt("rating"),
                    rs.getString("comments"),
                    rs.getTimestamp("submitted_at")
                );
                feedbackList.add(feedback);
            }
        } catch (SQLException e) {
            System.err.println("❌ Error fetching feedback: " + e.getMessage());
        }
        return feedbackList;
    }

    // Method to get feedback by order ID
    public Feedback getFeedbackByOrderId(int orderId) {
        String sql = "SELECT * FROM feedback WHERE order_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, orderId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Feedback(
                        rs.getInt("feedback_id"),
                        rs.getInt("order_id"),
                        rs.getInt("submitted_by"),
                        rs.getInt("rating"),
                        rs.getString("comments"),
                        rs.getTimestamp("submitted_at")
                    );
                }
            }
        } catch (SQLException e) {
            System.err.println("❌ Error retrieving feedback: " + e.getMessage());
        }
        return null;
    }

    // Method to delete feedback by ID
    public boolean deleteFeedback(int feedbackId) {
        String sql = "DELETE FROM feedback WHERE feedback_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, feedbackId);
            int rowsDeleted = stmt.executeUpdate();
            return rowsDeleted > 0;

        } catch (SQLException e) {
            System.err.println("❌ Error deleting feedback: " + e.getMessage());
            return false;
        }
    }
    
}
