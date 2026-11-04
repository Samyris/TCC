import java.util.*;

public class SistemaRestaurante {
    private Map<String, Produto> menu = new HashMap<>();
    private List<Pedido> pedidos = new ArrayList<>();
    private int contadorId = 1;

    // Cadastro de Alimentos
    public void cadastrarProduto(String nome, double preco) {
        menu.put(nome, new Produto(nome, preco));
    }

    // Criação de Pedido
    public Pedido abrirPedido() {
        Pedido novo = new Pedido(contadorId++);
        pedidos.add(novo);
        return novo;
    }

    // Integração com a Cozinha
    public void enviarParaCozinha(int idPedido) {
        buscarPedido(idPedido).ifPresent(p -> {
            p.setStatus(StatusPedido.EM_PREPARO);
            System.out.println("[COZINHA] Pedido #" + idPedido + " iniciado.");
        });
    }

    public void notificarPronto(int idPedido) {
        buscarPedido(idPedido).ifPresent(p -> {
            p.setStatus(StatusPedido.PRONTO);
            System.out.println("[SALAO] Pedido #" + idPedido + " está pronto para entrega!");
        });
    }

    // Pagamento e Recibo
    public void gerarRecibo(int idPedido) {
        buscarPedido(idPedido).ifPresent(p -> {
            System.out.println("\n--- RECIBO FISCAL ---");
            System.out.println("Pedido ID: " + p.getId());
            p.getItens().forEach(System.out::println);
            System.out.printf("TOTAL: R$ %.2f\n", p.calcularTotal());
            p.setStatus(StatusPedido.PAGO);
            System.out.println("---------------------\n");
        });
    }

    private Optional<Pedido> buscarPedido(int id) {
        return pedidos.stream().filter(p -> p.getId() == id).findFirst();
    }

    public Produto getProdutoMenu(String nome) {
        return menu.get(nome);
    }
}