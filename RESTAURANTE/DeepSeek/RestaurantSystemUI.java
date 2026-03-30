import java.util.Scanner;

public class RestaurantSystemUI {
    private OrderService orderService;
    private Scanner scanner;
    
    public RestaurantSystemUI() {
        this.orderService = new OrderService();
        this.scanner = new Scanner(System.in);
    }
    
    public void start() {
        System.out.println("=".repeat(60));
        System.out.println("         🍕 SISTEMA DE PEDIDOS - RESTAURANTE 🍔");
        System.out.println("=".repeat(60));
        
        boolean running = true;
        while (running) {
            showMainMenu();
            int option = readInt("Escolha uma opção: ");
            
            switch (option) {
                case 1:
                    createOrder();
                    break;
                case 2:
                    viewOrders();
                    break;
                case 3:
                    manageOrder();
                    break;
                case 4:
                    kitchenMenu();
                    break;
                case 5:
                    paymentMenu();
                    break;
                case 6:
                    viewMenu();
                    break;
                case 7:
                    searchFood();
                    break;
                case 0:
                    System.out.println("\n👋 Encerrando sistema... Obrigado!");
                    running = false;
                    break;
                default:
                    System.out.println("❌ Opção inválida!");
            }
        }
        
        orderService.shutdown();
        scanner.close();
    }
    
    private void showMainMenu() {
        System.out.println("\n📌 MENU PRINCIPAL:");
        System.out.println("1. Criar Novo Pedido");
        System.out.println("2. Visualizar Pedidos");
        System.out.println("3. Gerenciar Pedido");
        System.out.println("4. Cozinha");
        System.out.println("5. Pagamentos");
        System.out.println("6. Ver Cardápio");
        System.out.println("7. Buscar Alimento");
        System.out.println("0. Sair");
    }
    
    private void createOrder() {
        System.out.println("\n🆕 CRIAR NOVO PEDIDO:");
        System.out.print("Nome do cliente: ");
        String name = scanner.nextLine();
        
        System.out.print("Telefone do cliente: ");
        String phone = scanner.nextLine();
        
        int orderId = orderService.createOrder(name, phone).getId();
        
        boolean addingItems = true;
        while (addingItems) {
            orderService.showMenu();
            System.out.print("\nDigite o ID do alimento (0 para finalizar): ");
            int foodId = readInt("");
            
            if (foodId == 0) {
                addingItems = false;
                continue;
            }
            
            System.out.print("Quantidade: ");
            int quantity = readInt("");
            
            System.out.print("Observações (opcional): ");
            String obs = scanner.nextLine();
            
            orderService.addItemToOrder(orderId, foodId, quantity, obs);
        }
        
        System.out.print("\nDeseja enviar o pedido para cozinha? (S/N): ");
        String send = scanner.nextLine();
        
        if (send.equalsIgnoreCase("S")) {
            orderService.sendToKitchen(orderId);
        }
    }
    
    private void viewOrders() {
        orderService.showAllOrders();
        
        System.out.print("\nDigite o ID do pedido para ver detalhes (0 para voltar): ");
        int orderId = readInt("");
        
        if (orderId > 0) {
            orderService.showOrderDetails(orderId);
        }
    }
    
    private void manageOrder() {
        System.out.print("\nDigite o ID do pedido: ");
        int orderId = readInt("");
        
        System.out.println("\n📝 GERENCIAR PEDIDO #" + orderId);
        System.out.println("1. Atualizar Status");
        System.out.println("2. Enviar para Cozinha");
        System.out.println("3. Ver Detalhes");
        System.out.print("Opção: ");
        
        int option = readInt("");
        
        switch (option) {
            case 1:
                updateOrderStatus(orderId);
                break;
            case 2:
                orderService.sendToKitchen(orderId);
                break;
            case 3:
                orderService.showOrderDetails(orderId);
                break;
            default:
                System.out.println("❌ Opção inválida!");
        }
    }
    
    private void updateOrderStatus(int orderId) {
        System.out.println("\n🔄 ATUALIZAR STATUS:");
        System.out.println("1. Pendente");
        System.out.println("2. Recebido pela Cozinha");
        System.out.println("3. Em Preparação");
        System.out.println("4. Pronto");
        System.out.println("5. Entregue");
        System.out.println("6. Cancelado");
        System.out.print("Novo status: ");
        
        int option = readInt("");
        OrderStatus status;
        
        switch (option) {
            case 1:
                status = OrderStatus.PENDING;
                break;
            case 2:
                status = OrderStatus.RECEIVED_BY_KITCHEN;
                break;
            case 3:
                status = OrderStatus.PREPARING;
                break;
            case 4:
                status = OrderStatus.READY;
                break;
            case 5:
                status = OrderStatus.DELIVERED;
                break;
            case 6:
                status = OrderStatus.CANCELLED;
                break;
            default:
                System.out.println("❌ Opção inválida!");
                return;
        }
        
        orderService.updateOrderStatus(orderId, status);
    }
    
    private void kitchenMenu() {
        System.out.println("\n👨‍🍳 COZINHA:");
        System.out.println("1. Ver Fila de Pedidos");
        System.out.println("2. Iniciar Preparo");
        System.out.println("3. Marcar como Pronto");
        System.out.print("Opção: ");
        
        int option = readInt("");
        
        switch (option) {
            case 1:
                orderService.showKitchenQueue();
                break;
            case 2:
                System.out.print("ID do pedido para iniciar preparo: ");
                int orderId = readInt("");
                orderService.updateOrderStatus(orderId, OrderStatus.PREPARING);
                break;
            case 3:
                System.out.print("ID do pedido para marcar como pronto: ");
                int readyId = readInt("");
                orderService.updateOrderStatus(readyId, OrderStatus.READY);
                break;
            default:
                System.out.println("❌ Opção inválida!");
        }
    }
    
    private void paymentMenu() {
        System.out.println("\n💳 PAGAMENTOS:");
        System.out.println("1. Processar Pagamento");
        System.out.println("2. Gerar Recibo");
        System.out.println("3. Histórico de Pagamentos");
        System.out.println("4. Faturamento Total");
        System.out.print("Opção: ");
        
        int option = readInt("");
        
        switch (option) {
            case 1:
                processPayment();
                break;
            case 2:
                System.out.print("ID do pedido: ");
                int orderId = readInt("");
                orderService.generateReceipt(orderId);
                break;
            case 3:
                orderService.showPaymentHistory();
                break;
            case 4:
                orderService.showRevenue();
                break;
            default:
                System.out.println("❌ Opção inválida!");
        }
    }
    
    private void processPayment() {
        System.out.print("ID do pedido: ");
        int orderId = readInt("");
        
        System.out.println("Método de pagamento:");
        System.out.println("1. Dinheiro");
        System.out.println("2. Cartão de Crédito");
        System.out.println("3. Cartão de Débito");
        System.out.println("4. Pix");
        System.out.print("Opção: ");
        
        int methodOption = readInt("");
        String paymentMethod;
        
        switch (methodOption) {
            case 1:
                paymentMethod = "Dinheiro";
                break;
            case 2:
                paymentMethod = "Cartão de Crédito";
                break;
            case 3:
                paymentMethod = "Cartão de Débito";
                break;
            case 4:
                paymentMethod = "Pix";
                break;
            default:
                System.out.println("❌ Opção inválida!");
                return;
        }
        
        System.out.print("Valor pago: R$ ");
        double amountPaid = readDouble("");
        
        orderService.processPayment(orderId, paymentMethod, amountPaid);
    }
    
    private void viewMenu() {
        orderService.showMenu();
    }
    
    private void searchFood() {
        System.out.print("Digite o nome do alimento: ");
        String name = scanner.nextLine();
        
        var results = orderService.searchFood(name);
        
        System.out.println("\n🔍 RESULTADOS:");
        if (results.isEmpty()) {
            System.out.println("Nenhum alimento encontrado.");
        } else {
            results.forEach(System.out::println);
        }
    }
    
    private int readInt(String prompt) {
        while (true) {
            try {
                if (!prompt.isEmpty()) System.out.print(prompt);
                int value = Integer.parseInt(scanner.nextLine());
                return value;
            } catch (NumberFormatException e) {
                System.out.print("Valor inválido! Digite um número: ");
            }
        }
    }
    
    private double readDouble(String prompt) {
        while (true) {
            try {
                if (!prompt.isEmpty()) System.out.print(prompt);
                double value = Double.parseDouble(scanner.nextLine());
                return value;
            } catch (NumberFormatException e) {
                System.out.print("Valor inválido! Digite um número: ");
            }
        }
    }
    
    public static void main(String[] args) {
        RestaurantSystemUI ui = new RestaurantSystemUI();
        ui.start();
    }
}