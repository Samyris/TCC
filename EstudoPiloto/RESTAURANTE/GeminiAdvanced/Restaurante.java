import java.util.HashMap;
import java.util.Map;

public class Restaurante {
    private Map<Integer, Pedido> pedidos = new HashMap<>();
    private Map<String, ItemMenu> cardapio = new HashMap<>();
    private int contadorId = 1;

    // Cadastro de Alimentos
    public void cadastrarAlimento(String nome, double valor) {
        cardapio.put(nome.toLowerCase(), new ItemMenu(nome, valor));
    }

    // Criar Pedido
    public int abrirPedido() {
        Pedido p = new Pedido(contadorId++);
        pedidos.put(p.getId(), p);
        return p.getId();
    }

    public void adicionarAoPedido(int id, String nomeItem) {
        ItemMenu item = cardapio.get(nomeItem.toLowerCase());
        if (item != null && pedidos.containsKey(id)) {
            pedidos.get(id).adicionarItem(item);
        }
    }

    // --- Integração Cozinha ---
    public void enviarParaCozinha(int id) {
        Pedido p = pedidos.get(id);
        if (p != null) {
            p.setStatus(StatusPedido.EM_PREPARACAO);
            System.out.println("COZINHA: Pedido #" + id + " entrou em preparação.");
        }
    }

    public void notificarPronto(int id) {
        Pedido p = pedidos.get(id);
        if (p != null) {
            p.setStatus(StatusPedido.PRONTO);
            System.out.println("SISTEMA: Pedido #" + id + " está pronto para entrega!");
        }
    }

    // --- Pagamento e Recibo ---
    public void gerarRecibo(int id) {
        Pedido p = pedidos.get(id);
        if (p == null) return;

        System.out.println("\n--- RECIBO FISCAL (Pedido #" + id + ") ---");
        for (ItemMenu item : p.getItens()) {
            System.out.printf("%-15s R$%.2f\n", item.getNome(), item.getPreco());
        }
        System.out.println("----------------------------------");
        System.out.printf("TOTAL: R$%.2f\n", p.calcularTotal());
        p.setStatus(StatusPedido.PAGO);
    }
}