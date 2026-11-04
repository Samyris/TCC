import java.util.Optional;
import java.util.Scanner;

public class RestauranteApp {
    private Scanner scanner;
    private Cardapio cardapio;
    private Cozinha cozinha;
    private GerenciadorPedidos gerenciador;

    public RestauranteApp(Scanner scanner) {
        this.scanner = scanner;
        this.cardapio = new Cardapio();
        this.cozinha = new Cozinha();
        this.gerenciador = new GerenciadorPedidos(cozinha, cardapio);
    }

    public void iniciar() {
        exibirBoasVindas();
        boolean rodando = true;
        while (rodando) {
            exibirMenuPrincipal();
            int opcao = lerInt("Escolha uma opção");
            switch (opcao) {
                case 1 -> menuPedidos();
                case 2 -> menuCozinha();
                case 3 -> menuCardapio();
                case 4 -> menuPagamento();
                case 0 -> {
                    System.out.println("\n  Encerrando o sistema. Até logo! 👋\n");
                    rodando = false;
                }
                default -> System.out.println("  ⚠️  Opção inválida.");
            }
        }
    }

    // ===== MENUS =====

    private void exibirMenuPrincipal() {
        System.out.println("\n" + "═".repeat(50));
        System.out.println("       🍴  SISTEMA DE PEDIDOS - RESTAURANTE  🍴");
        System.out.println("═".repeat(50));
        System.out.println("  [1] Gerenciar Pedidos");
        System.out.println("  [2] Painel da Cozinha");
        System.out.println("  [3] Gerenciar Cardápio");
        System.out.println("  [4] Pagamentos & Recibos");
        System.out.println("  [0] Sair");
        System.out.println("═".repeat(50));
    }

    // ───── MENU PEDIDOS ─────
    private void menuPedidos() {
        boolean voltar = false;
        while (!voltar) {
            System.out.println("\n┌─── PEDIDOS ──────────────────────────────┐");
            System.out.println("│  [1] Novo Pedido                          │");
            System.out.println("│  [2] Adicionar Item ao Pedido             │");
            System.out.println("│  [3] Enviar Pedido para a Cozinha         │");
            System.out.println("│  [4] Visualizar Todos os Pedidos          │");
            System.out.println("│  [5] Detalhes de um Pedido                │");
            System.out.println("│  [6] Atualizar Status do Pedido           │");
            System.out.println("│  [0] Voltar                               │");
            System.out.println("└───────────────────────────────────────────┘");
            int op = lerInt("Opção");
            switch (op) {
                case 1 -> fluxoNovoPedido();
                case 2 -> fluxoAdicionarItem();
                case 3 -> fluxoEnviarCozinha();
                case 4 -> gerenciador.exibirTodos();
                case 5 -> gerenciador.exibirDetalhesPedido(lerInt("ID do Pedido"));
                case 6 -> fluxoAtualizarStatus();
                case 0 -> voltar = true;
                default -> System.out.println("  ⚠️  Opção inválida.");
            }
        }
    }

    private void fluxoNovoPedido() {
        System.out.println("\n  ── Criar Novo Pedido ──");
        String nome = lerTexto("Nome do Cliente");
        int mesa = lerInt("Número da Mesa");
        String obs = lerTextoOpcional("Observação geral (Enter para pular)");
        Pedido pedido = gerenciador.criarPedido(nome, mesa, obs);

        System.out.println("\n  Deseja adicionar itens agora? (s/n)");
        if (lerTexto("").equalsIgnoreCase("s")) {
            cardapio.exibirCardapio();
            adicionarItensLoop(pedido.getId());
        }
    }

    private void fluxoAdicionarItem() {
        gerenciador.exibirTodos();
        int idPedido = lerInt("\nID do Pedido");
        cardapio.exibirCardapio();
        adicionarItensLoop(idPedido);
    }

    private void adicionarItensLoop(int idPedido) {
        boolean continuar = true;
        while (continuar) {
            int idAlimento = lerInt("\nID do Alimento (0 para parar)");
            if (idAlimento == 0) break;
            int qtd = lerInt("Quantidade");
            String obs = lerTextoOpcional("Observação do item (Enter para pular)");
            gerenciador.adicionarItem(idPedido, idAlimento, qtd, obs);
            System.out.println("  Adicionar outro item? (s/n)");
            continuar = lerTexto("").equalsIgnoreCase("s");
        }
        gerenciador.exibirDetalhesPedido(idPedido);
    }

    private void fluxoEnviarCozinha() {
        gerenciador.exibirTodos();
        int id = lerInt("\nID do Pedido para enviar à cozinha");
        gerenciador.enviarParaCozinha(id);
    }

    private void fluxoAtualizarStatus() {
        gerenciador.exibirTodos();
        int id = lerInt("\nID do Pedido");
        System.out.println("\n  Status disponíveis:");
        StatusPedido[] statuses = StatusPedido.values();
        for (int i = 0; i < statuses.length; i++) {
            System.out.println("  [" + (i + 1) + "] " + statuses[i].getDescricao());
        }
        int escolha = lerInt("Escolha o novo status");
        if (escolha < 1 || escolha > statuses.length) {
            System.out.println("  ⚠️  Opção inválida.");
            return;
        }
        gerenciador.atualizarStatus(id, statuses[escolha - 1]);
    }

    // ───── MENU COZINHA ─────
    private void menuCozinha() {
        boolean voltar = false;
        while (!voltar) {
            System.out.println("\n┌─── COZINHA ──────────────────────────────┐");
            System.out.println("│  [1] Ver Fila da Cozinha                  │");
            System.out.println("│  [2] Iniciar Preparo de Pedido            │");
            System.out.println("│  [3] Finalizar Preparo (Pedido Pronto)    │");
            System.out.println("│  [0] Voltar                               │");
            System.out.println("└───────────────────────────────────────────┘");
            int op = lerInt("Opção");
            switch (op) {
                case 1 -> cozinha.exibirFilaCozinha();
                case 2 -> {
                    cozinha.exibirFilaCozinha();
                    int id = lerInt("\nID do Pedido para iniciar preparo");
                    cozinha.iniciarPreparo(id);
                }
                case 3 -> {
                    cozinha.exibirFilaCozinha();
                    int id = lerInt("\nID do Pedido para marcar como PRONTO");
                    cozinha.finalizarPreparo(id);
                }
                case 0 -> voltar = true;
                default -> System.out.println("  ⚠️  Opção inválida.");
            }
        }
    }

    // ───── MENU CARDÁPIO ─────
    private void menuCardapio() {
        boolean voltar = false;
        while (!voltar) {
            System.out.println("\n┌─── CARDÁPIO ─────────────────────────────┐");
            System.out.println("│  [1] Ver Cardápio Completo                │");
            System.out.println("│  [2] Cadastrar Novo Alimento              │");
            System.out.println("│  [3] Alterar Disponibilidade              │");
            System.out.println("│  [4] Editar Preço de Alimento             │");
            System.out.println("│  [0] Voltar                               │");
            System.out.println("└───────────────────────────────────────────┘");
            int op = lerInt("Opção");
            switch (op) {
                case 1 -> cardapio.exibirCardapio();
                case 2 -> fluxoCadastrarAlimento();
                case 3 -> fluxoAlterarDisponibilidade();
                case 4 -> fluxoEditarPreco();
                case 0 -> voltar = true;
                default -> System.out.println("  ⚠️  Opção inválida.");
            }
        }
    }

    private void fluxoCadastrarAlimento() {
        System.out.println("\n  ── Cadastrar Novo Alimento ──");
        String nome = lerTexto("Nome do Alimento");
        String descricao = lerTexto("Descrição");
        double preco = lerDouble("Preço (ex: 29.90)");
        String categoria = lerTexto("Categoria (ex: Prato Principal, Bebida, Sobremesa)");
        Alimento novo = new Alimento(nome, descricao, preco, categoria);
        cardapio.cadastrarAlimento(novo);
        System.out.println("  ✔ Alimento cadastrado: " + novo);
    }

    private void fluxoAlterarDisponibilidade() {
        cardapio.exibirCardapio();
        int id = lerInt("\nID do Alimento");
        Optional<Alimento> opt = cardapio.buscarPorId(id);
        if (opt.isEmpty()) { System.out.println("  ⚠️  Alimento não encontrado."); return; }
        Alimento a = opt.get();
        a.setDisponivel(!a.isDisponivel());
        System.out.println("  ✔ " + a.getNome() + " agora está: "
                + (a.isDisponivel() ? "✓ Disponível" : "✗ Indisponível"));
    }

    private void fluxoEditarPreco() {
        cardapio.exibirCardapio();
        int id = lerInt("\nID do Alimento");
        Optional<Alimento> opt = cardapio.buscarPorId(id);
        if (opt.isEmpty()) { System.out.println("  ⚠️  Alimento não encontrado."); return; }
        Alimento a = opt.get();
        System.out.println("  Preço atual: R$ " + String.format("%.2f", a.getPreco()));
        double novoPreco = lerDouble("Novo preço");
        a.setPreco(novoPreco);
        System.out.println("  ✔ Preço de " + a.getNome() + " atualizado para R$ " + String.format("%.2f", novoPreco));
    }

    // ───── MENU PAGAMENTO ─────
    private void menuPagamento() {
        boolean voltar = false;
        while (!voltar) {
            System.out.println("\n┌─── PAGAMENTO & RECIBOS ──────────────────┐");
            System.out.println("│  [1] Registrar Pagamento                  │");
            System.out.println("│  [2] Gerar Recibo de Pedido               │");
            System.out.println("│  [3] Ver Pedidos Pendentes de Pagamento   │");
            System.out.println("│  [0] Voltar                               │");
            System.out.println("└───────────────────────────────────────────┘");
            int op = lerInt("Opção");
            switch (op) {
                case 1 -> fluxoRegistrarPagamento();
                case 2 -> {
                    gerenciador.exibirTodos();
                    int id = lerInt("\nID do Pedido");
                    Optional<Pedido> opt = gerenciador.buscarPorId(id);
                    if (opt.isEmpty()) { System.out.println("  ⚠️  Pedido não encontrado."); break; }
                    System.out.println(opt.get().gerarRecibo());
                }
                case 3 -> {
                    System.out.println("\n  ── Pedidos Pendentes de Pagamento ──");
                    var pendentes = gerenciador.listarTodos().stream()
                            .filter(p -> !p.isPago() && p.getStatus() != StatusPedido.CANCELADO)
                            .toList();
                    if (pendentes.isEmpty()) System.out.println("  Nenhum pedido pendente.");
                    else pendentes.forEach(p -> System.out.println("  " + p.resumo()));
                }
                case 0 -> voltar = true;
                default -> System.out.println("  ⚠️  Opção inválida.");
            }
        }
    }

    private void fluxoRegistrarPagamento() {
        gerenciador.exibirTodos();
        int id = lerInt("\nID do Pedido para pagamento");
        Optional<Pedido> opt = gerenciador.buscarPorId(id);
        if (opt.isEmpty()) { System.out.println("  ⚠️  Pedido não encontrado."); return; }

        Pedido pedido = opt.get();
        System.out.println("\n  Total a pagar: R$ " + String.format("%.2f", pedido.calcularTotal()));
        System.out.println("\n  Formas de pagamento:");
        System.out.println("  [1] Dinheiro");
        System.out.println("  [2] Cartão de Débito");
        System.out.println("  [3] Cartão de Crédito");
        System.out.println("  [4] PIX");
        int forma = lerInt("Escolha");
        String formaPagamento = switch (forma) {
            case 1 -> "Dinheiro";
            case 2 -> "Cartão de Débito";
            case 3 -> "Cartão de Crédito";
            case 4 -> "PIX";
            default -> "Outro";
        };

        if (gerenciador.registrarPagamento(id, formaPagamento)) {
            System.out.println(pedido.gerarRecibo());
        }
    }

    // ===== UTILITÁRIOS DE LEITURA =====

    private int lerInt(String prompt) {
        while (true) {
            System.out.print("  " + prompt + ": ");
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("  ⚠️  Digite um número válido.");
            }
        }
    }

    private double lerDouble(String prompt) {
        while (true) {
            System.out.print("  " + prompt + ": ");
            try {
                return Double.parseDouble(scanner.nextLine().trim().replace(",", "."));
            } catch (NumberFormatException e) {
                System.out.println("  ⚠️  Digite um valor numérico válido (ex: 29.90).");
            }
        }
    }

    private String lerTexto(String prompt) {
        System.out.print("  " + prompt + ": ");
        return scanner.nextLine().trim();
    }

    private String lerTextoOpcional(String prompt) {
        System.out.print("  " + prompt + ": ");
        return scanner.nextLine().trim();
    }

    private void exibirBoasVindas() {
        System.out.println("\n" + "═".repeat(50));
        System.out.println("   🍴  BEM-VINDO AO SISTEMA DE RESTAURANTE  🍴");
        System.out.println("       Gestão de Pedidos, Cozinha e Pagamentos");
        System.out.println("═".repeat(50));
    }
}
