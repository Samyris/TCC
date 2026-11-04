import java.util.*;

enum StatusPedido {
    CRIADO, ENVIADO_COZINHA, EM_PREPARO, PRONTO, PAGO
}

class Alimento {
    private String nome;
    private double preco;

    public Alimento(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public String getNome() { return nome; }
    public double getPreco() { return preco; }

    @Override
    public String toString() {
        return nome + " - R$ " + preco;
    }
}

class Pedido {
    private static int contador = 1;
    private int id;
    private List<Alimento> itens;
    private StatusPedido status;

    public Pedido() {
        this.id = contador++;
        this.itens = new ArrayList<>();
        this.status = StatusPedido.CRIADO;
    }

    public void adicionarItem(Alimento alimento) {
        itens.add(alimento);
    }

    public double calcularTotal() {
        return itens.stream().mapToDouble(Alimento::getPreco).sum();
    }

    public void atualizarStatus(StatusPedido novoStatus) {
        this.status = novoStatus;
    }

    public int getId() { return id; }
    public StatusPedido getStatus() { return status; }
    public List<Alimento> getItens() { return itens; }

    @Override
    public String toString() {
        return "Pedido #" + id + " | Status: " + status + " | Total: R$ " + calcularTotal();
    }
}

class Cozinha {
    public void receberPedido(Pedido pedido) {
        pedido.atualizarStatus(StatusPedido.ENVIADO_COZINHA);
        System.out.println("Cozinha recebeu o pedido #" + pedido.getId());
    }

    public void prepararPedido(Pedido pedido) {
        pedido.atualizarStatus(StatusPedido.EM_PREPARO);
        System.out.println("Pedido #" + pedido.getId() + " está em preparo...");
    }

    public void finalizarPedido(Pedido pedido) {
        pedido.atualizarStatus(StatusPedido.PRONTO);
        System.out.println("Pedido #" + pedido.getId() + " está pronto!");
    }
}

class Pagamento {
    public void pagar(Pedido pedido) {
        double total = pedido.calcularTotal();
        pedido.atualizarStatus(StatusPedido.PAGO);
        gerarRecibo(pedido, total);
    }

    private void gerarRecibo(Pedido pedido, double total) {
        System.out.println("\n===== RECIBO =====");
        System.out.println("Pedido #" + pedido.getId());
        for (Alimento item : pedido.getItens()) {
            System.out.println("- " + item.getNome() + " R$ " + item.getPreco());
        }
        System.out.println("TOTAL: R$ " + total);
        System.out.println("Status: " + pedido.getStatus());
        System.out.println("==================\n");
    }
}

public class RestauranteApp {
    public static void main(String[] args) {
        // Cadastro de alimentos
        Alimento pizza = new Alimento("Pizza", 40.0);
        Alimento suco = new Alimento("Suco", 8.0);
        Alimento sobremesa = new Alimento("Sobremesa", 15.0);

        // Criar pedido
        Pedido pedido1 = new Pedido();
        pedido1.adicionarItem(pizza);
        pedido1.adicionarItem(suco);

        System.out.println(pedido1);

        // Integração com cozinha
        Cozinha cozinha = new Cozinha();
        cozinha.receberPedido(pedido1);
        cozinha.prepararPedido(pedido1);
        cozinha.finalizarPedido(pedido1);

        System.out.println(pedido1);

        // Pagamento
        Pagamento pagamento = new Pagamento();
        pagamento.pagar(pedido1);
    }
}
