import java.util.*;

// Classe Alimento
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

// Classe Pedido
class Pedido {
    private static int contador = 1;
    private int id;
    private List<Alimento> itens;
    private String status;

    public Pedido() {
        this.id = contador++;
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

    public int getId() { return id; }
    public String getStatus() { return status; }
    public List<Alimento> getItens() { return itens; }

    @Override
    public String toString() {
        return "Pedido #" + id + " | Status: " + status + " | Total: R$ " + calcularTotal();
    }
}

// Classe Cozinha
class Cozinha {
    public void receberPedido(Pedido pedido) {
        System.out.println("Cozinha recebeu o pedido #" + pedido.getId());
        pedido.atualizarStatus("Em preparação");
    }

    public void finalizarPedido(Pedido pedido) {
        System.out.println("Pedido #" + pedido.getId() + " está pronto!");
        pedido.atualizarStatus("Pronto");
    }
}

// Classe Pagamento
class Pagamento {
    public void gerarRecibo(Pedido pedido) {
        System.out.println("\n--- RECIBO ---");
        System.out.println("Pedido #" + pedido.getId());
        for (Alimento item : pedido.getItens()) {
            System.out.println(item.getNome() + " - R$ " + item.getPreco());
        }
        System.out.println("TOTAL: R$ " + pedido.calcularTotal());
        System.out.println("Status do Pedido: " + pedido.getStatus());
        System.out.println("Pagamento realizado com sucesso!");
        System.out.println("---------------\n");
    }
}

// Classe Principal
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
        System.out.println(pedido1);

        cozinha.finalizarPedido(pedido1);
        System.out.println(pedido1);

        // Pagamento
        Pagamento pagamento = new Pagamento();
        pagamento.gerarRecibo(pedido1);

        // Criar outro pedido
        Pedido pedido2 = new Pedido();
        pedido2.adicionarItem(sobremesa);
        pedido2.adicionarItem(suco);

        cozinha.receberPedido(pedido2);
        cozinha.finalizarPedido(pedido2);
        pagamento.gerarRecibo(pedido2);
    }
}
