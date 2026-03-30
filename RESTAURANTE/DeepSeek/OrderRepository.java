import java.util.*;
import java.util.stream.Collectors;

public class OrderRepository {
    private Map<Integer, Order> orders;
    
    public OrderRepository() {
        this.orders = new HashMap<>();
    }
    
    public void save(Order order) {
        orders.put(order.getId(), order);
    }
    
    public Optional<Order> findById(int id) {
        return Optional.ofNullable(orders.get(id));
    }
    
    public List<Order> findAll() {
        return new ArrayList<>(orders.values());
    }
    
    public List<Order> findByStatus(OrderStatus status) {
        return orders.values().stream()
            .filter(order -> order.getStatus() == status)
            .collect(Collectors.toList());
    }
    
    public void delete(int id) {
        orders.remove(id);
    }
    
    public void updateStatus(int id, OrderStatus newStatus) {
        findById(id).ifPresent(order -> order.updateStatus(newStatus));
    }
    
    public List<Order> getPendingOrders() {
        return orders.values().stream()
            .filter(order -> order.getStatus() == OrderStatus.PENDING || 
                            order.getStatus() == OrderStatus.RECEIVED_BY_KITCHEN ||
                            order.getStatus() == OrderStatus.PREPARING)
            .sorted(Comparator.comparing(Order::getCreatedAt))
            .collect(Collectors.toList());
    }
}