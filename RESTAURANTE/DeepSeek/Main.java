import java.util.*;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static AlimentoRepository alimentoRepository;
    private static PedidoRepository pedidoRepository;
    private static CozinhaService cozinhaService;
    private static PagamentoService pagamentoService;
    private static ReciboService reciboService;
    
    public static void main(String[] args) {
        inicializarSistema();
        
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
                    gerenciarCardapio();
                    break;
                case 5:
                    visualizarPedidosCozinha();
                    break;
                case 0:
                    System.out.println("Saindo do sistema...");
                    return;
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }
    
    private static void inicializarSistema() {
        alimentoRepository = new AlimentoRepository();
        pedidoRepository = new PedidoRepository();
        cozinhaService = new CozinhaService(pedidoRepository);
        pagamentoService = new PagamentoService();
        reciboService = new ReciboService();
        System.out.println("🚀 Sistema de Restaurante Inicializado!\n");
    }
    
    private static void exibirMenuPrincipal() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("         SISTEMA DE RESTAURANTE");
        System.out.println("=".repeat(50));
        System.out.println("1. Criar Novo Pedido");
        System.out.println("2. Visualizar Pedidos");
        System.out.println("3. Atualizar Status do Pedido");
        System.out.println("4. Gerenciar Cardápio");
        System.out.println("5. Visualizar Pedidos na Cozinha");
        System.out.println("0. Sair");
        System.out.println("=".repeat(50));
    }
    
    private static void criarPedido() {
        Pedido pedido = new Pedido();
        
        System.out.println("\n📝 CRIANDO NOVO PEDIDO");
        System.out.println("-".repeat(50));
        
        while (true) {
            exibirCardapio();
            int idAlimento = lerInteiro("Digite o ID do alimento (0 para finalizar): ");
            
            if (idAlimento == 0) break;
            
            Alimento alimento = alimentoRepository.buscarPorId(idAlimento);
            if (alimento == null) {
                System.out.println("❌ Alimento não encontrado!");
                continue;
            }
            
            int quantidade = lerInteiro("Digite a quantidade: ");
            if (quantidade <= 0) {
                System.out.println("❌ Quantidade inválida!");
                continue;
            }
            
            pedido.adicionarItem(alimento, quantidade);
            System.out.println("✅ Item adicionado: " + quantidade + "x " + alimento.getNome());
        }
        
        if (pedido.getItens().isEmpty()) {
            System.out.println("❌ Pedido vazio! Cancelando...");
            return;
        }
        
        System.out.print("Observações (opcional): ");
        String obs = scanner.nextLine();
        if (!obs.isEmpty()) {
            pedido.setObservacoes(obs);
        }
        
        pedidoRepository.salvar(pedido);
        System.out.println("\n✅ Pedido #" + pedido.getId() + " criado com sucesso!");
        System.out.println("Total: R$ " + String.format("%.2f", pedido.getTotal()));
        
        // Perguntar se deseja enviar para cozinha
        String enviar = lerString("Deseja enviar para cozinha? (S/N): ");
        if (enviar.equalsIgnoreCase("S")) {
            cozinhaService.enviarParaCozinha(pedido);
        }
        
        // Perguntar se deseja pagar agora
        String pagar = lerString("Deseja finalizar pagamento agora? (S/N): ");
        if (pagar.equalsIgnoreCase("S")) {
            realizarPagamento(pedido);
        }
    }
    
    private static void exibirCardapio() {
        System.out.println("\n📋 CARDÁPIO:");
        System.out.println("-".repeat(40));
        List<Alimento> alimentos = alimentoRepository.listarTodos();
        
        // Agrupar por categoria
        Map<String, List<Alimento>> porCategoria = new HashMap<>();
        for (Alimento a : alimentos) {
            porCategoria.computeIfAbsent(a.getCategoria(), k -> new ArrayList<>()).add(a);
        }
        
        for (Map.Entry<String, List<Alimento>> entry : porCategoria.entrySet()) {
            System.out.println("\n" + entry.getKey() + ":");
            for (Alimento a : entry.getValue()) {
                System.out.printf("  %d. %s - R$ %.2f%n", a.getId(), a.getNome(), a.getPreco());
            }
        }
        System.out.println("-".repeat(40));
    }
    
    private static void visualizarPedidos() {
        System.out.println("\n📋 LISTA DE PEDIDOS");
        System.out.println("-".repeat(50));
        
        List<Pedido> pedidos = pedidoRepository.listarTodos();
        if (pedidos.isEmpty()) {
            System.out.println("Nenhum pedido encontrado.");
            return;
        }
        
        for (Pedido p : pedidos) {
            System.out.println(p);
            System.out.println("-".repeat(30));
        }
    }
    
    private static void atualizarStatusPedido() {
        visualizarPedidos();
        int id = lerInteiro("\nDigite o ID do pedido: ");
        Pedido pedido = pedidoRepository.buscarPorId(id);
        
        if (pedido == null) {
            System.out.println("❌ Pedido não encontrado!");
            return;
        }
        
        System.out.println("\nStatus atual: " + pedido.getStatus().getDescricao());
        System.out.println("Novo status:");
        StatusPedido[] statuses = StatusPedido.values();
        for (int i = 0; i < statuses.length; i++) {
            System.out.println((i+1) + ". " + statuses[i].getDescricao());
        }
        
        int opcao = lerInteiro("Escolha: ");
        if (opcao >= 1 && opcao <= statuses.length) {
            cozinhaService.atualizarStatusManual(id, statuses[opcao-1]);
            
            // Se o status for PRONTO, oferecer para entregar
            if (statuses[opcao-1] == StatusPedido.PRONTO) {
                String entregar = lerString("Deseja entregar o pedido? (S/N): ");
                if (entregar.equalsIgnoreCase("S")) {
                    cozinhaService.atualizarStatusManual(id, StatusPedido.ENTREGUE);
                }
            }
            
            // Se o status for ENTREGUE, oferecer para pagar
            if (statuses[opcao-1] == StatusPedido.ENTREGUE) {
                String pagar = lerString("Deseja processar pagamento? (S/N): ");
                if (pagar.equalsIgnoreCase("S")) {
                    realizarPagamento(pedido);
                }
            }
        } else {
            System.out.println("❌ Opção inválida!");
        }
    }
    
    private static void realizarPagamento(Pedido pedido) {
        System.out.println("\n💳 FORMAS DE PAGAMENTO:");
        System.out.println("1. Dinheiro");
        System.out.println("2. Cartão de Crédito");
        System.out.println("3. Cartão de Débito");
        System.out.println("4. Pix");
        
        int opcao = lerInteiro("Escolha: ");
        String formaPagamento = "";
        
        switch (opcao) {
            case 1: formaPagamento = "Dinheiro"; break;
            case 2: formaPagamento = "Cartão de Crédito"; break;
            case 3: formaPagamento = "Cartão de Débito"; break;
            case 4: formaPagamento = "Pix"; break;
            default: formaPagamento = "Dinheiro";
        }
        
        if (pagamentoService.processarPagamento(pedido, formaPagamento)) {
            String recibo = pagamentoService.gerarRecibo(pedido, formaPagamento);
            System.out.println(recibo);
            
            String salvarArquivo = lerString("Salvar recibo em arquivo? (S/N): ");
            if (salvarArquivo.equalsIgnoreCase("S")) {
                reciboService.salvarReciboEmArquivo(pedido, formaPagamento);
            }
        }
    }
    
    private static void gerenciarCardapio() {
        System.out.println("\n🍽️ GERENCIAR CARDÁPIO");
        System.out.println("1. Adicionar Alimento");
        System.out.println("2. Remover Alimento");
        System.out.println("3. Listar Alimentos");
        System.out.println("4. Voltar");
        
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
        }
    }
    
    private static void adicionarAlimento() {
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        double preco = lerDouble("Preço: ");
        System.out.print("Categoria: ");
        String categoria = scanner.nextLine();
        
        int novoId = alimentoRepository.listarTodos().size() + 1;
        Alimento novoAlimento = new Alimento(novoId, nome, preco, categoria);
        alimentoRepository.adicionarAlimento(novoAlimento);
        System.out.println("✅ Alimento adicionado com sucesso!");
    }
    
    private static void removerAlimento() {
        exibirCardapio();
        int id = lerInteiro("Digite o ID do alimento a remover: ");
        alimentoRepository.removerAlimento(id);
        System.out.println("✅ Alimento removido!");
    }
    
    private static void visualizarPedidosCozinha() {
        System.out.println("\n👨‍🍳 PEDIDOS NA COZINHA");
        System.out.println("-".repeat(50));
        
        List<Pedido> emPreparo = pedidoRepository.buscarPorStatus(StatusPedido.EM_PREPARO);
        List<Pedido> prontos = pedidoRepository.buscarPorStatus(StatusPedido.PRONTO);
        
        System.out.println("\n📝 EM PREPARO:");
        if (emPreparo.isEmpty()) {
            System.out.println("  Nenhum pedido em preparo.");
        } else {
            for (Pedido p : emPreparo) {
                System.out.printf("  Pedido #%d - %d itens%n", p.getId(), p.getItens().size());
            }
        }
        
        System.out.println("\n✅ PRONTOS PARA ENTREGA:");
        if (prontos.isEmpty()) {
            System.out.println("  Nenhum pedido pronto.");
        } else {
            for (Pedido p : prontos) {
                System.out.printf("  Pedido #%d - %d itens%n", p.getId(), p.getItens().size());
            }
        }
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
    
    private static String lerString(String mensagem) {
        System.out.print(mensagem);
        return scanner.nextLine();
    }
}