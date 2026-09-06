/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package smart.food.restaurant.system;

/**
 *
 * @author Administrator
 */
public class MenuItems {
    private int item_id;
    private String name;
    private String description;
    private double price;
    private String category;

    // Constructor
    public MenuItems(int item_id, String name, String description, double price, String category) {
        this.item_id = item_id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.category = category;
    }

    // Getters and setters
    public int getItemId() { return item_id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public double getPrice() { return price; }
    public String getCategory() { return category; }
}
    

