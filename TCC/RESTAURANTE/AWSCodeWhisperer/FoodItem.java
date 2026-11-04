public class FoodItem {
    private static int counter = 1;
    private int id;
    private String name;
    private double price;

    public FoodItem(String name, double price) {
        this.id = counter++;
        this.name = name;
        this.price = price;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    @Override
    public String toString() {
        return String.format("[%d] %s - R$ %.2f", id, name, price);
    }
}
