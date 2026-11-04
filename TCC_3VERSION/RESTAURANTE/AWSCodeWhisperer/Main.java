import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static Restaurante restaurante = new Restaurante();

    public static void main(String[] args) {
        int opcao;
        do {
            System.out.println("\n===== SISTEMA DE RESTAURANTE =====");
            System.out.println("1. Cadastrar alimento");
            System.out.println("2. Listar cardápio");
            System.out.println("3. Criar pedido");
            System.out.println("4. Listar pedidos");
            System.out.println("5. Enviar pedido para cozinha");
            System.out.println("6. Marcar pedido como pronto (cozinha)");
            System.out.println("7. Pagar pedido / Gerar recibo");
            System.out.println("8. Cancelar pedido");
            System.out.println("0. Sair");
            System.out.print("Opção: ");
            opcao = Integer.parseInt(sc.nextLine().trim());

            switch (opcao) {
                case 1 -> cadastrarAlimento();
                case 2 -> restaurante.listarCardapio();
                case 3 -> criarPedido();
                case 4 -> restaurante.listarPedidos();
                case 5 -> { System.out.print("ID do pedido: ");
                            restaurante.enviarParaCozinha(Integer.parseInt(sc.nextLine().trim())); }
                case 6 -> { System.out.print("ID do pedido: ");
                            restaurante.marcarPronto(Integer.parseInt(sc.nextLine().trim())); }
                case 7 -> { System.out.print("ID do pedido: ");
                            restaurante.pagar(Integer.parseInt(sc.nextLine().trim())); }
                case 8 -> { System.out.print("ID do pedido: ");
                            restaurante.cancelarPedido(Integer.parseInt(sc.nextLine().trim())); }
                case 0 -> System.out.println("Encerrando...");
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    static void cadastrarAlimento() {
        System.out.print("Nome do alimento: ");
        String nome = sc.nextLine().trim();
        System.out.print("Preço: R$ ");
        double preco = Double.parseDouble(sc.nextLine().trim().replace(",", "."));
        restaurante.cadastrarAlimento(nome, preco);
    }

    static void criarPedido() {
        System.out.print("Nome do cliente: ");
        String cliente = sc.nextLine().trim();
        Pedido pedido = restaurante.criarPedido(cliente);

        while (true) {
            restaurante.listarCardapio();
            System.out.print("ID do alimento (0 para finalizar): ");
            int idAlimento = Integer.parseInt(sc.nextLine().trim());
            if (idAlimento == 0) break;

            restaurante.buscarAlimento(idAlimento).ifPresentOrElse(alimento -> {
                System.out.print("Quantidade: ");
                int qtd = Integer.parseInt(sc.nextLine().trim());
                pedido.adicionarItem(new ItemPedido(alimento, qtd));
                System.out.println("Item adicionado.");
            }, () -> System.out.println("Alimento não encontrado."));
        }
        System.out.println("Pedido finalizado:\n" + pedido);
    }
}
