import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static MenuService menuService = new MenuService();
    static OrderService orderService = new OrderService();
    static KitchenService kitchenService = new KitchenService(orderService);
    static PaymentService paymentService = new PaymentService();

    public static void main(String[] args) {
        seedMenu();
        int option;
        do {
            printMenu();
            option = readInt();
            switch (option) {
                case 1  -> cadastrarAlimento();
                case 2  -> menuService.listMenu();
                case 3  -> criarPedido();
                case 4  -> orderService.listOrders();
                case 5  -> atualizarStatus();
                case 6  -> enviarParaCozinha();
                case 7  -> kitchenService.showQueue();
                case 8  -> kitchenService.startPreparing();
                case 9  -> kitchenService.markReady();
                case 10 -> realizarPagamento();
                case 0  -> System.out.println("Encerrando...");
                default -> System.out.println("Opção inválida.");
            }
        } while (option != 0);
    }

    static void printMenu() {
        System.out.println("\n===== SISTEMA DE PEDIDOS =====");
        System.out.println("1.  Cadastrar alimento");
        System.out.println("2.  Ver cardápio");
        System.out.println("3.  Criar pedido");
        System.out.println("4.  Ver pedidos");
        System.out.println("5.  Atualizar status de pedido");
        System.out.println("6.  Enviar pedido para cozinha");
        System.out.println("7.  Ver fila da cozinha");
        System.out.println("8.  Cozinha: iniciar preparo");
        System.out.println("9.  Cozinha: marcar como pronto");
        System.out.println("10. Realizar pagamento / gerar recibo");
        System.out.println("0.  Sair");
        System.out.print("Opção: ");
    }

    static void cadastrarAlimento() {
        System.out.print("Nome do alimento: ");
        String name = sc.nextLine();
        System.out.print("Preço: R$ ");
        double price = Double.parseDouble(sc.nextLine());
        menuService.addItem(name, price);
    }

    static void criarPedido() {
        System.out.print("Nome do cliente: ");
        String name = sc.nextLine();
        Order order = orderService.createOrder(name);

        menuService.listMenu();
        if (menuService.getMenu().isEmpty()) return;

        while (true) {
            System.out.print("ID do item (0 para finalizar): ");
            int id = readInt();
            if (id == 0) break;
            menuService.findById(id).ifPresentOrElse(food -> {
                System.out.print("Quantidade: ");
                int qty = readInt();
                order.addItem(food, qty);
                System.out.println("Adicionado: " + food.getName() + " x" + qty);
            }, () -> System.out.println("Item não encontrado."));
        }
        System.out.println("Pedido finalizado. " + order.getSummary());
    }

    static void atualizarStatus() {
        orderService.listOrders();
        System.out.print("ID do pedido: ");
        int id = readInt();
        System.out.println("Status disponíveis:");
        for (OrderStatus s : OrderStatus.values())
            System.out.println("  " + s.ordinal() + " - " + s);
        System.out.print("Escolha o status: ");
        int idx = readInt();
        if (idx < 0 || idx >= OrderStatus.values().length) {
            System.out.println("Status inválido.");
            return;
        }
        orderService.updateStatus(id, OrderStatus.values()[idx]);
    }

    static void enviarParaCozinha() {
        orderService.listOrders();
        System.out.print("ID do pedido: ");
        int id = readInt();
        orderService.findById(id).ifPresentOrElse(
            kitchenService::sendToKitchen,
            () -> System.out.println("Pedido não encontrado.")
        );
    }

    static void realizarPagamento() {
        orderService.listOrders();
        System.out.print("ID do pedido: ");
        int id = readInt();
        orderService.findById(id).ifPresentOrElse(
            paymentService::processPayment,
            () -> System.out.println("Pedido não encontrado.")
        );
    }

    static int readInt() {
        try { return Integer.parseInt(sc.nextLine()); }
        catch (NumberFormatException e) { return -1; }
    }

    static void seedMenu() {
        menuService.addItem("X-Burguer", 18.50);
        menuService.addItem("Fritas", 9.00);
        menuService.addItem("Refrigerante", 6.00);
        menuService.addItem("Suco Natural", 8.00);
    }
}
