import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

// 1. Enums para Controle de Estado
enum StatusPedido {
    CRIADO, ENVIADO_COZINHA, EM_PREPARO, PRONTO, ENTREGUE, PAGO
}

// 2. Entidades de Domínio
class Produto {
    private String id;
    private String nome;
    private double preco;

    public Produto(String id, String nome, double preco) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
    }

    public String getNome() { return nome; }
    public double getPreco() { return preco; }
    
    @Override
    public String toString() {
        return nome + " (R$ " + String.format("%.2f", preco) + ")";
    }
}

class ItemPedido {
    private Produto produto;
    private int quantidade;

    public ItemPedido(Produto produto, int quantidade) {
        this.produto = produto;
        this.quantidade = quantidade;
    }

    public Produto getProduto() { return produto; }
    public int getQuantidade() { return quantidade; }
    public double getSubtotal() { return produto.getPreco() * quantidade; }
}

class Pedido {
    private String id;
    private int numeroMesa;
    private List<ItemPedido> itens;
    private StatusPedido status;

    public Pedido(int numeroMesa) {
        this.id = UUID.randomUUID().toString().substring(0, 8); // ID curto para visualização
        this.numeroMesa = numeroMesa;
        this.itens = new ArrayList<>();
        this.status = StatusPedido.CRIADO;
    }

    public void adicionarItem(Produto produto, int quantidade) {
        itens.add(new ItemPedido(produto, quantidade));
    }

    public String getId() { return id; }
    public int getNumeroMesa() { return numeroMesa; }
    public List<ItemPedido> getItens() { return itens; }
    public StatusPedido getStatus() { return status; }
    public void setStatus(StatusPedido status) { this.status = status; }

    public double calcularTotal() {
        return itens.stream().mapToDouble(ItemPedido::getSubtotal).sum();
    }
}

// 3. Módulos do Sistema
class Cardapio {
    private Map<String, Produto> produtos = new HashMap<>();

    public void cadastrarProduto(String id, String nome, double preco) {
        produtos.put(id, new Produto(id, nome, preco));
        System.out.println("[Cardápio] Produto cadastrado: " + nome);
    }

    public Produto buscarProduto(String id) {
        return produtos.get(id);
    }

    public void exibirCardapio() {
        System.out.println("\n--- MENU ---");
        produtos.values().forEach(p -> System.out.println(p.getNome() + " - R$ " + p.getPreco()));
        System.out.println("------------\n");
    }
}

class Cozinha {
    private List<Pedido> filaPedidos = new ArrayList<>();

    public void receberPedido(Pedido pedido) {
        pedido.setStatus(StatusPedido.ENVIADO_COZINHA);
        filaPedidos.add(pedido);
        System.out.println("[Cozinha] Pedido #" + pedido.getId() + " recebido da mesa " + pedido.getNumeroMesa());
    }

    public void iniciarPreparo(Pedido pedido) {
        if (filaPedidos.contains(pedido)) {
            pedido.setStatus(StatusPedido.EM_PREPARO);
            System.out.println("[Cozinha] Iniciando preparo do pedido #" + pedido.getId());
        }
    }

    public void sinalizarPronto(Pedido pedido) {
        if (filaPedidos.contains(pedido)) {
            pedido.setStatus(StatusPedido.PRONTO);
            filaPedidos.remove(pedido); // Sai da fila da cozinha
            System.out.println("[Cozinha] ALERTA: Pedido #" + pedido.getId() + " está PRONTO para ser servido!");
        }
    }
}

class SistemaPagamento {
    public void processarPagamento(Pedido pedido, double valorRecebido) {
        double total = pedido.calcularTotal();
        System.out.println("\n=== PROCESSANDO PAGAMENTO ===");
        if (valorRecebido >= total) {
            pedido.setStatus(StatusPedido.PAGO);
            gerarRecibo(pedido, valorRecebido);
        } else {
            System.out.println("Erro: Valor insuficiente. Faltam R$ " + String.format("%.2f", (total - valorRecebido)));
        }
    }

    private void gerarRecibo(Pedido pedido, double valorRecebido) {
        double total = pedido.calcularTotal();
        double troco = valorRecebido - total;

        System.out.println("\n==================================");
        System.out.println("          RECIBO DE VENDA         ");
        System.out.println("==================================");
        System.out.println("Pedido #: " + pedido.getId());
        System.out.println("Mesa: " + pedido.getNumeroMesa());
        System.out.println("----------------------------------");
        for (ItemPedido item : pedido.getItens()) {
            System.out.printf("%dx %-20s R$ %.2f\n", 
                item.getQuantidade(), 
                item.getProduto().getNome(), 
                item.getSubtotal());
        }
        System.out.println("----------------------------------");
        System.out.printf("TOTAL:                R$ %.2f\n", total);
        System.out.printf("Valor Recebido:       R$ %.2f\n", valorRecebido);
        System.out.printf("Troco:                R$ %.2f\n", troco);
        System.out.println("==================================\n");
    }
}

// 4. Classe Principal (Simulação)
public class SistemaRestaurante {
    public static void main(String[] args) {
        // Inicializando os módulos do sistema
        Cardapio cardapio = new Cardapio();
        Cozinha cozinha = new Cozinha();
        SistemaPagamento pagamento = new SistemaPagamento();

        System.out.println(">>> INICIANDO SISTEMA DO RESTAURANTE <<<\n");

        // 1. Cadastrar alimentos e valores
        cardapio.cadastrarProduto("P1", "Hamburguer Artesanal", 35.50);
        cardapio.cadastrarProduto("P2", "Pizza Margherita", 48.00);
        cardapio.cadastrarProduto("P3", "Suco de Laranja", 12.00);
        cardapio.cadastrarProduto("P4", "Pudim", 15.00);
        
        cardapio.exibirCardapio();

        // 2. Criar pedidos
        Pedido pedidoMesa5 = new Pedido(5);
        pedidoMesa5.adicionarItem(cardapio.buscarProduto("P1"), 2); // 2 Hamburgueres
        pedidoMesa5.adicionarItem(cardapio.buscarProduto("P3"), 2); // 2 Sucos
        
        System.out.println("[Atendimento] Pedido #" + pedidoMesa5.getId() + " criado. Status: " + pedidoMesa5.getStatus());

        // 3. Integração com a Cozinha
        cozinha.receberPedido(pedidoMesa5);
        
        // Atualizando Status do pedido
        cozinha.iniciarPreparo(pedidoMesa5);
        
        // Cozinha informa quando está pronto
        cozinha.sinalizarPronto(pedidoMesa5);

        // Garçom entrega o pedido
        pedidoMesa5.setStatus(StatusPedido.ENTREGUE);
        System.out.println("[Atendimento] Pedido entregue à mesa " + pedidoMesa5.getNumeroMesa());

        // 4 e 5. Calcular preço total e gerar recibo de pagamentos
        pagamento.processarPagamento(pedidoMesa5, 100.00);
    }
}