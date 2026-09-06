/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package smart.food.restaurant.system;

import java.sql.Timestamp;

/**
 *
 * @author Administrator
 */
public class Feedback {
    private int feedbackId;
    private int orderId;
    private int submittedBy;
    private int rating;
    private String comments;
    private Timestamp submittedAt;

    public Feedback(int feedbackId, int orderId, int submittedBy, int rating, String comments, Timestamp submittedAt) {
        this.feedbackId = feedbackId;
        this.orderId = orderId;
        this.submittedBy = submittedBy;
        this.rating = rating;
        this.comments = comments;
        this.submittedAt = submittedAt;
    }

    public int getFeedbackId() { return feedbackId; }
    public int getOrderId() { return orderId; }
    public int getSubmittedBy() { return submittedBy; }
    public int getRating() { return rating; }
    public String getComments() { return comments; }
    public Timestamp getSubmittedAt() { return submittedAt; }

    public void setFeedbackId(int feedbackId) { this.feedbackId = feedbackId; }
    public void setOrderId(int orderId) { this.orderId = orderId; }
    public void setSubmittedBy(int submittedBy) { this.submittedBy = submittedBy; }
    public void setRating(int rating) { this.rating = rating; }
    public void setComments(String comments) { this.comments = comments; }
    public void setSubmittedAt(Timestamp submittedAt) { this.submittedAt = submittedAt; }
    
}
