import java.util.LinkedList;
import java.util.Queue;
import java.util.List;
import java.util.ArrayList;

public class Cozinha {
    private Queue<Pedido> filaPedidos;
    private List<Pedido> pedidosEmPreparo;

    public Cozinha() {
        this.filaPedidos = new LinkedList<>();
        this.pedidosEmPreparo = new ArrayList<>();
    }

    public void receberPedido(Pedido pedido) {
        filaPedidos.offer(pedido);
        pedido.setStatus(StatusPedido.ENVIADO_PARA_COZINHA);
        System.out.println("\n  🔔 [COZINHA] Pedido #" + String.format("%03d", pedido.getId())
                + " recebido! Cliente: " + pedido.getNomeCliente()
                + " - Mesa " + pedido.getNumeraMesa());
        exibirItensCozinha(pedido);
    }

    public void iniciarPreparo(int idPedido) {
        Pedido pedido = filaPedidos.stream()
                .filter(p -> p.getId() == idPedido)
                .findFirst()
                .orElse(null);

        if (pedido == null) {
            System.out.println("  ⚠️  Pedido #" + String.format("%03d", idPedido) + " não encontrado na fila.");
            return;
        }

        filaPedidos.remove(pedido);
        pedidosEmPreparo.add(pedido);
        pedido.setStatus(StatusPedido.EM_PREPARO);
        System.out.println("\n  🍳 [COZINHA] Pedido #" + String.format("%03d", idPedido)
                + " em preparo! Chef iniciou a preparação.");
    }

    public void finalizarPreparo(int idPedido) {
        Pedido pedido = pedidosEmPreparo.stream()
                .filter(p -> p.getId() == idPedido)
                .findFirst()
                .orElse(null);

        if (pedido == null) {
            System.out.println("  ⚠️  Pedido #" + String.format("%03d", idPedido) + " não está em preparo.");
            return;
        }

        pedido.setStatus(StatusPedido.PRONTO);
        pedidosEmPreparo.remove(pedido);
        System.out.println("\n  ✅ [COZINHA] Pedido #" + String.format("%03d", idPedido)
                + " PRONTO! Pode ser retirado.");
    }

    public void exibirFilaCozinha() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("           🍽️  PAINEL DA COZINHA  🍽️");
        System.out.println("=".repeat(60));

        System.out.println("\n  📥 FILA DE ESPERA (" + filaPedidos.size() + " pedido(s)):");
        if (filaPedidos.isEmpty()) {
            System.out.println("     (Nenhum pedido aguardando)");
        } else {
            filaPedidos.forEach(p -> {
                System.out.println("\n     Pedido #" + String.format("%03d", p.getId())
                        + " - Mesa " + p.getNumeraMesa()
                        + " - " + p.getNomeCliente());
                exibirItensCozinha(p);
            });
        }

        System.out.println("\n  🍳 EM PREPARO (" + pedidosEmPreparo.size() + " pedido(s)):");
        if (pedidosEmPreparo.isEmpty()) {
            System.out.println("     (Nenhum pedido em preparo)");
        } else {
            pedidosEmPreparo.forEach(p -> {
                System.out.println("\n     Pedido #" + String.format("%03d", p.getId())
                        + " - Mesa " + p.getNumeraMesa()
                        + " - " + p.getNomeCliente());
                exibirItensCozinha(p);
            });
        }

        System.out.println("=".repeat(60));
    }

    private void exibirItensCozinha(Pedido pedido) {
        pedido.getItens().forEach(item -> {
            System.out.println("       • " + item.getQuantidade() + "x " + item.getAlimento().getNome()
                    + (item.getObservacao() != null && !item.getObservacao().isBlank()
                    ? " [" + item.getObservacao() + "]" : ""));
        });
    }

    public Queue<Pedido> getFilaPedidos() { return filaPedidos; }
    public List<Pedido> getPedidosEmPreparo() { return pedidosEmPreparo; }
}
