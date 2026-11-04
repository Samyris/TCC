import java.util.LinkedList;
import java.util.Queue;

public class KitchenService {
    private Queue<Order> queue = new LinkedList<>();
    private OrderService orderService;

    public KitchenService(OrderService orderService) {
        this.orderService = orderService;
    }

    public void sendToKitchen(Order order) {
        if (order.getItems().isEmpty()) {
            System.out.println("Pedido #" + order.getId() + " não tem itens.");
            return;
        }
        order.setStatus(OrderStatus.SENT_TO_KITCHEN);
        queue.add(order);
        System.out.println("Pedido #" + order.getId() + " enviado para a cozinha.");
    }

    public void startPreparing() {
        Order order = queue.peek();
        if (order == null) { System.out.println("Nenhum pedido na fila da cozinha."); return; }
        order.setStatus(OrderStatus.PREPARING);
        System.out.println("Cozinha iniciou preparo do pedido #" + order.getId());
    }

    public void markReady() {
        Order order = queue.poll();
        if (order == null) { System.out.println("Nenhum pedido em preparo."); return; }
        order.setStatus(OrderStatus.READY);
        System.out.println("Pedido #" + order.getId() + " está PRONTO para entrega!");
    }

    public void showQueue() {
        if (queue.isEmpty()) { System.out.println("Fila da cozinha vazia."); return; }
        System.out.println("===== FILA DA COZINHA =====");
        queue.forEach(o -> System.out.println(o.getSummary()));
    }
}
