import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private static int counter = 1;
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private int id;
    private int tableNumber;
    private List<OrderItem> items = new ArrayList<>();
    private OrderStatus status;
    private LocalDateTime createdAt;

    public Order(int tableNumber) {
        this.id = counter++;
        this.tableNumber = tableNumber;
        this.status = OrderStatus.ABERTO;
        this.createdAt = LocalDateTime.now();
    }

    public int getId() { return id; }
    public int getTableNumber() { return tableNumber; }
    public List<OrderItem> getItems() { return items; }
    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }

    public double getTotal() {
        return items.stream().mapToDouble(OrderItem::getSubtotal).sum();
    }

    public void addItem(Food food, int quantity) {
        items.stream()
             .filter(i -> i.getFood().getId() == food.getId())
             .findFirst()
             .ifPresentOrElse(
                 i -> i.setQuantity(i.getQuantity() + quantity),
                 () -> items.add(new OrderItem(food, quantity))
             );
    }

    @Override
    public String toString() {
        return String.format("Pedido #%d | Mesa %d | Status: %-18s | Total: R$ %.2f | %s",
                id, tableNumber, status, getTotal(), createdAt.format(FMT));
    }
}
