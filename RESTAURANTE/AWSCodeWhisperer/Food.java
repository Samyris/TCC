public class Food {
    private static int counter = 1;
    private int id;
    private String name;
    private double price;

    public Food(String name, double price) {
        this.id = counter++;
        this.name = name;
        this.price = price;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    @Override
    public String toString() {
        return String.format("[%d] %-20s R$ %.2f", id, name, price);
    }
}
