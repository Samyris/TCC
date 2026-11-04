public class OrderItem {
    private FoodItem foodItem;
    private int quantity;
    private String specialInstructions;
    
    public OrderItem(FoodItem foodItem, int quantity, String specialInstructions) {
        this.foodItem = foodItem;
        this.quantity = quantity;
        this.specialInstructions = specialInstructions;
    }
    
    public double getSubtotal() {
        return foodItem.getPrice() * quantity;
    }
    
    // Getters e Setters
    public FoodItem getFoodItem() { return foodItem; }
    public void setFoodItem(FoodItem foodItem) { this.foodItem = foodItem; }
    
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    
    public String getSpecialInstructions() { return specialInstructions; }
    public void setSpecialInstructions(String specialInstructions) { this.specialInstructions = specialInstructions; }
    
    @Override
    public String toString() {
        return String.format("%d x %s - R$ %.2f | Obs: %s", 
            quantity, foodItem.getName(), getSubtotal(), 
            specialInstructions.isEmpty() ? "Nenhuma" : specialInstructions);
    }
}