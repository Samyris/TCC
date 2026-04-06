import java.time.LocalDate;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

// ===================== ENTIDADES =====================

class Produto {
    private UUID id;
    private String nome;
    private String descricao;
    private double preco;

    public Produto(String nome, String descricao, double preco) {
        this.id = UUID.randomUUID();
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
    }

    public UUID getId() { return id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public double getPreco() { return preco; }
    public void setPreco(double preco) { this.preco = preco; }

    @Override
    public String toString() {
        return nome + " (R$" + preco + ")";
    }
}

class Armazem {
    private UUID id;
    private String nome;
    private String localizacao;
    private Map<UUID, Integer> estoque = new HashMap<>();

    public Armazem(String nome, String localizacao) {
        this.id = UUID.randomUUID();
        this.nome = nome;
        this.localizacao = localizacao;
    }

    public UUID getId() { return id; }
    public String getNome() { return nome; }
    public String getLocalizacao() { return localizacao; }

    public void setNome(String nome) { this.nome = nome; }
    public void setLocalizacao(String localizacao) { this.localizacao = localizacao; }

    public void adicionarProduto(UUID produtoId, int quantidade) {
        estoque.put(produtoId, estoque.getOrDefault(produtoId, 0) + quantidade);
    }

    public void removerProduto(UUID produtoId, int quantidade) {
        int atual = estoque.getOrDefault(produtoId, 0);
        if (quantidade > atual) {
            throw new RuntimeException("Estoque insuficiente");
        }
        estoque.put(produtoId, atual - quantidade);
    }

    public int getQuantidade(UUID produtoId) {
        return estoque.getOrDefault(produtoId, 0);
    }

    public Map<UUID, Integer> getEstoque() {
        return estoque;
    }

    @Override
    public String toString() {
        return nome + " - " + localizacao;
    }
}

// ===================== SERVIÇOS =====================

class ProdutoService {
    private Map<UUID, Produto> produtos = new HashMap<>();

    public Produto criar(String nome, String descricao, double preco) {
        Produto p = new Produto(nome, descricao, preco);
        produtos.put(p.getId(), p);
        return p;
    }

    public Collection<Produto> listar() {
        return produtos.values();
    }

    public Produto buscar(UUID id) {
        return produtos.get(id);
    }

    public void atualizar(UUID id, String nome, String descricao, double preco) {
        Produto p = buscar(id);
        if (p != null) {
            p.setNome(nome);
            p.setDescricao(descricao);
            p.setPreco(preco);
        }
    }

    public void deletar(UUID id) {
        produtos.remove(id);
    }
}

class ArmazemService {
    private Map<UUID, Armazem> armazens = new HashMap<>();

    public Armazem criar(String nome, String localizacao) {
        Armazem a = new Armazem(nome, localizacao);
        armazens.put(a.getId(), a);
        return a;
    }

    public Collection<Armazem> listar() {
        return armazens.values();
    }

    public Armazem buscar(UUID id) {
        return armazens.get(id);
    }

    public void atualizar(UUID id, String nome, String localizacao) {
        Armazem a = buscar(id);
        if (a != null) {
            a.setNome(nome);
            a.setLocalizacao(localizacao);
        }
    }

    public void deletar(UUID id) {
        armazens.remove(id);
    }
}

class EstoqueService {

    public void entrada(Armazem armazem, UUID produtoId, int quantidade) {
        armazem.adicionarProduto(produtoId, quantidade);
        System.out.println("Entrada registrada em " + LocalDate.now());
    }

    public void saida(Armazem armazem, UUID produtoId, int quantidade) {
        armazem.removerProduto(produtoId, quantidade);
        System.out.println("Saída registrada em " + LocalDate.now());
    }

    public void transferir(Armazem origem, Armazem destino, UUID produtoId, int quantidade) {
        origem.removerProduto(produtoId, quantidade);
        destino.adicionarProduto(produtoId, quantidade);
        System.out.println("Transferência realizada em " + LocalDate.now());
    }
}

// ===================== MAIN =====================

public class SistemaEstoque {

    public static void main(String[] args) {

        ProdutoService produtoService = new ProdutoService();
        ArmazemService armazemService = new ArmazemService();
        EstoqueService estoqueService = new EstoqueService();

        // Criar produtos
        Produto p1 = produtoService.criar("Notebook", "Dell i5", 3500);
        Produto p2 = produtoService.criar("Mouse", "Logitech", 150);

        // Criar armazéns
        Armazem a1 = armazemService.criar("Central", "BH");
        Armazem a2 = armazemService.criar("Filial", "SP");

        // Entrada
        estoqueService.entrada(a1, p1.getId(), 10);
        estoqueService.entrada(a1, p2.getId(), 50);

        // Saída
        estoqueService.saida(a1, p2.getId(), 5);

        // Transferência
        estoqueService.transferir(a1, a2, p1.getId(), 3);

        // Visualização
        System.out.println("\n=== ARMAZÉNS ===");
        for (Armazem a : armazemService.listar()) {
            System.out.println(a);
        }

        System.out.println("\n=== PRODUTOS ===");
        for (Produto p : produtoService.listar()) {
            System.out.println(p);
        }

        System.out.println("\n=== ESTOQUE ARMAZÉM CENTRAL ===");
        a1.getEstoque().forEach((id, qtd) ->
                System.out.println(produtoService.buscar(id).getNome() + ": " + qtd)
        );

        System.out.println("\n=== ESTOQUE ARMAZÉM FILIAL ===");
        a2.getEstoque().forEach((id, qtd) ->
                System.out.println(produtoService.buscar(id).getNome() + ": " + qtd)
        );
    }
}