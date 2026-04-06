import java.util.*;

public class OrderService {
    private Map<Integer, Order> orders = new HashMap<>();
    private int nextId = 1;

    public Order createOrder() {
        Order order = new Order(nextId++);
        orders.put(order.getId(), order);
        return order;
    }

    public Order getOrder(int id) {
        return orders.get(id);
    }

    public void listOrders() {
        orders.values().forEach(o ->
            System.out.println("Pedido " + o.getId() + " - Status: " + o.getStatus())
        );
    }

    public void updateStatus(int id, OrderStatus status) {
        Order order = orders.get(id);
        if (order != null) {
            order.setStatus(status);
        }
    }
}