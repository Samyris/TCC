// RestauranteSistema.java
import java.util.*;
// Recibo.java
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Date;

public class RestauranteSistema {
    private static Scanner scanner = new Scanner(System.in);
    private static Map<Integer, Alimento> cardapio = new HashMap<>();
    private static List<Pedido> pedidos = new ArrayList<>();
    private static final Cozinha cozinha = new Cozinha();
    private static PagamentoService pagamentoService = new PagamentoService();
    private static int proximoIdAlimento = 1;
    
    public static void main(String[] args) {
        inicializarCardapio();
        
        while (true) {
            exibirMenuPrincipal();
            int opcao = lerInteiro("Escolha uma opção: ");
            
            switch (opcao) {
                case 1:
                    criarPedido();
                    break;
                case 2:
                    visualizarPedidos();
                    break;
                case 3:
                    atualizarStatusPedido();
                    break;
                case 4:
                    cozinha.exibirPedidosCozinha();
                    break;
                case 5:
                    processarPagamento();
                    break;
                case 6:
                    gerenciarCardapio();
                    break;
                case 7:
                    System.out.println("Encerrando sistema...");
                    return;
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }
    
    private static void exibirMenuPrincipal() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("       SISTEMA DE PEDIDOS - RESTAURANTE");
        System.out.println("=".repeat(50));
        System.out.println("1. Criar Novo Pedido");
        System.out.println("2. Visualizar Pedidos");
        System.out.println("3. Atualizar Status do Pedido");
        System.out.println("4. Visualizar Cozinha");
        System.out.println("5. Processar Pagamento");
        System.out.println("6. Gerenciar Cardápio");
        System.out.println("7. Sair");
        System.out.println("=".repeat(50));
    }
    
    private static void inicializarCardapio() {
        cardapio.put(proximoIdAlimento, new Alimento(proximoIdAlimento++, "Pizza Margherita", 45.90, "Pizza"));
        cardapio.put(proximoIdAlimento, new Alimento(proximoIdAlimento++, "Hambúrguer", 25.90, "Sanduíche"));
        cardapio.put(proximoIdAlimento, new Alimento(proximoIdAlimento++, "Salada Caesar", 32.90, "Salada"));
        cardapio.put(proximoIdAlimento, new Alimento(proximoIdAlimento++, "Refrigerante", 8.00, "Bebida"));
        cardapio.put(proximoIdAlimento, new Alimento(proximoIdAlimento++, "Suco Natural", 12.00, "Bebida"));
        cardapio.put(proximoIdAlimento, new Alimento(proximoIdAlimento++, "Sorvete", 15.00, "Sobremesa"));
    }
    
    private static void criarPedido() {
        Pedido pedido = new Pedido();
        
        System.out.println("\n=== NOVO PEDIDO ===");
        System.out.println("Pedido #" + pedido.getNumero());
        
        while (true) {
            exibirCardapio();
            
            int idAlimento = lerInteiro("Digite o ID do alimento (0 para finalizar): ");
            if (idAlimento == 0) break;
            
            Alimento alimento = cardapio.get(idAlimento);
            if (alimento == null) {
                System.out.println("Alimento não encontrado!");
                continue;
            }
            
            int quantidade = lerInteiro("Digite a quantidade: ");
            if (quantidade <= 0) {
                System.out.println("Quantidade inválida!");
                continue;
            }
            
            pedido.adicionarItem(alimento, quantidade);
            System.out.printf("%s adicionado ao pedido! Subtotal: R$ %.2f\n", 
                            alimento.getNome(), alimento.getPreco() * quantidade);
        }
        
        if (pedido.getItens() == null) {
            System.out.println("Pedido vazio! Cancelando...");
            return;
        }
        
        System.out.print("Observações: ");
        pedido.setObservacoes(scanner.nextLine());
        
        pedidos.add(pedido);
        cozinha.receberPedido(pedido);
        
        System.out.printf("\nPedido #%d criado com sucesso! Total: R$ %.2f\n", 
                         pedido.getNumero(), pedido.getTotal());
    }
    
    private static void visualizarPedidos() {
        if (pedidos.isEmpty()) {
            System.out.println("Nenhum pedido encontrado.");
            return;
        }
        
        System.out.println("\n=== LISTA DE PEDIDOS ===");
        for (Pedido pedido : pedidos) {
            System.out.println("\n" + "-".repeat(40));
            System.out.println(pedido);
            System.out.println("Itens:");
            for (ItemPedido item : pedido.getItens()) {
                System.out.println("  " + item);
            }
            System.out.printf("Total: R$ %.2f\n", pedido.getTotal());
            if (!pedido.getObservacoes().isEmpty()) {
                System.out.println("Obs: " + pedido.getObservacoes());
            }
        }
    }
    
    private static void atualizarStatusPedido() {
        System.out.println("\n=== ATUALIZAR STATUS DO PEDIDO ===");
        System.out.println("1. Cozinha - Iniciar Preparo");
        System.out.println("2. Cozinha - Marcar como Pronto");
        System.out.println("3. Garçom - Entregar Pedido");
        System.out.println("4. Cancelar Pedido");
        
        int opcao = lerInteiro("Escolha: ");
        int numeroPedido = lerInteiro("Número do pedido: ");
        
        Pedido pedido = encontrarPedido(numeroPedido);
        if (pedido == null) {
            System.out.println("Pedido não encontrado!");
            return;
        }
        
        switch (opcao) {
            case 1:
                cozinha.iniciarPreparo(numeroPedido);
                break;
            case 2:
                cozinha.pedidoPronto(numeroPedido);
                break;
            case 3:
                cozinha.entregarPedido(numeroPedido);
                break;
            case 4:
                pedido.setStatus(StatusPedido.CANCELADO);
                System.out.println("Pedido #" + numeroPedido + " cancelado!");
                break;
            default:
                System.out.println("Opção inválida!");
        }
    }
    
    private static void processarPagamento() {
        System.out.println("\n=== PROCESSAR PAGAMENTO ===");
        
        List<Pedido> pedidosProntos = cozinha.getPedidosProntos();
        if (pedidosProntos.isEmpty()) {
            System.out.println("Não há pedidos prontos para pagamento.");
            return;
        }
        
        System.out.println("Pedidos prontos para pagamento:");
        for (Pedido pedido : pedidosProntos) {
            System.out.printf("#%d - Total: R$ %.2f\n", pedido.getNumero(), pedido.getTotal());
        }
        
        int numeroPedido = lerInteiro("Número do pedido: ");
        Pedido pedido = null;
        for (Pedido p : pedidosProntos) {
            if (p.getNumero() == numeroPedido) {
                pedido = p;
                break;
            }
        }
        
        if (pedido == null) {
            System.out.println("Pedido não está pronto ou não encontrado!");
            return;
        }
        
        System.out.println("Métodos de pagamento:");
        System.out.println("1. Dinheiro");
        System.out.println("2. Cartão de Crédito");
        System.out.println("3. Cartão de Débito");
        System.out.println("4. Pix");
        
        int metodo = lerInteiro("Escolha o método: ");
        String metodoPagamento = "";
        switch (metodo) {
            case 1: metodoPagamento = "Dinheiro"; break;
            case 2: metodoPagamento = "Cartão de Crédito"; break;
            case 3: metodoPagamento = "Cartão de Débito"; break;
            case 4: metodoPagamento = "Pix"; break;
            default: metodoPagamento = "Dinheiro";
        }
        
        boolean incluirTaxa = lerBooleano("Incluir taxa de serviço (10%)? (s/n): ");
        
        pagamentoService.processarPagamento(pedido, metodoPagamento, incluirTaxa);
    }
    
    private static void gerenciarCardapio() {
        System.out.println("\n=== GERENCIAR CARDÁPIO ===");
        System.out.println("1. Adicionar Alimento");
        System.out.println("2. Remover Alimento");
        System.out.println("3. Listar Cardápio");
        System.out.println("4. Alterar Preço");
        
        int opcao = lerInteiro("Escolha: ");
        
        switch (opcao) {
            case 1:
                adicionarAlimento();
                break;
            case 2:
                removerAlimento();
                break;
            case 3:
                exibirCardapio();
                break;
            case 4:
                alterarPreco();
                break;
            default:
                System.out.println("Opção inválida!");
        }
    }
    
    private static void adicionarAlimento() {
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        double preco = lerDouble("Preço: ");
        System.out.print("Categoria: ");
        String categoria = scanner.nextLine();
        
        Alimento alimento = new Alimento(proximoIdAlimento, nome, preco, categoria);
        cardapio.put(proximoIdAlimento++, alimento);
        System.out.println("Alimento adicionado com sucesso!");
    }
    
    private static void removerAlimento() {
        exibirCardapio();
        int id = lerInteiro("ID do alimento a remover: ");
        if (cardapio.remove(id) != null) {
            System.out.println("Alimento removido!");
        } else {
            System.out.println("Alimento não encontrado!");
        }
    }
    
    private static void alterarPreco() {
        exibirCardapio();
        int id = lerInteiro("ID do alimento: ");
        Alimento alimento = cardapio.get(id);
        if (alimento != null) {
            double novoPreco = lerDouble("Novo preço: ");
            alimento.setPreco(novoPreco);
            System.out.println("Preço atualizado!");
        } else {
            System.out.println("Alimento não encontrado!");
        }
    }
    
    private static void exibirCardapio() {
        System.out.println("\n=== CARDÁPIO ===");
        for (Alimento alimento : cardapio.values()) {
            System.out.println(alimento);
        }
        System.out.println("=".repeat(40));
    }
    
    private static Pedido encontrarPedido(int numero) {
        for (Pedido pedido : pedidos) {
            if (pedido.getNumero() == numero) {
                return pedido;
            }
        }
        return null;
    }
    
    private static int lerInteiro(String mensagem) {
        System.out.print(mensagem);
        while (!scanner.hasNextInt()) {
            System.out.print("Valor inválido! " + mensagem);
            scanner.next();
        }
        int valor = scanner.nextInt();
        scanner.nextLine();
        return valor;
    }
    
    private static double lerDouble(String mensagem) {
        System.out.print(mensagem);
        while (!scanner.hasNextDouble()) {
            System.out.print("Valor inválido! " + mensagem);
            scanner.next();
        }
        double valor = scanner.nextDouble();
        scanner.nextLine();
        return valor;
    }
    
    private static boolean lerBooleano(String mensagem) {
        System.out.print(mensagem);
        String resposta = scanner.nextLine().toLowerCase();
        return resposta.equals("s") || resposta.equals("sim");
    }
}