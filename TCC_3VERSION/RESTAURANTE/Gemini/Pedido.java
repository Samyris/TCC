import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private static int contadorId = 1;
    private int id;
    private List<Produto> itens;
    private String status; // RECEBIDO, EM_PREPARO, PRONTO, PAGO

    public Pedido() {
        this.id = contadorId++;
        this.itens = new ArrayList<>();
        this.status = "RECEBIDO";
    }

    public void adicionarItem(Produto p) {
        itens.add(p);
    }

    public double calcularTotal() {
        return itens.stream().mapToDouble(Produto::getPreco).sum();
    }

    public void setStatus(String status) {
        this.status = status;
        System.out.println("[SISTEMA] Pedido #" + id + " alterado para: " + status);
    }

    public int getId() { return id; }
    public String getStatus() { return status; }
    public List<Produto> getItens() { return itens; }

    public void gerarRecibo() {
        System.out.println("\n--- RECIBO DE PAGAMENTO ---");
        System.out.println("Pedido ID: " + id);
        for (Produto p : itens) {
            System.out.println("- " + p.getNome() + ": R$ " + p.getPreco());
        }
        System.out.println("TOTAL: R$ " + calcularTotal());
        System.out.println("Status Final: PAGO");
        System.out.println("---------------------------\n");
    }
}