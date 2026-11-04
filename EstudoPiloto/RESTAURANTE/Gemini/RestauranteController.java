
import java.util.ArrayList;
import java.util.List;

class RestauranteController {
    private List<ItemCardapio> cardapio = new ArrayList<>();
    private List<Pedido> pedidos = new ArrayList<>();

    public void cadastrarProduto(String nome, double preco) {
        cardapio.add(new ItemCardapio(nome, preco));
    }

    public void exibirCardapio() {
        System.out.println("\n--- CARDÁPIO ---");
        for (int i = 0; i < cardapio.size(); i++) {
            System.out.println(i + ". " + cardapio.get(i));
        }
    }

    public Pedido criarPedido(List<Integer> indicesItens) {
        Pedido novoPedido = new Pedido();
        for (int index : indicesItens) {
            if (index >= 0 && index < cardapio.size()) {
                novoPedido.adicionarItem(cardapio.get(index));
            }
        }
        pedidos.add(novoPedido);
        enviarParaCozinha(novoPedido);
        return novoPedido;
    }

    private void enviarParaCozinha(Pedido p) {
        System.out.println("[COZINHA] Pedido #" + p.getId() + " recebido na fila de produção.");
        p.atualizarStatus(StatusPedido.EM_PREPARO);
    }

    public void finalizarPreparo(int idPedido) {
        for (Pedido p : pedidos) {
            if (p.getId() == idPedido) {
                p.atualizarStatus(StatusPedido.PRONTO);
                return;
            }
        }
    }

    public void processarPagamento(int idPedido) {
        for (Pedido p : pedidos) {
            if (p.getId() == idPedido) {
                p.gerarRecibo();
                p.atualizarStatus(StatusPedido.PAGO);
                return;
            }
        }
    }

    public void listarPedidos() {
        System.out.println("\n--- LISTA DE PEDIDOS ATIVOS ---");
        for (Pedido p : pedidos) {
            System.out.println("ID: " + p.getId() + " | Status: " + p.getStatus() + " | Total: R$" + p.calcularTotal());
        }
    }
}