public class KitchenService {

    public void sendToKitchen(Order order) {
        order.setStatus(OrderStatus.SENT_TO_KITCHEN);
        System.out.println("Pedido " + order.getId() + " enviado para cozinha.");
    }

    public void startPreparation(Order order) {
        order.setStatus(OrderStatus.IN_PREPARATION);
        System.out.println("Pedido " + order.getId() + " em preparo.");
    }

    public void markReady(Order order) {
        order.setStatus(OrderStatus.READY);
        System.out.println("Pedido " + order.getId() + " pronto!");
    }
}