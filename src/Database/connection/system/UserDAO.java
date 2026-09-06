/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Database.connection.system;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Administrator
 */
public class UserDAO {
        //Authenticate user login
       public boolean authenticateUser(String username, String password_hash, String role) {
        String query = "SELECT * FROM users WHERE username = ? AND password_hash = ? AND role = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, username);
            stmt.setString(2, password_hash);
            stmt.setString(3, role);
            ResultSet rs = stmt.executeQuery();
            return rs.next();  // Returns true if user exists
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    } 
       //add staff details
      public boolean addStaff(String username, String password_hash, String role, String name) {
    String query = "INSERT INTO users (username, password_hash, role, name) VALUES (?, ?, ?, ?)";
    try (Connection conn = DBConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(query)) {
        
        if (conn == null || conn.isClosed()) {
            System.out.println("❌ Connection is closed before execution.");
            return false;
        }
        
        stmt.setString(1, username);
        stmt.setString(2, password_hash);
        stmt.setString(3, role);
        stmt.setString(4, name);
        return stmt.executeUpdate() > 0;
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return false;
}

       
         //Update staff details
        public boolean updateStaff(int user_id, String username, String password_hash, String role, String name) {
    int userId = getUserIdByUsername(username); // Fetch user ID using username

    if (userId == -1) {
        System.out.println("User not found: " + username);
        return false;
    }

    String query = "UPDATE users SET password_hash = ?, role = ?, name = ? WHERE user_id = ?";
    try (Connection conn = DBConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(query)) {
        stmt.setString(1, password_hash);
        stmt.setString(2, role);
        stmt.setString(3, name);
        stmt.setInt(4, userId);

        return stmt.executeUpdate() > 0; // Returns true if update is successful
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return false;
}
                // Fetch user ID based on username
public int getUserIdByUsername(String username) {
    String query = "SELECT user_id FROM users WHERE username = ?";
    try (Connection conn = DBConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(query)) {
        stmt.setString(1, username);
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            return rs.getInt("user_id"); // Return the user's ID
        }
    } catch (SQLException e) {
        System.err.println("Error fetching user ID for username: " + username);
        e.printStackTrace();
    }
    return -1; // Return -1 if user not found
}

                 // Delete staff by username
    public boolean deleteStaff(String username) {
        int userId = getUserIdByUsername(username); // Fetch user ID first

        if (userId == -1) {
            System.out.println("User not found: " + username);
            return false;
        }

        String query = "DELETE FROM users WHERE user_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, userId);
            return stmt.executeUpdate() > 0; // Returns true if deletion is successful
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }           
             
                       //View all staff members
                   public List<String> getAllStaff() {
        List<String> staffList = new ArrayList<>();
        String query = "SELECT * FROM users";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                String staff = "ID: " + rs.getInt("user_id") + " | Name: " + rs.getString("name") + " | Role: " + rs.getString("role");
                staffList.add(staff);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return staffList;
    }
}
