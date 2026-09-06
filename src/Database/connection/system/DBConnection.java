/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Database.connection.system;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author Administrator
 */
public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/smartfooddb";
    private static final String USER = "root";
    private static final String PASSWORD = "evie_kare2006#";

    private static Connection conn;

    // Private constructor to prevent instantiation
    private DBConnection() {}

    public static synchronized Connection getConnection() {
       try {
        if (conn == null || conn.isClosed()) {  // Reopen if closed
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("✅ Database Connection Successful!");
        }
    } catch (ClassNotFoundException e) {
        System.out.println("❌ JDBC Driver not found: " + e.getMessage());
    } catch (SQLException e) {
        System.out.println("❌ Database Connection Failed: " + e.getMessage());
    }
    return conn;
    }

    public static void closeConnection() {
        if (conn != null) {
            try {
                conn.close();
                conn = null; // Reset connection after closing
                System.out.println("🔌 Database Connection Closed.");
            } catch (SQLException e) {
                System.err.println("❌ Failed to close connection: " + e.getMessage());
            }
        }
    }
}





