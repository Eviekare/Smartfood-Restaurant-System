/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Database.connection.system;
import java.sql.Connection;

/**
 *
 * @author Administrator
 */
public class TestDBConnection {
  public static void main(String[] args) {
        Connection conn = DBConnection.getConnection();
        if (conn != null) {
            System.out.println("✅ Connection to the database is successful!");
        } else {
            System.out.println("❌ Connection failed. Check database credentials.");
        }
    }   
}






   


