import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private int id;
    private List<Alimento> itens;
    private String status;

    public Pedido(int id) {
        this.id = id;
        this.itens = new ArrayList<>();
        this.status = "Criado";
    }

    public void adicionarItem(Alimento alimento) {
        itens.add(alimento);
    }

    public double calcularTotal() {
        return itens.stream().mapToDouble(Alimento::getPreco).sum();
    }

    public void atualizarStatus(String novoStatus) {
        this.status = novoStatus;
    }

    @Override
    public String toString() {
        return "Pedido [id=" + id + ", status=" + status + ", total=" + calcularTotal() + "]";
    }
}
