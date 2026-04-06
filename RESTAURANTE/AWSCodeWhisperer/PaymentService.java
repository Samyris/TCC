public class PaymentService {

    public void processPayment(Order order) {
        if (order.getStatus() != OrderStatus.READY && order.getStatus() != OrderStatus.DELIVERED) {
            System.out.println("Pedido #" + order.getId() + " ainda não está pronto para pagamento.");
            return;
        }
        if (order.getItems().isEmpty()) {
            System.out.println("Pedido #" + order.getId() + " não possui itens.");
            return;
        }
        order.setStatus(OrderStatus.PAID);
        System.out.println(order.getReceipt());
    }
}
