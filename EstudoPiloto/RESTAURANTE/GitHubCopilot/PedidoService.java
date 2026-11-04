import java.util.ArrayList;
import java.util.List;

public class PedidoService {
    private List<Pedido> pedidos = new ArrayList<>();

    public Pedido criarPedido(int id) {
        Pedido p = new Pedido(id);
        pedidos.add(p);
        return p;
    }

    public void listarPedidos() {
        pedidos.forEach(System.out::println);
    }
}
