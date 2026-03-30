import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private static int nextId = 1;
    
    private int id;
    private String customerName;
    private String customerPhone;
    private List<OrderItem> items;
    private OrderStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String kitchenNotes;
    
    public Order(String customerName, String customerPhone) {
        this.id = nextId++;
        this.customerName = customerName;
        this.customerPhone = customerPhone;
        this.items = new ArrayList<>();
        this.status = OrderStatus.PENDING;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
        this.kitchenNotes = "";
    }
    
    public void addItem(OrderItem item) {
        items.add(item);
        updatedAt = LocalDateTime.now();
    }
    
    public void removeItem(int index) {
        if (index >= 0 && index < items.size()) {
            items.remove(index);
            updatedAt = LocalDateTime.now();
        }
    }
    
    public double getTotalPrice() {
        return items.stream()
            .mapToDouble(OrderItem::getSubtotal)
            .sum();
    }
    
    public void updateStatus(OrderStatus newStatus) {
        this.status = newStatus;
        this.updatedAt = LocalDateTime.now();
    }
    
    // Getters e Setters
    public int getId() { return id; }
    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
    
    public String getCustomerPhone() { return customerPhone; }
    public void setCustomerPhone(String customerPhone) { this.customerPhone = customerPhone; }
    
    public List<OrderItem> getItems() { return items; }
    public OrderStatus getStatus() { return status; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    
    public String getKitchenNotes() { return kitchenNotes; }
    public void setKitchenNotes(String kitchenNotes) { this.kitchenNotes = kitchenNotes; }
    
    public String getFormattedReceipt() {
        StringBuilder sb = new StringBuilder();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        
        sb.append("\n");
        sb.append("=".repeat(50)).append("\n");
        sb.append("            RECIBO DO PEDIDO #").append(id).append("\n");
        sb.append("=".repeat(50)).append("\n");
        sb.append("Cliente: ").append(customerName).append("\n");
        sb.append("Telefone: ").append(customerPhone).append("\n");
        sb.append("Data: ").append(createdAt.format(formatter)).append("\n");
        sb.append("-".repeat(50)).append("\n");
        sb.append("ITENS:\n");
        
        for (int i = 0; i < items.size(); i++) {
            OrderItem item = items.get(i);
            sb.append(String.format("%d. %s\n", i + 1, item.toString()));
        }
        
        sb.append("-".repeat(50)).append("\n");
        sb.append(String.format("TOTAL: R$ %.2f\n", getTotalPrice()));
        sb.append("Status: ").append(status.getDescription()).append("\n");
        
        if (kitchenNotes != null && !kitchenNotes.isEmpty()) {
            sb.append("Observações da Cozinha: ").append(kitchenNotes).append("\n");
        }
        
        sb.append("=".repeat(50)).append("\n");
        
        return sb.toString();
    }
    
    @Override
    public String toString() {
        return String.format("#%d - %s - %s - R$ %.2f - %s", 
            id, customerName, createdAt.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")),
            getTotalPrice(), status.getDescription());
    }
}