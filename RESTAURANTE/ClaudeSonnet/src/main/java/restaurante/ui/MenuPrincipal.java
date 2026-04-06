package restaurante.ui;

import restaurante.repository.PedidoRepository;
import restaurante.service.AlimentoService;
import restaurante.service.CozinhaService;
import restaurante.service.PedidoService;
import restaurante.util.ConsoleUI;

import java.util.Scanner;

public class MenuPrincipal {
    private Scanner scanner;
    private PedidoService pedidoService;
    private AlimentoService alimentoService;
    private CozinhaService cozinhaService;

    public MenuPrincipal() {
        this.scanner = new Scanner(System.in);
        this.pedidoService = PedidoService.getInstance();
        this.alimentoService = AlimentoService.getInstance();
        this.cozinhaService = CozinhaService.getInstance();
    }

    public void iniciar() {
        boolean rodando = true;
        while (rodando) {
            exibirMenuPrincipal();
            int opcao = lerOpcao(0, 5);

            switch (opcao) {
                case 1 -> menuPedidos();
                case 2 -> menuCardapio();
                case 3 -> cozinhaService.menuCozinha(scanner);
                case 4 -> menuRelatorios();
                case 5 -> exibirSobre();
                case 0 -> {
                    ConsoleUI.limparTela();
                    System.out.println(ConsoleUI.CYAN + ConsoleUI.BOLD);
                    System.out.println("  Obrigado por usar o Sistema de Pedidos!");
                    System.out.println("  Até logo! 👋" + ConsoleUI.RESET);
                    System.out.println();
                    rodando = false;
                }
            }
        }
    }

    private void exibirMenuPrincipal() {
        ConsoleUI.cabecalhoSistema();

        // Dashboard rápido
        PedidoRepository repo = PedidoRepository.getInstance();
        int ativos = repo.listarAtivos().size();
        int cozinha = repo.listarNaCozinha().size();
        System.out.printf("  %s📊 DASHBOARD:%s  Pedidos Ativos: %s%d%s  |  Na Cozinha: %s%d%s  |  Faturamento: %sR$ %.2f%s%n%n",
                ConsoleUI.BOLD, ConsoleUI.RESET,
                ConsoleUI.GREEN + ConsoleUI.BOLD, ativos, ConsoleUI.RESET,
                ConsoleUI.MAGENTA + ConsoleUI.BOLD, cozinha, ConsoleUI.RESET,
                ConsoleUI.YELLOW + ConsoleUI.BOLD, repo.totalVendas(), ConsoleUI.RESET);

        ConsoleUI.linhaDupla();
        System.out.println();
        ConsoleUI.opcaoMenu(1, "📋  Gerenciar Pedidos");
        ConsoleUI.opcaoMenu(2, "🍽️   Gerenciar Cardápio");
        ConsoleUI.opcaoMenu(3, "👨‍🍳  Painel da Cozinha");
        ConsoleUI.opcaoMenu(4, "📊  Relatórios");
        ConsoleUI.opcaoMenu(5, "ℹ️   Sobre o Sistema");
        ConsoleUI.opcaoMenu(0, "🚪  Sair");
        System.out.println();
    }

    private void menuPedidos() {
        boolean voltar = false;
        while (!voltar) {
            ConsoleUI.cabecalhoSistema();
            ConsoleUI.titulo("📋  GERENCIAR PEDIDOS");

            ConsoleUI.opcaoMenu(1,  "Novo Pedido");
            ConsoleUI.opcaoMenu(2,  "Ver Pedidos Ativos");
            ConsoleUI.opcaoMenu(3,  "Ver Todos os Pedidos");
            ConsoleUI.opcaoMenu(4,  "Detalhar Pedido");
            ConsoleUI.opcaoMenu(5,  "Adicionar Itens ao Pedido");
            ConsoleUI.opcaoMenu(6,  "Remover Item do Pedido");
            ConsoleUI.opcaoMenu(7,  "Atualizar Status");
            ConsoleUI.opcaoMenu(8,  "Confirmar e Enviar para Cozinha");
            ConsoleUI.opcaoMenu(9,  "💰 Processar Pagamento");
            ConsoleUI.opcaoMenu(10, "🧾 Gerar Recibo");
            ConsoleUI.opcaoMenu(11, "📜 Ver Histórico do Pedido");
            ConsoleUI.opcaoMenu(0,  "Voltar");
            System.out.println();

            int opcao = lerOpcao(0, 11);
            switch (opcao) {
                case 1  -> { pedidoService.criarPedido(scanner); ConsoleUI.pausar(); }
                case 2  -> { pedidoService.listarPedidosAtivos(); ConsoleUI.pausar(); }
                case 3  -> { pedidoService.listarTodosPedidos(); ConsoleUI.pausar(); }
                case 4  -> {
                    String id = ConsoleUI.lerString("ID ou Número do pedido");
                    var p = PedidoRepository.getInstance().buscarPorId(id.toUpperCase());
                    if (p.isEmpty()) p = PedidoRepository.getInstance().buscarPorNumero(id.toUpperCase());
                    p.ifPresentOrElse(
                        pedido -> { pedidoService.exibirPedido(pedido); ConsoleUI.pausar(); },
                        () -> { ConsoleUI.erro("Pedido não encontrado."); ConsoleUI.pausar(); }
                    );
                }
                case 5  -> {
                    String id2 = ConsoleUI.lerString("ID ou Número do pedido");
                    var p2 = PedidoRepository.getInstance().buscarPorId(id2.toUpperCase());
                    if (p2.isEmpty()) p2 = PedidoRepository.getInstance().buscarPorNumero(id2.toUpperCase());
                    p2.ifPresentOrElse(
                        pedido -> pedidoService.adicionarItens(pedido, scanner),
                        () -> ConsoleUI.erro("Pedido não encontrado.")
                    );
                    ConsoleUI.pausar();
                }
                case 6  -> { pedidoService.removerItemPedido(scanner); ConsoleUI.pausar(); }
                case 7  -> { pedidoService.atualizarStatus(scanner); ConsoleUI.pausar(); }
                case 8  -> { pedidoService.confirmarEEnviarCozinha(scanner); ConsoleUI.pausar(); }
                case 9  -> { pedidoService.processarPagamento(scanner); ConsoleUI.pausar(); }
                case 10 -> { pedidoService.gerarRecibo(scanner); ConsoleUI.pausar(); }
                case 11 -> { pedidoService.exibirHistorico(scanner); ConsoleUI.pausar(); }
                case 0  -> voltar = true;
            }
        }
    }

    private void menuCardapio() {
        boolean voltar = false;
        while (!voltar) {
            ConsoleUI.cabecalhoSistema();
            ConsoleUI.titulo("🍽️  GERENCIAR CARDÁPIO");

            ConsoleUI.opcaoMenu(1, "Ver Cardápio Completo");
            ConsoleUI.opcaoMenu(2, "Cadastrar Novo Alimento");
            ConsoleUI.opcaoMenu(3, "Editar Alimento");
            ConsoleUI.opcaoMenu(4, "Ativar/Desativar Disponibilidade");
            ConsoleUI.opcaoMenu(5, "Remover Alimento");
            ConsoleUI.opcaoMenu(0, "Voltar");
            System.out.println();

            int opcao = lerOpcao(0, 5);
            switch (opcao) {
                case 1 -> { alimentoService.listarCardapio(); ConsoleUI.pausar(); }
                case 2 -> { alimentoService.cadastrarAlimento(scanner); ConsoleUI.pausar(); }
                case 3 -> { alimentoService.editarAlimento(scanner); ConsoleUI.pausar(); }
                case 4 -> { alimentoService.alternarDisponibilidade(scanner); ConsoleUI.pausar(); }
                case 5 -> { alimentoService.removerAlimento(scanner); ConsoleUI.pausar(); }
                case 0 -> voltar = true;
            }
        }
    }

    private void menuRelatorios() {
        ConsoleUI.cabecalhoSistema();
        ConsoleUI.titulo("📊  RELATÓRIOS");

        PedidoRepository repo = PedidoRepository.getInstance();

        System.out.println(ConsoleUI.BOLD + "  ─── RESUMO GERAL ───" + ConsoleUI.RESET);
        System.out.printf("  Total de pedidos:    %d%n", repo.totalPedidos());
        System.out.printf("  Pedidos ativos:      %d%n", repo.listarAtivos().size());
        System.out.printf("  Na cozinha:          %d%n", repo.listarNaCozinha().size());
        System.out.printf("  Pedidos pagos:       %d%n", repo.listarPorStatus(restaurante.model.StatusPedido.PAGO).size());
        System.out.printf("  Cancelados:          %d%n", repo.listarPorStatus(restaurante.model.StatusPedido.CANCELADO).size());
        System.out.printf("  Faturamento total:   R$ %.2f%n", repo.totalVendas());

        ConsoleUI.linhaSimples();
        System.out.println(ConsoleUI.BOLD + "  ─── POR STATUS ───" + ConsoleUI.RESET);
        for (restaurante.model.StatusPedido s : restaurante.model.StatusPedido.values()) {
            int qtd = repo.listarPorStatus(s).size();
            if (qtd > 0)
                System.out.printf("  %-35s %d pedido(s)%n", s.getDescricao(), qtd);
        }

        ConsoleUI.pausar();
    }

    private void exibirSobre() {
        ConsoleUI.cabecalhoSistema();
        ConsoleUI.titulo("ℹ️   SOBRE O SISTEMA");
        System.out.println("  Sistema de Pedidos para Restaurante v1.0");
        System.out.println("  Desenvolvido em Java - Terminal");
        System.out.println();
        System.out.println("  Funcionalidades:");
        System.out.println("    ✓ Cadastro e gerenciamento de alimentos e preços");
        System.out.println("    ✓ Criação e visualização de pedidos");
        System.out.println("    ✓ Atualização de status de pedidos");
        System.out.println("    ✓ Integração com cozinha (envio e comunicação)");
        System.out.println("    ✓ Cálculo automático de totais");
        System.out.println("    ✓ Processamento de pagamentos (Dinheiro/Cartão/PIX)");
        System.out.println("    ✓ Geração de recibos detalhados");
        System.out.println("    ✓ Histórico completo de cada pedido");
        System.out.println("    ✓ Dashboard com indicadores em tempo real");
        ConsoleUI.pausar();
    }

    private int lerOpcao(int min, int max) {
        while (true) {
            System.out.print(ConsoleUI.BOLD + "  → Opção [" + min + "-" + max + "]: " + ConsoleUI.RESET);
            try {
                int val = Integer.parseInt(scanner.nextLine().trim());
                if (val >= min && val <= max) return val;
            } catch (NumberFormatException ignored) {}
            ConsoleUI.erro("Opção inválida. Digite um número entre " + min + " e " + max + ".");
        }
    }
}
