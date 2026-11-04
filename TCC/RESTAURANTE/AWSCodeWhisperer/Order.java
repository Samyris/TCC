import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private static int counter = 1;
    private int id;
    private String customerName;
    private List<OrderItem> items = new ArrayList<>();
    private OrderStatus status = OrderStatus.PENDING;
    private LocalDateTime createdAt = LocalDateTime.now();

    public Order(String customerName) {
        this.id = counter++;
        this.customerName = customerName;
    }

    public void addItem(FoodItem food, int qty) {
        items.add(new OrderItem(food, qty));
    }

    public double getTotal() {
        return items.stream().mapToDouble(OrderItem::getSubtotal).sum();
    }

    public int getId() { return id; }
    public String getCustomerName() { return customerName; }
    public List<OrderItem> getItems() { return items; }
    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }

    public String getSummary() {
        return String.format("Pedido #%d | Cliente: %s | Status: %s | Total: R$ %.2f",
                id, customerName, status, getTotal());
    }

    public String getReceipt() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        StringBuilder sb = new StringBuilder();
        sb.append("========== RECIBO ==========\n");
        sb.append("Pedido #").append(id).append("\n");
        sb.append("Cliente: ").append(customerName).append("\n");
        sb.append("Data: ").append(createdAt.format(fmt)).append("\n");
        sb.append("----------------------------\n");
        items.forEach(i -> sb.append(i).append("\n"));
        sb.append("----------------------------\n");
        sb.append(String.format("TOTAL: R$ %.2f%n", getTotal()));
        sb.append("Status: ").append(status).append("\n");
        sb.append("============================");
        return sb.toString();
    }
}
