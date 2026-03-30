import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class PaymentService {
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    public String generateReceipt(Order order) {
        if (order.getStatus() != OrderStatus.PRONTO && order.getStatus() != OrderStatus.ENTREGUE) {
            return "Pedido #" + order.getId() + " ainda não está pronto para pagamento (status: " + order.getStatus() + ").";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("\n========================================\n");
        sb.append("           RECIBO DE PAGAMENTO          \n");
        sb.append("========================================\n");
        sb.append(String.format("Pedido #%-5d  Mesa: %d%n", order.getId(), order.getTableNumber()));
        sb.append(String.format("Data: %s%n", LocalDateTime.now().format(FMT)));
        sb.append("----------------------------------------\n");
        sb.append(String.format("%-20s %4s  %10s%n", "Item", "Qtd", "Subtotal"));
        sb.append("----------------------------------------\n");

        for (OrderItem item : order.getItems()) {
            sb.append(String.format("%-20s x%-3d  R$ %7.2f%n",
                    item.getFood().getName(), item.getQuantity(), item.getSubtotal()));
        }

        sb.append("----------------------------------------\n");
        sb.append(String.format("%-26s R$ %7.2f%n", "TOTAL:", order.getTotal()));
        sb.append("========================================\n");

        order.setStatus(OrderStatus.PAGO);
        return sb.toString();
    }
}
