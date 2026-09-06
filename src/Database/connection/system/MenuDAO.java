package Database.connection.system;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import smart.food.restaurant.system.MenuItems;

public class MenuDAO {
    private Connection connection;
    
    public MenuDAO() {
        this.connection = DBConnection.getConnection();
    }
    
    // Add a new dish to the menu
    public void addDish(String name, String description, double price, String category) throws SQLException {
        String query = "INSERT INTO menu_items (name, description, price, category) VALUES (?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setString(1, name);
            stmt.setString(2, description);
            stmt.setDouble(3, price);
            stmt.setString(4, category);
            stmt.executeUpdate();
        }
    }
    
    // Delete a dish from the menu
  public boolean deleteDish(int item_id) throws SQLException {
    String query = "DELETE FROM menu_items WHERE item_id = ?";
    try (PreparedStatement stmt = connection.prepareStatement(query)) {
        stmt.setInt(1, item_id);
        int rowsAffected = stmt.executeUpdate();
        return rowsAffected > 0; // Returns true if at least one row was deleted
    }
}

    // Update dish details
    public boolean updateDish(int item_id, String name, String description, double price, String category) throws SQLException {
    String query = "UPDATE menu_items SET name = ?, description = ?, price = ?, category = ? WHERE item_id = ?";
    
    try (PreparedStatement stmt = connection.prepareStatement(query)) {
        stmt.setString(1, name);
        stmt.setString(2, description);
        stmt.setDouble(3, price);
        stmt.setString(4, category);
        stmt.setInt(5, item_id);

        int rowsUpdated = stmt.executeUpdate(); // Returns the number of affected rows
        return rowsUpdated > 0; // Return true if at least one row was updated
    }
}

    
    // Retrieve the menu
    public List<String> getMenu() throws SQLException {
        List<String> menuList = new ArrayList<>();
        String query = "SELECT item_id, name, description, price, category FROM menu_items";
        try (Statement stmt = connection.createStatement(); ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                String dish = rs.getInt("item_id") + " | " + rs.getString("name") + " | " + rs.getString("description") + " | " +
                        rs.getDouble("price") + " | " + rs.getString("category");
                menuList.add(dish);
            }
        }
        return menuList;
    }
    
    // Retrieve all menu items from the database as MenuItem objects
public List<MenuItems> getAllMenuItems() throws SQLException {
    List<MenuItems> menuItems = new ArrayList<>(); // Create a list to store menu items
    String query = "SELECT item_id, name, description, price, category FROM menu_items"; // SQL query to fetch all rows

    try (PreparedStatement stmt = connection.prepareStatement(query);
         ResultSet rs = stmt.executeQuery()) {

        while (rs.next()) {
            // Create a MenuItem object for each row in the result set
            MenuItems item = new MenuItems(
                    rs.getInt("item_id"),       // Item ID
                    rs.getString("name"),      // Name
                    rs.getString("description"), // Description
                    rs.getDouble("price"),     // Price
                    rs.getString("category")   // Category
            );
            menuItems.add(item); // Add item to the list
        }
    }
    return menuItems; // Return the list of MenuItem objects
}

public MenuItems getMenuItemById(int item_id) throws SQLException {
    String query = "SELECT * FROM menu_items WHERE item_id = ?";
    try (PreparedStatement stmt = connection.prepareStatement(query)) {
        stmt.setInt(1, item_id);
        try (ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) {
                return new MenuItems(
                        rs.getInt("item_id"),
                        rs.getString("name"),
                        rs.getString("description"),
                        rs.getDouble("price"),
                        rs.getString("category")
                );
            }
        }
    }
    return null; // Return null if item not found
}
public List<MenuItems> getMenuItemsByCategory(String category) throws SQLException {
    List<MenuItems> items = new ArrayList<>();
    String query = "SELECT * FROM menu_items WHERE category = ?";
    try (PreparedStatement stmt = connection.prepareStatement(query)) {
        stmt.setString(1, category);
        try (ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                items.add(new MenuItems(
                        rs.getInt("item_id"),
                        rs.getString("name"),
                        rs.getString("description"),
                        rs.getDouble("price"),
                        rs.getString("category")
                ));
            }
        }
    }
    return items;
}
public List<MenuItems> searchMenuItems(String keyword) throws SQLException {
    List<MenuItems> items = new ArrayList<>();
    String query = "SELECT * FROM menu_items WHERE name LIKE ?";
    try (PreparedStatement stmt = connection.prepareStatement(query)) {
        stmt.setString(1, "%" + keyword + "%");
        try (ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                items.add(new MenuItems(
                        rs.getInt("item_id"),
                        rs.getString("name"),
                        rs.getString("description"),
                        rs.getDouble("price"),
                        rs.getString("category")
                ));
            }
        }
    }
    return items;
}
}
