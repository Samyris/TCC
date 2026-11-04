package restaurante.service;

import restaurante.model.*;
import restaurante.repository.AlimentoRepository;
import restaurante.repository.PedidoRepository;
import restaurante.util.ConsoleUI;
import restaurante.util.ReciboGenerator;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class PedidoService {
    private static PedidoService instancia;
    private PedidoRepository pedidoRepo;
    private AlimentoRepository alimentoRepo;
    private CozinhaService cozinhaService;

    private PedidoService() {
        this.pedidoRepo = PedidoRepository.getInstance();
        this.alimentoRepo = AlimentoRepository.getInstance();
        this.cozinhaService = CozinhaService.getInstance();
    }

    public static PedidoService getInstance() {
        if (instancia == null) instancia = new PedidoService();
        return instancia;
    }

    // ─── CRIAR PEDIDO ──────────────────────────────────────────────
    public Pedido criarPedido(Scanner scanner) {
        ConsoleUI.titulo("📋  NOVO PEDIDO");

        String cliente = ConsoleUI.lerString("Nome do cliente");
        if (cliente.isEmpty()) { ConsoleUI.erro("Nome do cliente é obrigatório."); return null; }

        String mesa = ConsoleUI.lerString("Mesa ou local (ex: Mesa 5, Balcão, Delivery)");
        if (mesa.isEmpty()) mesa = "Balcão";

        Pedido pedido = new Pedido(cliente, mesa);

        String obs = ConsoleUI.lerStringOpcional("Observação geral do pedido");
        if (!obs.isEmpty()) pedido.setObservacaoGeral(obs);

        pedidoRepo.salvar(pedido);

        ConsoleUI.sucesso("Pedido " + pedido.getNumeroPedido() + " criado para " + cliente + " - " + mesa);
        ConsoleUI.info("ID do pedido: " + pedido.getId());

        if (ConsoleUI.confirmar("Deseja adicionar itens agora?")) {
            adicionarItens(pedido, scanner);
        }

        return pedido;
    }

    // ─── ADICIONAR ITENS ───────────────────────────────────────────
    public void adicionarItens(Pedido pedido, Scanner scanner) {
        boolean continuar = true;

        while (continuar) {
            ConsoleUI.titulo("🍽️  ADICIONAR ITENS - Pedido " + pedido.getNumeroPedido());
            exibirCardapioResumido();
            ConsoleUI.linhaSimples();

            String idAlimento = ConsoleUI.lerString("ID do alimento (ou 'fim' para encerrar)");
            if (idAlimento.equalsIgnoreCase("fim")) break;

            Optional<Alimento> optAlimento = alimentoRepo.buscarPorId(idAlimento);
            if (optAlimento.isEmpty()) {
                ConsoleUI.erro("Alimento não encontrado: " + idAlimento);
                ConsoleUI.pausar();
                continue;
            }

            Alimento alimento = optAlimento.get();
            if (!alimento.isDisponivel()) {
                ConsoleUI.erro("Este item está indisponível no momento.");
                ConsoleUI.pausar();
                continue;
            }

            int qtd = ConsoleUI.lerInteiro("Quantidade", 1, 99);
            String obsItem = ConsoleUI.lerStringOpcional("Observação do item (sem cebola, bem passado, etc.)");

            ItemPedido item = new ItemPedido(alimento, qtd, obsItem);
            pedido.adicionarItem(item);
            ConsoleUI.sucesso(alimento.getNome() + " x" + qtd + " adicionado! Subtotal: R$ " + String.format("%.2f", item.getSubtotal()));

            continuar = ConsoleUI.confirmar("Adicionar mais itens?");
        }

        exibirPedido(pedido);
    }

    // ─── VISUALIZAR PEDIDO ─────────────────────────────────────────
    public void exibirPedido(Pedido pedido) {
        ConsoleUI.titulo("📄  DETALHES DO PEDIDO " + pedido.getNumeroPedido());

        System.out.printf("  %-12s %s%n", "ID:", pedido.getId());
        System.out.printf("  %-12s %s%n", "Cliente:", pedido.getNomeCliente());
        System.out.printf("  %-12s %s%n", "Mesa:", pedido.getMesa());
        System.out.printf("  %-12s %s%n", "Status:", pedido.getStatus().getDescricao());
        if (pedido.getObservacaoGeral() != null && !pedido.getObservacaoGeral().isEmpty())
            System.out.printf("  %-12s %s%n", "Obs. Geral:", pedido.getObservacaoGeral());
        if (pedido.getMensagemCozinha() != null)
            ConsoleUI.cozinha("Última mensagem: " + pedido.getMensagemCozinha());

        ConsoleUI.linhaSimples();
        System.out.printf("  %-25s %-6s %-12s%n", "ITEM", "QTD", "SUBTOTAL");
        ConsoleUI.linhaSimples();

        if (pedido.getItens().isEmpty()) {
            ConsoleUI.aviso("Nenhum item adicionado ainda.");
        } else {
            for (int i = 0; i < pedido.getItens().size(); i++) {
                ItemPedido item = pedido.getItens().get(i);
                System.out.printf("  [%d] %-21s x%-5d R$ %7.2f%n",
                        i + 1, item.getAlimento().getNome(), item.getQuantidade(), item.getSubtotal());
                if (item.getObservacao() != null && !item.getObservacao().isEmpty())
                    System.out.printf("       ↳ Obs: %s%n", item.getObservacao());
            }
            ConsoleUI.linhaSimples();
            System.out.printf("  %-32s R$ %7.2f%n", ConsoleUI.BOLD + "TOTAL:" + ConsoleUI.RESET, pedido.calcularTotal());
        }
        ConsoleUI.linhaSimples();
    }

    // ─── LISTAR PEDIDOS ────────────────────────────────────────────
    public void listarTodosPedidos() {
        ConsoleUI.titulo("📋  TODOS OS PEDIDOS");
        List<Pedido> todos = pedidoRepo.listarTodos();
        if (todos.isEmpty()) { ConsoleUI.info("Nenhum pedido cadastrado."); return; }

        System.out.printf("  %-7s %-10s %-20s %-8s %-30s %10s%n",
                "Número", "ID", "Cliente", "Mesa", "Status", "Total");
        ConsoleUI.linhaSimples();

        for (Pedido p : todos) {
            String pago = p.isPago() ? ConsoleUI.GREEN : ConsoleUI.RESET;
            System.out.printf(pago + "  %-7s %-10s %-20s %-8s %-30s R$ %7.2f" + ConsoleUI.RESET + "%n",
                    p.getNumeroPedido(), p.getId(), p.getNomeCliente(), p.getMesa(),
                    p.getStatus().getDescricao(), p.calcularTotal());
        }
        ConsoleUI.linhaSimples();
        System.out.printf("  Total de pedidos: %d | Faturamento: R$ %.2f%n",
                todos.size(), pedidoRepo.totalVendas());
    }

    public void listarPedidosAtivos() {
        ConsoleUI.titulo("🟢  PEDIDOS ATIVOS");
        List<Pedido> ativos = pedidoRepo.listarAtivos();
        if (ativos.isEmpty()) { ConsoleUI.info("Nenhum pedido ativo no momento."); return; }

        System.out.printf("  %-7s %-10s %-20s %-8s %-30s%n",
                "Número", "ID", "Cliente", "Mesa", "Status");
        ConsoleUI.linhaSimples();

        for (Pedido p : ativos) {
            System.out.printf("  %-7s %-10s %-20s %-8s %-30s%n",
                    p.getNumeroPedido(), p.getId(), p.getNomeCliente(), p.getMesa(),
                    p.getStatus().getDescricao());
        }
    }

    // ─── ATUALIZAR STATUS ──────────────────────────────────────────
    public void atualizarStatus(Scanner scanner) {
        ConsoleUI.titulo("🔄  ATUALIZAR STATUS");
        listarPedidosAtivos();
        System.out.println();

        String id = ConsoleUI.lerString("ID ou Número do pedido");
        Pedido pedido = buscarPedidoPorIdOuNumero(id);
        if (pedido == null) return;

        exibirPedido(pedido);
        ConsoleUI.subtitulo("SELECIONAR NOVO STATUS");

        StatusPedido[] statuses = StatusPedido.values();
        for (int i = 0; i < statuses.length; i++) {
            ConsoleUI.opcaoMenu(i + 1, statuses[i].getDescricao());
        }

        int opcao = ConsoleUI.lerInteiro("Status", 1, statuses.length);
        StatusPedido novoStatus = statuses[opcao - 1];

        // Ações especiais por status
        if (novoStatus == StatusPedido.ENVIADO_COZINHA) {
            try {
                pedido.atualizarStatus(StatusPedido.CONFIRMADO);
                cozinhaService.enviarParaCozinha(pedido);
                ConsoleUI.sucesso("Pedido enviado à cozinha!");
            } catch (Exception e) {
                ConsoleUI.erro(e.getMessage());
            }
        } else if (novoStatus == StatusPedido.EM_PREPARO) {
            try {
                cozinhaService.iniciarPreparo(pedido.getId());
                ConsoleUI.sucesso("Preparo iniciado!");
            } catch (Exception e) {
                ConsoleUI.erro(e.getMessage());
            }
        } else {
            pedido.atualizarStatus(novoStatus);
            ConsoleUI.sucesso("Status atualizado para: " + novoStatus.getDescricao());
        }
    }

    // ─── CONFIRMAR E ENVIAR PARA COZINHA ──────────────────────────
    public void confirmarEEnviarCozinha(Scanner scanner) {
        ConsoleUI.titulo("👨‍🍳  CONFIRMAR E ENVIAR PARA COZINHA");
        listarPedidosAtivos();

        String id = ConsoleUI.lerString("ID ou Número do pedido");
        Pedido pedido = buscarPedidoPorIdOuNumero(id);
        if (pedido == null) return;

        exibirPedido(pedido);

        if (pedido.getItens().isEmpty()) {
            ConsoleUI.erro("Não é possível enviar pedido sem itens.");
            return;
        }

        if (ConsoleUI.confirmar("Confirmar e enviar pedido " + pedido.getNumeroPedido() + " para a cozinha?")) {
            pedido.atualizarStatus(StatusPedido.CONFIRMADO);
            cozinhaService.enviarParaCozinha(pedido);
            ConsoleUI.sucesso("✅ Pedido " + pedido.getNumeroPedido() + " enviado para a cozinha!");
        }
    }

    // ─── REMOVER ITEM DO PEDIDO ────────────────────────────────────
    public void removerItemPedido(Scanner scanner) {
        ConsoleUI.titulo("🗑️  REMOVER ITEM DO PEDIDO");

        String id = ConsoleUI.lerString("ID ou Número do pedido");
        Pedido pedido = buscarPedidoPorIdOuNumero(id);
        if (pedido == null) return;

        exibirPedido(pedido);
        if (pedido.getItens().isEmpty()) { ConsoleUI.aviso("Sem itens para remover."); return; }

        int idx = ConsoleUI.lerInteiro("Número do item para remover", 1, pedido.getItens().size()) - 1;
        String nomeItem = pedido.getItens().get(idx).getAlimento().getNome();

        if (ConsoleUI.confirmar("Remover '" + nomeItem + "'?")) {
            pedido.removerItem(idx);
            ConsoleUI.sucesso("Item removido com sucesso.");
        }
    }

    // ─── PAGAMENTO ─────────────────────────────────────────────────
    public void processarPagamento(Scanner scanner) {
        ConsoleUI.titulo("💰  PROCESSAR PAGAMENTO");
        listarPedidosAtivos();

        String id = ConsoleUI.lerString("ID ou Número do pedido");
        Pedido pedido = buscarPedidoPorIdOuNumero(id);
        if (pedido == null) return;

        if (pedido.isPago()) { ConsoleUI.aviso("Este pedido já foi pago."); return; }
        if (pedido.getItens().isEmpty()) { ConsoleUI.erro("Pedido sem itens."); return; }

        exibirPedido(pedido);

        System.out.println();
        System.out.printf("  %s TOTAL A PAGAR: R$ %.2f %s%n",
                ConsoleUI.BOLD + ConsoleUI.GREEN, pedido.calcularTotal(), ConsoleUI.RESET);
        System.out.println();

        ConsoleUI.subtitulo("FORMA DE PAGAMENTO");
        FormaPagamento[] formas = FormaPagamento.values();
        for (int i = 0; i < formas.length; i++) {
            ConsoleUI.opcaoMenu(i + 1, formas[i].getDescricao());
        }

        int opcao = ConsoleUI.lerInteiro("Forma de pagamento", 1, formas.length);
        FormaPagamento forma = formas[opcao - 1];

        double valorPago = pedido.calcularTotal();
        if (forma == FormaPagamento.DINHEIRO) {
            valorPago = ConsoleUI.lerDouble("Valor recebido (R$)");
            if (valorPago < pedido.calcularTotal()) {
                ConsoleUI.erro("Valor insuficiente. Total: R$ " + String.format("%.2f", pedido.calcularTotal()));
                return;
            }
            double troco = pedido.calcularTroco(valorPago);
            if (troco > 0) {
                System.out.printf("%n  %sTROCO: R$ %.2f%s%n%n", ConsoleUI.YELLOW + ConsoleUI.BOLD, troco, ConsoleUI.RESET);
            }
        }

        pedido.registrarPagamento(forma, valorPago);
        ConsoleUI.sucesso("Pagamento processado com sucesso!");

        System.out.println(ConsoleUI.CYAN + ReciboGenerator.gerarRecibo(pedido) + ConsoleUI.RESET);
    }

    // ─── GERAR RECIBO ──────────────────────────────────────────────
    public void gerarRecibo(Scanner scanner) {
        ConsoleUI.titulo("🧾  GERAR RECIBO");

        String id = ConsoleUI.lerString("ID ou Número do pedido");
        Pedido pedido = buscarPedidoPorIdOuNumero(id);
        if (pedido == null) return;

        boolean historico = ConsoleUI.confirmar("Incluir histórico completo?");

        System.out.println(ConsoleUI.CYAN);
        if (historico) {
            System.out.println(ReciboGenerator.gerarReciboHistorico(pedido));
        } else {
            System.out.println(ReciboGenerator.gerarRecibo(pedido));
        }
        System.out.println(ConsoleUI.RESET);
    }

    // ─── CARDÁPIO ──────────────────────────────────────────────────
    private void exibirCardapioResumido() {
        List<String> categorias = alimentoRepo.listarCategorias();
        for (String cat : categorias) {
            System.out.println(ConsoleUI.YELLOW + "  ── " + cat + " ──" + ConsoleUI.RESET);
            alimentoRepo.buscarPorCategoria(cat).stream()
                    .filter(Alimento::isDisponivel)
                    .forEach(a -> System.out.printf("    [%s] %-25s R$ %.2f%n",
                            a.getId(), a.getNome(), a.getPreco()));
        }
    }

    // ─── HELPERS ───────────────────────────────────────────────────
    private Pedido buscarPedidoPorIdOuNumero(String input) {
        input = input.toUpperCase();
        Optional<Pedido> pedido = pedidoRepo.buscarPorId(input);
        if (pedido.isEmpty()) pedido = pedidoRepo.buscarPorNumero(input);
        if (pedido.isEmpty()) {
            ConsoleUI.erro("Pedido não encontrado: " + input);
            return null;
        }
        return pedido.get();
    }

    public void exibirHistorico(Scanner scanner) {
        ConsoleUI.titulo("📜  HISTÓRICO DO PEDIDO");
        String id = ConsoleUI.lerString("ID ou Número do pedido");
        Pedido pedido = buscarPedidoPorIdOuNumero(id);
        if (pedido == null) return;

        System.out.printf("  Pedido %s | %s | Mesa %s%n%n",
                pedido.getNumeroPedido(), pedido.getNomeCliente(), pedido.getMesa());
        ConsoleUI.linhaSimples();
        pedido.getHistorico().forEach(h -> System.out.println("  " + h));
        ConsoleUI.linhaSimples();
    }
}
