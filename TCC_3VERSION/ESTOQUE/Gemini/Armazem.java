import java.util.ArrayList;
import java.util.List;

public class Armazem {
    private String nome;
    private String localizacao;
    private List<Produto> produtos;

    public Armazem(String nome, String localizacao) {
        this.nome = nome;
        this.localizacao = localizacao;
        this.produtos = new ArrayList<>();
    }

    // Gerenciamento de Produtos dentro do Armazém
    public void adicionarProduto(Produto p) { produtos.add(p); }
    
    public Produto buscarProduto(String nome) {
        return produtos.stream()
                .filter(p -> p.getNome().equalsIgnoreCase(nome))
                .findFirst()
                .orElse(null);
    }

    public boolean removerProduto(String nome) {
        return produtos.removeIf(p -> p.getNome().equalsIgnoreCase(nome));
    }

    // Getters e Setters
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getLocalizacao() { return localizacao; }
    public void setLocalizacao(String localizacao) { this.localizacao = localizacao; }
    public List<Produto> getProdutos() { return produtos; }

    @Override
    public String toString() {
        return "Armazém: " + nome + " (" + localizacao + ") - Itens: " + produtos.size();
    }
}