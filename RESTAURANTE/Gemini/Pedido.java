
import java.util.ArrayList;
import java.util.List;

class Pedido {
    private static int contadorId = 1;
    private int id;
    private List<ItemCardapio> itens;
    private StatusPedido status;

    public Pedido() {
        this.id = contadorId++;
        this.itens = new ArrayList<>();
        this.status = StatusPedido.RECEBIDO;
    }

    public void adicionarItem(ItemCardapio item) {
        this.itens.add(item);
    }

    public double calcularTotal() {
        return itens.stream().mapToDouble(ItemCardapio::getPreco).sum();
    }

    public void atualizarStatus(StatusPedido novoStatus) {
        this.status = novoStatus;
        System.out.println("[SISTEMA] Pedido #" + id + " alterado para: " + novoStatus);
    }

    public int getId() { return id; }
    public StatusPedido getStatus() { return status; }
    public List<ItemCardapio> getItens() { return itens; }

    public void gerarRecibo() {
        System.out.println("\n--- RECIBO DE PAGAMENTO ---");
        System.out.println("Pedido ID: " + id);
        for (ItemCardapio item : itens) {
            System.out.println("- " + item.getNome() + ": R$ " + item.getPreco());
        }
        System.out.printf("TOTAL: R$ %.2f\n", calcularTotal());
        System.out.println("---------------------------\n");
    }
}