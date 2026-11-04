package restaurante.repository;

import restaurante.model.Pedido;
import restaurante.model.StatusPedido;

import java.util.*;
import java.util.stream.Collectors;

public class PedidoRepository {
    private static PedidoRepository instancia;
    private Map<String, Pedido> pedidos;

    private PedidoRepository() {
        pedidos = new LinkedHashMap<>();
    }

    public static PedidoRepository getInstance() {
        if (instancia == null) instancia = new PedidoRepository();
        return instancia;
    }

    public void salvar(Pedido pedido) {
        pedidos.put(pedido.getId(), pedido);
    }

    public Optional<Pedido> buscarPorId(String id) {
        return Optional.ofNullable(pedidos.get(id.toUpperCase()));
    }

    public Optional<Pedido> buscarPorNumero(String numero) {
        return pedidos.values().stream()
                .filter(p -> p.getNumeroPedido().equalsIgnoreCase(numero))
                .findFirst();
    }

    public List<Pedido> listarTodos() {
        return new ArrayList<>(pedidos.values());
    }

    public List<Pedido> listarPorStatus(StatusPedido status) {
        return pedidos.values().stream()
                .filter(p -> p.getStatus() == status)
                .collect(Collectors.toList());
    }

    public List<Pedido> listarAtivos() {
        return pedidos.values().stream()
                .filter(p -> p.getStatus() != StatusPedido.CANCELADO && p.getStatus() != StatusPedido.PAGO)
                .collect(Collectors.toList());
    }

    public List<Pedido> listarNaCozinha() {
        return pedidos.values().stream()
                .filter(p -> p.getStatus() == StatusPedido.ENVIADO_COZINHA || p.getStatus() == StatusPedido.EM_PREPARO)
                .collect(Collectors.toList());
    }

    public boolean remover(String id) {
        return pedidos.remove(id.toUpperCase()) != null;
    }

    public int totalPedidos() {
        return pedidos.size();
    }

    public double totalVendas() {
        return pedidos.values().stream()
                .filter(Pedido::isPago)
                .mapToDouble(Pedido::calcularTotal)
                .sum();
    }
}
