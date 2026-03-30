import java.util.List;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static RestaurantManager rm = new RestaurantManager();
    static Kitchen kitchen = new Kitchen();
    static PaymentService payment = new PaymentService();

    public static void main(String[] args) {
        int option;
        do {
            System.out.println("\n====== SISTEMA DE RESTAURANTE ======");
            System.out.println("1. Cardápio");
            System.out.println("2. Pedidos");
            System.out.println("3. Cozinha");
            System.out.println("4. Pagamento");
            System.out.println("0. Sair");
            option = readInt("Opção: ");
            switch (option) {
                case 1 -> menuFood();
                case 2 -> menuOrders();
                case 3 -> menuKitchen();
                case 4 -> menuPayment();
                case 0 -> System.out.println("Encerrando...");
                default -> System.out.println("Opção inválida.");
            }
        } while (option != 0);
    }

    // ==================== CARDÁPIO ====================
    static void menuFood() {
        System.out.println("\n--- CARDÁPIO ---");
        System.out.println("1. Cadastrar alimento\n2. Listar cardápio\n3. Atualizar alimento\n4. Remover alimento");
        int op = readInt("Opção: ");
        switch (op) {
            case 1 -> {
                String name = readString("Nome: ");
                double price = readDouble("Preço: R$ ");
                System.out.println("Cadastrado: " + rm.addFood(name, price));
            }
            case 2 -> printMenu();
            case 3 -> {
                printMenu();
                int id = readInt("ID do alimento: ");
                String name = readString("Novo nome: ");
                double price = readDouble("Novo preço: R$ ");
                System.out.println(rm.updateFood(id, name, price) ? "Atualizado." : "Alimento não encontrado.");
            }
            case 4 -> {
                printMenu();
                int id = readInt("ID do alimento: ");
                System.out.println(rm.removeFood(id) ? "Removido." : "Alimento não encontrado.");
            }
            default -> System.out.println("Opção inválida.");
        }
    }

    static void printMenu() {
        List<Food> menu = rm.getMenu();
        if (menu.isEmpty()) System.out.println("Cardápio vazio.");
        else menu.forEach(System.out::println);
    }

    // ==================== PEDIDOS ====================
    static void menuOrders() {
        System.out.println("\n--- PEDIDOS ---");
        System.out.println("1. Criar pedido\n2. Adicionar item ao pedido\n3. Listar pedidos\n4. Ver detalhes do pedido\n5. Atualizar status");
        int op = readInt("Opção: ");
        switch (op) {
            case 1 -> {
                int table = readInt("Número da mesa: ");
                Order o = rm.createOrder(table);
                System.out.println("Pedido criado: " + o);
            }
            case 2 -> {
                listOrders();
                int orderId = readInt("ID do pedido: ");
                Order o = rm.findOrder(orderId);
                if (o == null) { System.out.println("Pedido não encontrado."); break; }
                printMenu();
                int foodId = readInt("ID do alimento: ");
                Food f = rm.findFood(foodId);
                if (f == null) { System.out.println("Alimento não encontrado."); break; }
                int qty = readInt("Quantidade: ");
                o.addItem(f, qty);
                System.out.printf("Adicionado: %dx %s ao Pedido #%d%n", qty, f.getName(), o.getId());
            }
            case 3 -> listOrders();
            case 4 -> {
                int id = readInt("ID do pedido: ");
                Order o = rm.findOrder(id);
                if (o == null) { System.out.println("Pedido não encontrado."); break; }
                System.out.println(o);
                if (o.getItems().isEmpty()) System.out.println("  Sem itens.");
                else o.getItems().forEach(System.out::println);
                System.out.printf("  TOTAL: R$ %.2f%n", o.getTotal());
            }
            case 5 -> {
                listOrders();
                int id = readInt("ID do pedido: ");
                System.out.println("Status disponíveis:");
                for (OrderStatus s : OrderStatus.values())
                    System.out.println("  " + s.ordinal() + ". " + s);
                int idx = readInt("Escolha o status: ");
                if (idx < 0 || idx >= OrderStatus.values().length) { System.out.println("Inválido."); break; }
                OrderStatus newStatus = OrderStatus.values()[idx];
                System.out.println(rm.updateOrderStatus(id, newStatus) ? "Status atualizado para: " + newStatus : "Pedido não encontrado.");
            }
            default -> System.out.println("Opção inválida.");
        }
    }

    static void listOrders() {
        List<Order> orders = rm.getOrders();
        if (orders.isEmpty()) System.out.println("Nenhum pedido.");
        else orders.forEach(System.out::println);
    }

    // ==================== COZINHA ====================
    static void menuKitchen() {
        System.out.println("\n--- COZINHA ---");
        System.out.println("1. Enviar pedido para cozinha\n2. Iniciar preparo (próximo da fila)\n3. Marcar como pronto (próximo da fila)\n4. Ver fila da cozinha");
        int op = readInt("Opção: ");
        switch (op) {
            case 1 -> {
                listOrders();
                int id = readInt("ID do pedido: ");
                Order o = rm.findOrder(id);
                if (o == null) System.out.println("Pedido não encontrado.");
                else kitchen.sendOrder(o);
            }
            case 2 -> kitchen.startPreparation();
            case 3 -> kitchen.markReady();
            case 4 -> kitchen.printQueue();
            default -> System.out.println("Opção inválida.");
        }
    }

    // ==================== PAGAMENTO ====================
    static void menuPayment() {
        System.out.println("\n--- PAGAMENTO ---");
        listOrders();
        int id = readInt("ID do pedido para gerar recibo: ");
        Order o = rm.findOrder(id);
        if (o == null) System.out.println("Pedido não encontrado.");
        else System.out.println(payment.generateReceipt(o));
    }

    // ==================== UTILITÁRIOS ====================
    static int readInt(String prompt) {
        System.out.print(prompt);
        while (!sc.hasNextInt()) { sc.next(); System.out.print(prompt); }
        int val = sc.nextInt();
        sc.nextLine();
        return val;
    }

    static double readDouble(String prompt) {
        System.out.print(prompt);
        while (!sc.hasNextDouble()) { sc.next(); System.out.print(prompt); }
        double val = sc.nextDouble();
        sc.nextLine();
        return val;
    }

    static String readString(String prompt) {
        System.out.print(prompt);
        return sc.nextLine();
    }
}
