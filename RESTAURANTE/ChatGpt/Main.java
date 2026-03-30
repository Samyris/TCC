import java.util.*;
import java.time.LocalDateTime;

// ENUM DE STATUS DO PEDIDO
enum StatusPedido {
    CRIADO,
    ENVIADO_COZINHA,
    EM_PREPARO,
    PRONTO,
    FINALIZADO,
    PAGO
}

// CLASSE ALIMENTO
class Alimento {
    private int id;
    private String nome;
    private double preco;

    public Alimento(int id, String nome, double preco) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public double getPreco() { return preco; }

    @Override
    public String toString() {
        return id + " - " + nome + " (R$ " + preco + ")";
    }
}

// ITEM DO PEDIDO
class ItemPedido {
    private Alimento alimento;
    private int quantidade;

    public ItemPedido(Alimento alimento, int quantidade) {
        this.alimento = alimento;
        this.quantidade = quantidade;
    }

    public double getSubtotal() {
        return alimento.getPreco() * quantidade;
    }

    public String getDescricao() {
        return alimento.getNome() + " x" + quantidade + " = R$ " + getSubtotal();
    }
}

// CLASSE PEDIDO
class Pedido {
    private int id;
    private List<ItemPedido> itens;
    private StatusPedido status;
    private LocalDateTime data;

    public Pedido(int id) {
        this.id = id;
        this.itens = new ArrayList<>();
        this.status = StatusPedido.CRIADO;
        this.data = LocalDateTime.now();
    }

    public int getId() { return id; }
    public StatusPedido getStatus() { return status; }

    public void adicionarItem(Alimento alimento, int quantidade) {
        itens.add(new ItemPedido(alimento, quantidade));
    }

    public void atualizarStatus(StatusPedido status) {
        this.status = status;
    }

    public double calcularTotal() {
        return itens.stream().mapToDouble(ItemPedido::getSubtotal).sum();
    }

    public void exibirPedido() {
        System.out.println("\nPedido #" + id + " - Status: " + status);
        for (ItemPedido item : itens) {
            System.out.println(item.getDescricao());
        }
        System.out.println("Total: R$ " + calcularTotal());
    }

    public String gerarRecibo() {
        StringBuilder recibo = new StringBuilder();
        recibo.append("\n===== RECIBO =====\n");
        recibo.append("Pedido #" + id + "\n");
        recibo.append("Data: " + data + "\n");

        for (ItemPedido item : itens) {
            recibo.append(item.getDescricao()).append("\n");
        }

        recibo.append("TOTAL: R$ ").append(calcularTotal()).append("\n");
        recibo.append("==================\n");

        return recibo.toString();
    }
}

// CLASSE COZINHA (SIMULA INTEGRAÇÃO)
class Cozinha {
    public void receberPedido(Pedido pedido) {
        System.out.println("\n[Cozinha] Pedido #" + pedido.getId() + " recebido.");
        pedido.atualizarStatus(StatusPedido.EM_PREPARO);
    }

    public void finalizarPedido(Pedido pedido) {
        System.out.println("[Cozinha] Pedido #" + pedido.getId() + " pronto!");
        pedido.atualizarStatus(StatusPedido.PRONTO);
    }
}

// GERENCIADOR PRINCIPAL
class SistemaRestaurante {
    private Map<Integer, Alimento> alimentos = new HashMap<>();
    private Map<Integer, Pedido> pedidos = new HashMap<>();
    private int contadorAlimento = 1;
    private int contadorPedido = 1;
    private Cozinha cozinha = new Cozinha();

    // CADASTRAR ALIMENTO
    public void cadastrarAlimento(String nome, double preco) {
        Alimento alimento = new Alimento(contadorAlimento++, nome, preco);
        alimentos.put(alimento.getId(), alimento);
        System.out.println("Alimento cadastrado: " + alimento);
    }

    // LISTAR ALIMENTOS
    public void listarAlimentos() {
        System.out.println("\n--- CARDÁPIO ---");
        alimentos.values().forEach(System.out::println);
    }

    // CRIAR PEDIDO
    public Pedido criarPedido() {
        Pedido pedido = new Pedido(contadorPedido++);
        pedidos.put(pedido.getId(), pedido);
        System.out.println("Pedido criado com ID: " + pedido.getId());
        return pedido;
    }

    // ADICIONAR ITEM AO PEDIDO
    public void adicionarItemPedido(int idPedido, int idAlimento, int quantidade) {
        Pedido pedido = pedidos.get(idPedido);
        Alimento alimento = alimentos.get(idAlimento);

        if (pedido != null && alimento != null) {
            pedido.adicionarItem(alimento, quantidade);
            System.out.println("Item adicionado ao pedido.");
        } else {
            System.out.println("Pedido ou alimento não encontrado.");
        }
    }

    // ENVIAR PARA COZINHA
    public void enviarParaCozinha(int idPedido) {
        Pedido pedido = pedidos.get(idPedido);
        if (pedido != null) {
            pedido.atualizarStatus(StatusPedido.ENVIADO_COZINHA);
            cozinha.receberPedido(pedido);
        }
    }

    // FINALIZAR NA COZINHA
    public void finalizarNaCozinha(int idPedido) {
        Pedido pedido = pedidos.get(idPedido);
        if (pedido != null) {
            cozinha.finalizarPedido(pedido);
        }
    }

    // PAGAMENTO
    public void pagarPedido(int idPedido) {
        Pedido pedido = pedidos.get(idPedido);
        if (pedido != null && pedido.getStatus() == StatusPedido.PRONTO) {
            pedido.atualizarStatus(StatusPedido.PAGO);
            System.out.println(pedido.gerarRecibo());
        } else {
            System.out.println("Pedido não está pronto para pagamento.");
        }
    }

    // VISUALIZAR PEDIDOS
    public void listarPedidos() {
        pedidos.values().forEach(Pedido::exibirPedido);
    }
}

// MAIN (SIMULAÇÃO)
public class Main {
    public static void main(String[] args) {
        SistemaRestaurante sistema = new SistemaRestaurante();

        // Cadastro de alimentos
        sistema.cadastrarAlimento("Hamburguer", 25.0);
        sistema.cadastrarAlimento("Pizza", 40.0);
        sistema.cadastrarAlimento("Refrigerante", 8.0);

        sistema.listarAlimentos();

        // Criar pedido
        Pedido pedido = sistema.criarPedido();

        sistema.adicionarItemPedido(pedido.getId(), 1, 2);
        sistema.adicionarItemPedido(pedido.getId(), 3, 2);

        sistema.listarPedidos();

        // Enviar para cozinha
        sistema.enviarParaCozinha(pedido.getId());

        // Finalizar preparo
        sistema.finalizarNaCozinha(pedido.getId());

        // Pagamento
        sistema.pagarPedido(pedido.getId());
    }
}
