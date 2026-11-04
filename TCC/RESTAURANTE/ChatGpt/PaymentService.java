public class PaymentService {

    public void generateReceipt(Order order) {
        System.out.println("\n===== RECIBO =====");
        System.out.println("Pedido: " + order.getId());

        order.getItems().forEach(item ->
            System.out.println(item.getFood().getName() +
                " x" + item.getQuantity() +
                " = R$" + item.getTotal())
        );

        System.out.println("TOTAL: R$" + order.getTotal());
        System.out.println("==================\n");
    }

    public void pay(Order order) {
        order.setStatus(OrderStatus.PAID);
        System.out.println("Pedido pago!");
    }
}