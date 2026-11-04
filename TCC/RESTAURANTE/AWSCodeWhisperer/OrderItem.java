public class OrderItem {
    private FoodItem foodItem;
    private int quantity;

    public OrderItem(FoodItem foodItem, int quantity) {
        this.foodItem = foodItem;
        this.quantity = quantity;
    }

    public FoodItem getFoodItem() { return foodItem; }
    public int getQuantity() { return quantity; }
    public double getSubtotal() { return foodItem.getPrice() * quantity; }

    @Override
    public String toString() {
        return String.format("  %s x%d = R$ %.2f", foodItem.getName(), quantity, getSubtotal());
    }
}
