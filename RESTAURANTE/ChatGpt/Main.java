public class Main {
    public static void main(String[] args) {

        FoodService foodService = new FoodService();
        OrderService orderService = new OrderService();
        KitchenService kitchenService = new KitchenService();
        PaymentService paymentService = new PaymentService();

        // Cadastro de alimentos
        foodService.addFood(new Food(1, "Hamburguer", 25.0));
        foodService.addFood(new Food(2, "Pizza", 40.0));
        foodService.addFood(new Food(3, "Refrigerante", 8.0));

        // Criar pedido
        Order order = orderService.createOrder();
        order.addItem(new OrderItem(foodService.getFood(1), 2));
        order.addItem(new OrderItem(foodService.getFood(3), 1));

        // Visualizar pedido
        System.out.println("Pedido criado: " + order.getId());

        // Enviar para cozinha
        kitchenService.sendToKitchen(order);
        kitchenService.startPreparation(order);
        kitchenService.markReady(order);

        // Gerar recibo
        paymentService.generateReceipt(order);

        // Pagamento
        paymentService.pay(order);

        // Listar pedidos
        orderService.listOrders();
    }
}