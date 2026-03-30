import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class PaymentService {
    private OrderRepository orderRepository;
    private Map<Integer, PaymentReceipt> paymentHistory;
    
    public PaymentService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
        this.paymentHistory = new HashMap<>();
    }
    
    public boolean processPayment(int orderId, String paymentMethod, double amountPaid) {
        Optional<Order> orderOpt = orderRepository.findById(orderId);
        
        if (orderOpt.isEmpty()) {
            System.out.println("❌ Pedido não encontrado!");
            return false;
        }
        
        Order order = orderOpt.get();
        double total = order.getTotalPrice();
        
        if (amountPaid < total) {
            System.out.printf("❌ Valor insuficiente! Total: R$ %.2f, Pago: R$ %.2f%n", total, amountPaid);
            return false;
        }
        
        if (order.getStatus() != OrderStatus.READY) {
            System.out.println("❌ Pedido ainda não está pronto para pagamento! Status atual: " + order.getStatus());
            return false;
        }
        
        double change = amountPaid - total;
        
        PaymentReceipt receipt = new PaymentReceipt(
            orderId,
            order.getCustomerName(),
            total,
            amountPaid,
            change,
            paymentMethod,
            LocalDateTime.now()
        );
        
        paymentHistory.put(orderId, receipt);
        order.updateStatus(OrderStatus.DELIVERED);
        orderRepository.save(order);
        
        System.out.println("\n✅ Pagamento processado com sucesso!");
        System.out.println(receipt);
        
        return true;
    }
    
    public void generateReceipt(int orderId) {
        Optional<Order> orderOpt = orderRepository.findById(orderId);
        
        if (orderOpt.isPresent()) {
            System.out.println(orderOpt.get().getFormattedReceipt());
        } else {
            System.out.println("❌ Pedido não encontrado!");
        }
    }
    
    public void showPaymentHistory() {
        System.out.println("\n📊 HISTÓRICO DE PAGAMENTOS:");
        System.out.println("=".repeat(60));
        
        if (paymentHistory.isEmpty()) {
            System.out.println("Nenhum pagamento registrado.");
        } else {
            paymentHistory.values().forEach(System.out::println);
        }
        System.out.println("=".repeat(60));
    }
    
    public double getTotalRevenue() {
        return paymentHistory.values().stream()
            .mapToDouble(PaymentReceipt::getTotal)
            .sum();
    }
    
    private static class PaymentReceipt {
        private int orderId;
        private String customerName;
        private double total;
        private double amountPaid;
        private double change;
        private String paymentMethod;
        private LocalDateTime paymentDate;
        
        public PaymentReceipt(int orderId, String customerName, double total, 
                              double amountPaid, double change, String paymentMethod, 
                              LocalDateTime paymentDate) {
            this.orderId = orderId;
            this.customerName = customerName;
            this.total = total;
            this.amountPaid = amountPaid;
            this.change = change;
            this.paymentMethod = paymentMethod;
            this.paymentDate = paymentDate;
        }
        
        public double getTotal() { return total; }
        
        @Override
        public String toString() {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
            return String.format(
                "Pedido #%d | %s | Total: R$ %.2f | Pago: R$ %.2f | Troco: R$ %.2f | %s | %s",
                orderId, customerName, total, amountPaid, change, paymentMethod, paymentDate.format(formatter)
            );
        }
    }
}