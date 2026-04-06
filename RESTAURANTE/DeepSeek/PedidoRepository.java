import java.util.*;
import java.util.stream.Collectors;

public class PedidoRepository {
    private Map<Integer, Pedido> pedidos;
    
    public PedidoRepository() {
        this.pedidos = new HashMap<>();
    }
    
    public void salvar(Pedido pedido) {
        pedidos.put(pedido.getId(), pedido);
    }
    
    public Pedido buscarPorId(int id) {
        return pedidos.get(id);
    }
    
    public List<Pedido> listarTodos() {
        return new ArrayList<>(pedidos.values());
    }
    
    public List<Pedido> buscarPorStatus(StatusPedido status) {
        return pedidos.values().stream()
                .filter(p -> p.getStatus() == status)
                .collect(Collectors.toList());
    }
    
    public void atualizarStatus(int id, StatusPedido status) {
        Pedido pedido = pedidos.get(id);
        if (pedido != null) {
            pedido.setStatus(status);
        }
    }
    
    public void remover(int id) {
        pedidos.remove(id);
    }
}