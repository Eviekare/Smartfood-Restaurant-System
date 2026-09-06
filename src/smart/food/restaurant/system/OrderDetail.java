package smart.food.restaurant.system;

public class OrderDetail {
    private int order_detail_id;
    private int order_id;
    private int item_id;
    private int quantity;
    private double price;
    private double subtotal;

    // Constructor
    public OrderDetail(int order_detail_id, int order_id, int item_id, int quantity, double price) {
        this.order_detail_id = order_detail_id;
        this.order_id = order_id;
        this.item_id = item_id;
        this.quantity = quantity;
        this.price = price;
        this.subtotal = price * quantity;
    }

    // Getters and Setters
    public int getOrderDetailId() {
        return order_detail_id;
    }

    public void setOrderDetailId(int orderDetailId) {
        this.order_detail_id = orderDetailId;
    }

    public int getOrderId() {
        return order_id;
    }

    public void setOrderId(int orderId) {
        this.order_id = orderId;
    }

    public int getItemId() {
        return item_id;
    }

    public void setItemId(int itemId) {
        this.item_id = itemId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
        this.subtotal = this.price * this.quantity; // Update subtotal when quantity changes
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
        this.subtotal = this.price * this.quantity; // Update subtotal when price changes
    }

    public double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }

    public String getDishName() {
        // Replace with actual logic to retrieve dish name based on item_id
        return "Dish Name Placeholder"; 
    }

    public double getTotalPrice() {
        return subtotal;
    }

    public int getMenuItemId() {
        return item_id;
    }

    @Override
    public String toString() {
        return "OrderDetail{" +
                "orderDetailId=" + order_detail_id +
                ", orderId=" + order_id +
                ", itemId=" + item_id +
                ", quantity=" + quantity +
                ", price=" + price +
                ", subtotal=" + subtotal +
                '}';
    }
}
