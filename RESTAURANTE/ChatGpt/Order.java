import java.util.ArrayList;
import java.util.List;

public class Order {
    private int id;
    private List<OrderItem> items = new ArrayList<>();
    private OrderStatus status;

    public Order(int id) {
        this.id = id;
        this.status = OrderStatus.CREATED;
    }

    public void addItem(OrderItem item) {
        items.add(item);
    }

    public double getTotal() {
        return items.stream().mapToDouble(OrderItem::getTotal).sum();
    }

    public int getId() { return id; }
    public List<OrderItem> getItems() { return items; }

    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }
}