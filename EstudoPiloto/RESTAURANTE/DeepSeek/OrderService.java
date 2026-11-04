import java.util.List;
import java.util.Optional;

public class OrderService {
    private OrderRepository orderRepository;
    private FoodRepository foodRepository;
    private KitchenService kitchenService;
    private final PaymentService paymentService;
    
    public OrderService() {
        this.orderRepository = new OrderRepository();
        this.foodRepository = new FoodRepository();
        this.kitchenService = new KitchenService(orderRepository);
        this.paymentService = new PaymentService(orderRepository);
    }
    
    public Order createOrder(String customerName, String customerPhone) {
        Order order = new Order(customerName, customerPhone);
        orderRepository.save(order);
        System.out.println("✅ Pedido #" + order.getId() + " criado com sucesso!");
        return order;
    }
    
    public boolean addItemToOrder(int orderId, int foodId, int quantity, String specialInstructions) {
        Optional<Order> orderOpt = orderRepository.findById(orderId);
        FoodItem food = foodRepository.getFood(foodId);
        
        if (orderOpt.isEmpty()) {
            System.out.println("❌ Pedido não encontrado!");
            return false;
        }
        
        if (food == null) {
            System.out.println("❌ Alimento não encontrado!");
            return false;
        }
        
        Order order = orderOpt.get();
        
        if (order.getStatus() != OrderStatus.PENDING) {
            System.out.println("❌ Não é possível adicionar itens a um pedido que já foi enviado para cozinha!");
            return false;
        }
        
        OrderItem item = new OrderItem(food, quantity, specialInstructions);
        order.addItem(item);
        orderRepository.save(order);
        
        System.out.printf("✅ Adicionado %dx %s ao pedido #%d%n", quantity, food.getName(), orderId);
        return true;
    }
    
    public void sendToKitchen(int orderId) {
        kitchenService.sendOrderToKitchen(orderId);
    }
    
    public void updateOrderStatus(int orderId, OrderStatus newStatus) {
        Optional<Order> orderOpt = orderRepository.findById(orderId);
        
        if (orderOpt.isPresent()) {
            Order order = orderOpt.get();
            OrderStatus oldStatus = order.getStatus();
            order.updateStatus(newStatus);
            orderRepository.save(order);
            
            System.out.printf("✅ Pedido #%d: %s -> %s%n", orderId, oldStatus.getDescription(), newStatus.getDescription());
            
            // Notifica cozinha se necessário
            if (newStatus == OrderStatus.PREPARING) {
                kitchenService.startPreparation(orderId);
            } else if (newStatus == OrderStatus.CANCELLED) {
                kitchenService.cancelCooking(orderId);
            }
        } else {
            System.out.println("❌ Pedido não encontrado!");
        }
    }
    
    public void showAllOrders() {
        List<Order> orders = orderRepository.findAll();
        
        System.out.println("\n📋 LISTA DE PEDIDOS:");
        System.out.println("=".repeat(60));
        
        if (orders.isEmpty()) {
            System.out.println("Nenhum pedido cadastrado.");
        } else {
            orders.forEach(System.out::println);
        }
        System.out.println("=".repeat(60));
    }
    
    public void showOrderDetails(int orderId) {
        Optional<Order> orderOpt = orderRepository.findById(orderId);
        
        if (orderOpt.isPresent()) {
            System.out.println(orderOpt.get().getFormattedReceipt());
        } else {
            System.out.println("❌ Pedido não encontrado!");
        }
    }
    
    public void showMenu() {
        System.out.println("\n🍽️  CARDÁPIO:");
        System.out.println("=".repeat(50));
        
        List<FoodItem> foods = foodRepository.getAllFoods();
        for (FoodItem food : foods) {
            System.out.println(food);
        }
        System.out.println("=".repeat(50));
    }
    
    public void processPayment(int orderId, String paymentMethod, double amountPaid) {
        paymentService.processPayment(orderId, paymentMethod, amountPaid);
    }
    
    public void generateReceipt(int orderId) {
        paymentService.generateReceipt(orderId);
    }
    
    public void showKitchenQueue() {
        kitchenService.showKitchenQueue();
    }
    
    public void showPaymentHistory() {
        paymentService.showPaymentHistory();
    }
    
    public void showRevenue() {
        System.out.printf("\n💰 Faturamento Total: R$ %.2f%n", paymentService.getTotalRevenue());
    }
    
    public void shutdown() {
        kitchenService.shutdown();
    }
    
    public List<FoodItem> searchFood(String name) {
        return foodRepository.searchByName(name);
    }
}