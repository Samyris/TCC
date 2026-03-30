import java.util.LinkedList;
import java.util.Queue;

public class Kitchen {
    private Queue<Order> queue = new LinkedList<>();

    public boolean sendOrder(Order order) {
        if (order.getStatus() != OrderStatus.ABERTO) {
            System.out.println("Pedido #" + order.getId() + " não pode ser enviado (status: " + order.getStatus() + ").");
            return false;
        }
        order.setStatus(OrderStatus.ENVIADO_COZINHA);
        queue.add(order);
        System.out.println("Pedido #" + order.getId() + " enviado para a cozinha.");
        return true;
    }

    public void startPreparation() {
        Order order = queue.peek();
        if (order == null) { System.out.println("Fila da cozinha vazia."); return; }
        if (order.getStatus() == OrderStatus.ENVIADO_COZINHA) {
            order.setStatus(OrderStatus.EM_PREPARO);
            System.out.println("Cozinha iniciou preparo do Pedido #" + order.getId());
        } else {
            System.out.println("Pedido #" + order.getId() + " já está em: " + order.getStatus());
        }
    }

    public void markReady() {
        Order order = queue.poll();
        if (order == null) { System.out.println("Fila da cozinha vazia."); return; }
        order.setStatus(OrderStatus.PRONTO);
        System.out.println("Cozinha: Pedido #" + order.getId() + " está PRONTO para entrega!");
    }

    public void printQueue() {
        if (queue.isEmpty()) { System.out.println("Fila da cozinha vazia."); return; }
        System.out.println("--- Fila da Cozinha ---");
        queue.forEach(o -> System.out.println("  Pedido #" + o.getId() + " | Mesa " + o.getTableNumber() + " | " + o.getStatus()));
    }
}
