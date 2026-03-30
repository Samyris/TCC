import java.util.*;
import java.util.concurrent.*;

public class KitchenService {
    private OrderRepository orderRepository;
    private ScheduledExecutorService scheduler;
    private Map<Integer, ScheduledFuture<?>> cookingTasks;
    
    public KitchenService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
        this.scheduler = Executors.newScheduledThreadPool(3);
        this.cookingTasks = new ConcurrentHashMap<>();
    }
    
    public void sendOrderToKitchen(int orderId) {
        orderRepository.findById(orderId).ifPresent(order -> {
            if (order.getStatus() == OrderStatus.PENDING) {
                order.updateStatus(OrderStatus.RECEIVED_BY_KITCHEN);
                order.setKitchenNotes("Pedido recebido pela cozinha às " + new Date());
                orderRepository.save(order);
                
                System.out.println("🍳 Pedido #" + orderId + " enviado para a cozinha!");
                
                // Simula o tempo de preparo
                simulateCooking(orderId);
            } else {
                System.out.println("❌ Pedido #" + orderId + " não pode ser enviado para cozinha (status atual: " + order.getStatus() + ")");
            }
        });
    }
    
    private void simulateCooking(int orderId) {
        ScheduledFuture<?> task = scheduler.schedule(() -> {
            orderRepository.findById(orderId).ifPresent(order -> {
                if (order.getStatus() == OrderStatus.RECEIVED_BY_KITCHEN || 
                    order.getStatus() == OrderStatus.PREPARING) {
                    
                    order.updateStatus(OrderStatus.READY);
                    order.setKitchenNotes(order.getKitchenNotes() + "\n✅ Pedido pronto às " + new Date());
                    orderRepository.save(order);
                    
                    System.out.println("🔔 Pedido #" + orderId + " está PRONTO para ser entregue!");
                    System.out.println("   Cliente: " + order.getCustomerName());
                }
            });
            cookingTasks.remove(orderId);
        }, 5, TimeUnit.SECONDS); // Tempo de preparo simulado: 5 segundos
        
        cookingTasks.put(orderId, task);
    }
    
    public void startPreparation(int orderId) {
        orderRepository.findById(orderId).ifPresent(order -> {
            if (order.getStatus() == OrderStatus.RECEIVED_BY_KITCHEN) {
                order.updateStatus(OrderStatus.PREPARING);
                order.setKitchenNotes(order.getKitchenNotes() + "\n👨‍🍳 Iniciando preparo...");
                orderRepository.save(order);
                System.out.println("👨‍🍳 Cozinha começou a preparar o pedido #" + orderId);
            }
        });
    }
    
    public void cancelCooking(int orderId) {
        ScheduledFuture<?> task = cookingTasks.get(orderId);
        if (task != null) {
            task.cancel(false);
            cookingTasks.remove(orderId);
        }
    }
    
    public void shutdown() {
        scheduler.shutdown();
        try {
            if (!scheduler.awaitTermination(5, TimeUnit.SECONDS)) {
                scheduler.shutdownNow();
            }
        } catch (InterruptedException e) {
            scheduler.shutdownNow();
        }
    }
    
    public void showKitchenQueue() {
        List<Order> pendingOrders = orderRepository.getPendingOrders();
        
        System.out.println("\n📋 COZINHA - FILA DE PREPARO:");
        System.out.println("=".repeat(50));
        
        if (pendingOrders.isEmpty()) {
            System.out.println("Nenhum pedido na fila.");
        } else {
            for (Order order : pendingOrders) {
                System.out.printf("Pedido #%d - %s - %s | Itens: %d%n",
                    order.getId(),
                    order.getCustomerName(),
                    order.getStatus().getDescription(),
                    order.getItems().size());
            }
        }
        System.out.println("=".repeat(50));
    }
}