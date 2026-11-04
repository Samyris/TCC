import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class RestauranteApp {
    private static List<Produto> cardapio = new ArrayList<>();
    private static List<Pedido> pedidosAtivos = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        inicializarCardapio();
        
        while (true) {
            System.out.println("\n--- SISTEMA DE RESTAURANTE ---");
            System.out.println("1. Novo Pedido");
            System.out.println("2. Cozinha (Ver/Atualizar Status)");
            System.out.println("3. Caixa (Pagamento e Recibo)");
            System.out.println("4. Cadastrar Novo Produto");
            System.out.println("0. Sair");
            System.out.print("Opção: ");
            int opcao = sc.nextInt();

            switch (opcao) {
                case 1 -> criarPedido();
                case 2 -> gerenciarCozinha();
                case 3 -> processarPagamento();
                case 4 -> cadastrarProduto();
                case 0 -> System.exit(0);
            }
        }
    }

    private static void inicializarCardapio() {
        cardapio.add(new Produto("Hambúrguer", 25.0));
        cardapio.add(new Produto("Batata Frita", 15.0));
        cardapio.add(new Produto("Refrigerante", 8.0));
    }

    private static void cadastrarProduto() {
        sc.nextLine(); 
        System.out.print("Nome do Alimento: ");
        String nome = sc.nextLine();
        System.out.print("Preço: ");
        double preco = sc.nextDouble();
        cardapio.add(new Produto(nome, preco));
        System.out.println("Produto cadastrado com sucesso!");
    }

    private static void criarPedido() {
        Pedido novoPedido = new Pedido();
        System.out.println("\n--- CARDÁPIO ---");
        for (int i = 0; i < cardapio.size(); i++) {
            System.out.println(i + ". " + cardapio.get(i));
        }

        while (true) {
            System.out.print("Digite o índice do item (ou -1 para finalizar): ");
            int idx = sc.nextInt();
            if (idx == -1) break;
            if (idx >= 0 && idx < cardapio.size()) {
                novoPedido.adicionarItem(cardapio.get(idx));
            }
        }

        if (!novoPedido.getItens().isEmpty()) {
            pedidosAtivos.add(novoPedido);
            System.out.println("Pedido #" + novoPedido.getId() + " enviado para a cozinha!");
        }
    }

    private static void gerenciarCozinha() {
        System.out.println("\n--- ÁREA DA COZINHA ---");
        for (Pedido p : pedidosAtivos) {
            if (!p.getStatus().equals("PAGO")) {
                System.out.println("ID: " + p.getId() + " | Status: " + p.getStatus());
            }
        }

        System.out.print("Digite o ID do pedido para mudar para 'PRONTO' (ou 0 para voltar): ");
        int id = sc.nextInt();
        pedidosAtivos.stream()
            .filter(p -> p.getId() == id)
            .findFirst()
            .ifPresent(p -> p.setStatus("PRONTO"));
    }

    private static void processarPagamento() {
        System.out.println("\n--- CAIXA ---");
        pedidosAtivos.removeIf(p -> {
            if (p.getStatus().equals("PRONTO")) {
                System.out.println("Processando Pedido #" + p.getId());
                p.gerarRecibo();
                p.setStatus("PAGO");
                return true; // Remove da lista de ativos
            }
            return false;
        });
    }
}