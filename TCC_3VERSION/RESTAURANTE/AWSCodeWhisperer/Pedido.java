import java.util.ArrayList;
import java.util.List;

public class Pedido {
    public enum Status { AGUARDANDO, NA_COZINHA, PRONTO, PAGO, CANCELADO }

    private static int contador = 1;
    private int id;
    private String cliente;
    private List<ItemPedido> itens = new ArrayList<>();
    private Status status = Status.AGUARDANDO;

    public Pedido(String cliente) {
        this.id = contador++;
        this.cliente = cliente;
    }

    public void adicionarItem(ItemPedido item) { itens.add(item); }

    public double getTotal() {
        return itens.stream().mapToDouble(ItemPedido::getSubtotal).sum();
    }

    public int getId() { return id; }
    public String getCliente() { return cliente; }
    public List<ItemPedido> getItens() { return itens; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("Pedido #%d | Cliente: %s | Status: %s\n", id, cliente, status));
        itens.forEach(i -> sb.append(i).append("\n"));
        sb.append(String.format("  Total: R$ %.2f", getTotal()));
        return sb.toString();
    }
}
