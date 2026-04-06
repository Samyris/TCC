import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class OrderService {
    private List<Order> orders = new ArrayList<>();

    public Order createOrder(String customerName) {
        Order order = new Order(customerName);
        orders.add(order);
        System.out.println("Pedido criado: #" + order.getId());
        return order;
    }

    public Optional<Order> findById(int id) {
        return orders.stream().filter(o -> o.getId() == id).findFirst();
    }

    public void listOrders() {
        if (orders.isEmpty()) { System.out.println("Nenhum pedido encontrado."); return; }
        System.out.println("===== PEDIDOS =====");
        orders.forEach(o -> System.out.println(o.getSummary()));
    }

    public void updateStatus(int orderId, OrderStatus newStatus) {
        findById(orderId).ifPresentOrElse(o -> {
            o.setStatus(newStatus);
            System.out.println("Pedido #" + orderId + " atualizado para: " + newStatus);
        }, () -> System.out.println("Pedido não encontrado."));
    }
}
