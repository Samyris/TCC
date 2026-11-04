import java.util.ArrayList;
import java.util.List;

enum StatusPedido {
    RECEBIDO, EM_PREPARO, PRONTO, ENTREGUE, PAGO
}

public class Pedido {
    private int id;
    private List<ItemPedido> itens = new ArrayList<>();
    private StatusPedido status;

    public Pedido(int id) {
        this.id = id;
        this.status = StatusPedido.RECEBIDO;
    }

    public void adicionarItem(Produto p, int qtd) {
        itens.add(new ItemPedido(p, qtd));
    }

    public double calcularTotal() {
        return itens.stream().mapToDouble(ItemPedido::getSubtotal).sum();
    }

    // Getters e Setters
    public int getId() { return id; }
    public StatusPedido getStatus() { return status; }
    public void setStatus(StatusPedido status) { this.status = status; }
    public List<ItemPedido> getItens() { return itens; }
}