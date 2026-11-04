import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Restaurante {
    private List<Pedido> pedidos = new ArrayList<>();
    private List<Alimento> cardapio = new ArrayList<>();
    private Cozinha cozinha = new Cozinha();

    // --- Alimentos ---
    public void cadastrarAlimento(String nome, double preco) {
        cardapio.add(new Alimento(nome, preco));
        System.out.println("Alimento cadastrado com sucesso.");
    }

    public void listarCardapio() {
        if (cardapio.isEmpty()) { System.out.println("Cardápio vazio."); return; }
        cardapio.forEach(System.out::println);
    }

    public Optional<Alimento> buscarAlimento(int id) {
        return cardapio.stream().filter(a -> a.getId() == id).findFirst();
    }

    // --- Pedidos ---
    public Pedido criarPedido(String cliente) {
        Pedido p = new Pedido(cliente);
        pedidos.add(p);
        System.out.println("Pedido #" + p.getId() + " criado para " + cliente);
        return p;
    }

    public void listarPedidos() {
        if (pedidos.isEmpty()) { System.out.println("Nenhum pedido."); return; }
        pedidos.forEach(p -> System.out.println(p + "\n"));
    }

    public Optional<Pedido> buscarPedido(int id) {
        return pedidos.stream().filter(p -> p.getId() == id).findFirst();
    }

    public void cancelarPedido(int id) {
        buscarPedido(id).ifPresentOrElse(p -> {
            p.setStatus(Pedido.Status.CANCELADO);
            System.out.println("Pedido #" + id + " cancelado.");
        }, () -> System.out.println("Pedido não encontrado."));
    }

    // --- Cozinha ---
    public void enviarParaCozinha(int id) {
        buscarPedido(id).ifPresentOrElse(cozinha::enviarPedido,
                () -> System.out.println("Pedido não encontrado."));
    }

    public void marcarPronto(int id) {
        buscarPedido(id).ifPresentOrElse(cozinha::marcarPronto,
                () -> System.out.println("Pedido não encontrado."));
    }

    // --- Pagamento ---
    public void pagar(int id) {
        buscarPedido(id).ifPresentOrElse(
                p -> System.out.println(Pagamento.gerarRecibo(p)),
                () -> System.out.println("Pedido não encontrado."));
    }
}
