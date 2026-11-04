import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class GerenciadorPedidos {
    private List<Pedido> pedidos;
    private Cozinha cozinha;
    private Cardapio cardapio;

    public GerenciadorPedidos(Cozinha cozinha, Cardapio cardapio) {
        this.pedidos = new ArrayList<>();
        this.cozinha = cozinha;
        this.cardapio = cardapio;
    }

    public Pedido criarPedido(String nomeCliente, int mesa, String observacao) {
        Pedido pedido = new Pedido(nomeCliente, mesa, observacao);
        pedidos.add(pedido);
        System.out.println("\n  ✔ Pedido #" + String.format("%03d", pedido.getId())
                + " criado para " + nomeCliente + " (Mesa " + mesa + ")");
        return pedido;
    }

    public boolean adicionarItem(int idPedido, int idAlimento, int quantidade, String observacao) {
        Optional<Pedido> pedidoOpt = buscarPorId(idPedido);
        Optional<Alimento> alimentoOpt = cardapio.buscarPorId(idAlimento);

        if (pedidoOpt.isEmpty()) {
            System.out.println("  ⚠️  Pedido #" + idPedido + " não encontrado.");
            return false;
        }
        if (alimentoOpt.isEmpty()) {
            System.out.println("  ⚠️  Alimento ID " + idAlimento + " não encontrado.");
            return false;
        }
        if (!alimentoOpt.get().isDisponivel()) {
            System.out.println("  ⚠️  " + alimentoOpt.get().getNome() + " está indisponível no momento.");
            return false;
        }

        Pedido pedido = pedidoOpt.get();
        if (pedido.getStatus() != StatusPedido.AGUARDANDO_CONFIRMACAO) {
            System.out.println("  ⚠️  Pedido já foi enviado para a cozinha. Não é possível adicionar itens.");
            return false;
        }

        pedido.adicionarItem(new ItemPedido(alimentoOpt.get(), quantidade, observacao));
        System.out.println("  ✔ Adicionado: " + quantidade + "x " + alimentoOpt.get().getNome()
                + " ao Pedido #" + String.format("%03d", idPedido));
        return true;
    }

    public void enviarParaCozinha(int idPedido) {
        Optional<Pedido> pedidoOpt = buscarPorId(idPedido);
        if (pedidoOpt.isEmpty()) {
            System.out.println("  ⚠️  Pedido não encontrado.");
            return;
        }
        Pedido pedido = pedidoOpt.get();
        if (pedido.getItens().isEmpty()) {
            System.out.println("  ⚠️  Pedido #" + String.format("%03d", idPedido) + " não possui itens.");
            return;
        }
        if (pedido.getStatus() != StatusPedido.AGUARDANDO_CONFIRMACAO) {
            System.out.println("  ⚠️  Pedido já foi enviado ou está em outro status.");
            return;
        }
        cozinha.receberPedido(pedido);
    }

    public void atualizarStatus(int idPedido, StatusPedido novoStatus) {
        Optional<Pedido> pedidoOpt = buscarPorId(idPedido);
        if (pedidoOpt.isEmpty()) {
            System.out.println("  ⚠️  Pedido não encontrado.");
            return;
        }
        Pedido pedido = pedidoOpt.get();
        StatusPedido anterior = pedido.getStatus();
        pedido.setStatus(novoStatus);
        System.out.println("  ✔ Pedido #" + String.format("%03d", idPedido)
                + ": " + anterior + " → " + novoStatus);
    }

    public boolean registrarPagamento(int idPedido, String formaPagamento) {
        Optional<Pedido> pedidoOpt = buscarPorId(idPedido);
        if (pedidoOpt.isEmpty()) {
            System.out.println("  ⚠️  Pedido não encontrado.");
            return false;
        }
        Pedido pedido = pedidoOpt.get();
        if (pedido.isPago()) {
            System.out.println("  ⚠️  Pedido já foi pago.");
            return false;
        }
        pedido.registrarPagamento(formaPagamento);
        pedido.setStatus(StatusPedido.ENTREGUE);
        System.out.println("  ✔ Pagamento registrado! Forma: " + formaPagamento
                + " | Total: R$ " + String.format("%.2f", pedido.calcularTotal()));
        return true;
    }

    public Optional<Pedido> buscarPorId(int id) {
        return pedidos.stream().filter(p -> p.getId() == id).findFirst();
    }

    public List<Pedido> listarTodos() {
        return new ArrayList<>(pedidos);
    }

    public List<Pedido> listarPorStatus(StatusPedido status) {
        return pedidos.stream()
                .filter(p -> p.getStatus() == status)
                .collect(Collectors.toList());
    }

    public void exibirTodos() {
        System.out.println("\n" + "=".repeat(100));
        System.out.println("                              📋  TODOS OS PEDIDOS  📋");
        System.out.println("=".repeat(100));
        if (pedidos.isEmpty()) {
            System.out.println("  Nenhum pedido registrado.");
        } else {
            pedidos.forEach(p -> System.out.println("  " + p.resumo()));
        }
        System.out.println("=".repeat(100));
    }

    public void exibirDetalhesPedido(int idPedido) {
        Optional<Pedido> pedidoOpt = buscarPorId(idPedido);
        if (pedidoOpt.isEmpty()) {
            System.out.println("  ⚠️  Pedido não encontrado.");
            return;
        }
        Pedido pedido = pedidoOpt.get();
        System.out.println("\n" + "=".repeat(60));
        System.out.printf("  Pedido #%03d | Mesa: %d | Cliente: %s%n",
                pedido.getId(), pedido.getNumeraMesa(), pedido.getNomeCliente());
        System.out.println("  Status: " + pedido.getStatus());
        System.out.println("-".repeat(60));
        System.out.printf("  %-25s %5s  %10s%n", "ITEM", "QTD", "SUBTOTAL");
        System.out.println("-".repeat(60));
        pedido.getItens().forEach(System.out::println);
        System.out.println("-".repeat(60));
        System.out.printf("  %-32s R$ %.2f%n", "TOTAL:", pedido.calcularTotal());
        System.out.println("  Pagamento: " + (pedido.isPago() ? "✓ PAGO (" + pedido.getFormaPagamento() + ")" : "✗ Pendente"));
        System.out.println("=".repeat(60));
    }
}
