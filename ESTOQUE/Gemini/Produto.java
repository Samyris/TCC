import java.util.ArrayList;
import java.util.List;

class Produto {
    private String nome;
    private String descricao;
    private double preco;
    private int quantidade;

    public Produto(String nome, String descricao, double preco, int quantidade) {
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    // Getters e Setters
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public int getQuantidade() { return quantidade; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public void setPreco(double preco) { this.preco = preco; }

    @Override
    public String toString() {
        return String.format("Produto: %s | Qtd: %d | Preço: R$%.2f", nome, quantidade, preco);
    }
}

class Armazem {
    private String nome;
    private String localizacao;
    private List<Produto> produtos;

    public Armazem(String nome, String localizacao) {
        this.nome = nome;
        this.localizacao = localizacao;
        this.produtos = new ArrayList<>();
    }

    // Getters e Setters
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public void setLocalizacao(String localizacao) { this.localizacao = localizacao; }
    public List<Produto> getProdutos() { return produtos; }

    @Override
    public String toString() {
        return "Armazém: " + nome + " (" + localizacao + ") - Itens: " + produtos.size();
    }
}