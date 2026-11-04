package restaurante.service;

import restaurante.model.Pedido;
import restaurante.model.StatusPedido;
import restaurante.repository.PedidoRepository;
import restaurante.util.ConsoleUI;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class CozinhaService {
    private static CozinhaService instancia;
    private PedidoRepository pedidoRepo;

    private CozinhaService() {
        this.pedidoRepo = PedidoRepository.getInstance();
    }

    public static CozinhaService getInstance() {
        if (instancia == null) instancia = new CozinhaService();
        return instancia;
    }

    public void enviarParaCozinha(Pedido pedido) {
        if (pedido.getItens().isEmpty()) {
            throw new IllegalStateException("Pedido sem itens não pode ser enviado à cozinha");
        }
        if (pedido.getStatus() != StatusPedido.CONFIRMADO) {
            throw new IllegalStateException("O pedido deve estar CONFIRMADO para ser enviado à cozinha");
        }
        pedido.atualizarStatus(StatusPedido.ENVIADO_COZINHA);
        ConsoleUI.cozinha("Novo pedido recebido: " + pedido.getNumeroPedido() + " - Mesa " + pedido.getMesa());
    }

    public void iniciarPreparo(String pedidoId) {
        Pedido pedido = buscarPedido(pedidoId);
        if (pedido.getStatus() != StatusPedido.ENVIADO_COZINHA) {
            throw new IllegalStateException("Pedido não está na fila da cozinha");
        }
        pedido.atualizarStatus(StatusPedido.EM_PREPARO);
        pedido.adicionarMensagemCozinha("Iniciando preparo do pedido " + pedido.getNumeroPedido());
        ConsoleUI.cozinha("Iniciando preparo: " + pedido.getNumeroPedido());
    }

    public void marcarPronto(String pedidoId, String mensagem) {
        Pedido pedido = buscarPedido(pedidoId);
        if (pedido.getStatus() != StatusPedido.EM_PREPARO) {
            throw new IllegalStateException("Pedido não está em preparo");
        }
        pedido.atualizarStatus(StatusPedido.PRONTO);
        String msg = (mensagem != null && !mensagem.isEmpty()) ? mensagem : "Pedido pronto para entrega!";
        pedido.adicionarMensagemCozinha(msg);
        ConsoleUI.cozinha("✅ PRONTO: " + pedido.getNumeroPedido() + " - Mesa " + pedido.getMesa());
    }

    public void enviarMensagem(String pedidoId, String mensagem) {
        Pedido pedido = buscarPedido(pedidoId);
        pedido.adicionarMensagemCozinha(mensagem);
    }

    public List<Pedido> getPedidosNaCozinha() {
        return pedidoRepo.listarNaCozinha();
    }

    public void exibirFilaCozinha() {
        List<Pedido> fila = getPedidosNaCozinha();
        ConsoleUI.titulo("👨‍🍳  PAINEL DA COZINHA");

        if (fila.isEmpty()) {
            ConsoleUI.info("Nenhum pedido na fila da cozinha no momento.");
            return;
        }

        System.out.printf("  %-7s %-10s %-20s %-8s %-32s%n",
                "Número", "ID", "Cliente", "Mesa", "Status");
        ConsoleUI.linhaSimples();

        for (Pedido p : fila) {
            System.out.printf("  %-7s %-10s %-20s %-8s %-32s%n",
                    p.getNumeroPedido(), p.getId(), p.getNomeCliente(), p.getMesa(),
                    p.getStatus().getDescricao());

            System.out.println("  Itens:");
            p.getItens().forEach(item ->
                    System.out.println("    • " + item.getAlimento().getNome() + " x" + item.getQuantidade() +
                            (item.getObservacao() != null && !item.getObservacao().isEmpty()
                                    ? " [" + item.getObservacao() + "]" : "")));

            if (p.getObservacaoGeral() != null && !p.getObservacaoGeral().isEmpty()) {
                System.out.println("  ⚠ Obs Geral: " + p.getObservacaoGeral());
            }
            ConsoleUI.linhaSimples();
        }
    }

    public void menuCozinha(Scanner scanner) {
        boolean continuar = true;
        while (continuar) {
            ConsoleUI.cabecalhoSistema();
            exibirFilaCozinha();

            ConsoleUI.subtitulo("AÇÕES DA COZINHA");
            ConsoleUI.opcaoMenu(1, "Iniciar preparo de pedido");
            ConsoleUI.opcaoMenu(2, "Marcar pedido como PRONTO");
            ConsoleUI.opcaoMenu(3, "Enviar mensagem sobre pedido");
            ConsoleUI.opcaoMenu(0, "Voltar ao menu principal");
            System.out.println();

            int opcao = lerOpcao(scanner, 0, 3);
            switch (opcao) {
                case 1 -> acaoIniciarPreparo(scanner);
                case 2 -> acaoMarcarPronto(scanner);
                case 3 -> acaoEnviarMensagem(scanner);
                case 0 -> continuar = false;
            }
        }
    }

    private void acaoIniciarPreparo(Scanner scanner) {
        ConsoleUI.subtitulo("INICIAR PREPARO");
        System.out.print("  → ID ou Número do pedido: ");
        String id = scanner.nextLine().trim().toUpperCase();
        try {
            iniciarPreparo(id);
            ConsoleUI.sucesso("Preparo iniciado com sucesso!");
        } catch (Exception e) {
            // tenta por número
            try {
                Optional<Pedido> p = pedidoRepo.buscarPorNumero(id);
                if (p.isPresent()) {
                    iniciarPreparo(p.get().getId());
                    ConsoleUI.sucesso("Preparo iniciado com sucesso!");
                } else {
                    ConsoleUI.erro(e.getMessage());
                }
            } catch (Exception ex) {
                ConsoleUI.erro(ex.getMessage());
            }
        }
        ConsoleUI.pausar();
    }

    private void acaoMarcarPronto(Scanner scanner) {
        ConsoleUI.subtitulo("MARCAR COMO PRONTO");
        System.out.print("  → ID ou Número do pedido: ");
        String id = scanner.nextLine().trim().toUpperCase();
        System.out.print("  → Mensagem para o cliente (opcional): ");
        String msg = scanner.nextLine().trim();
        try {
            marcarPronto(id, msg);
            ConsoleUI.sucesso("Pedido marcado como PRONTO! Atendimento notificado.");
        } catch (Exception e) {
            Optional<Pedido> p = pedidoRepo.buscarPorNumero(id);
            if (p.isPresent()) {
                try {
                    marcarPronto(p.get().getId(), msg);
                    ConsoleUI.sucesso("Pedido marcado como PRONTO!");
                } catch (Exception ex) { ConsoleUI.erro(ex.getMessage()); }
            } else {
                ConsoleUI.erro(e.getMessage());
            }
        }
        ConsoleUI.pausar();
    }

    private void acaoEnviarMensagem(Scanner scanner) {
        ConsoleUI.subtitulo("ENVIAR MENSAGEM");
        System.out.print("  → ID ou Número do pedido: ");
        String id = scanner.nextLine().trim().toUpperCase();
        System.out.print("  → Mensagem: ");
        String msg = scanner.nextLine().trim();
        try {
            enviarMensagem(id, msg);
            ConsoleUI.sucesso("Mensagem registrada no pedido.");
        } catch (Exception e) {
            ConsoleUI.erro(e.getMessage());
        }
        ConsoleUI.pausar();
    }

    private Pedido buscarPedido(String id) {
        return pedidoRepo.buscarPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("Pedido não encontrado: " + id));
    }

    private int lerOpcao(Scanner scanner, int min, int max) {
        while (true) {
            System.out.print(ConsoleUI.BOLD + "  → Opção [" + min + "-" + max + "]: " + ConsoleUI.RESET);
            try {
                int val = Integer.parseInt(scanner.nextLine().trim());
                if (val >= min && val <= max) return val;
            } catch (NumberFormatException ignored) {}
            ConsoleUI.erro("Opção inválida");
        }
    }
}
