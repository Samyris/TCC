import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private int id;
    private List<ItemMenu> itens = new ArrayList<>();
    private StatusPedido status;

    public Pedido(int id) {
        this.id = id;
        this.status = StatusPedido.RECEBIDO;
    }

    public void adicionarItem(ItemMenu item) { itens.add(item); }

    public double calcularTotal() {
        return itens.stream().mapToDouble(ItemMenu::getPreco).sum();
    }

    // Getters e Setters
    public int getId() { return id; }
    public StatusPedido getStatus() { return status; }
    public void setStatus(StatusPedido status) { this.status = status; }
    public List<ItemMenu> getItens() { return itens; }
}