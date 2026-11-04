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

    // CRUD de Produtos dentro do Armazém
    public void adicionarProduto(Produto p) { produtos.add(p); }
    
    public Produto buscarProduto(String nome) {
        return produtos.stream().filter(p -> p.getNome().equalsIgnoreCase(nome)).findFirst().orElse(null);
    }

    public void removerProduto(String nome) {
        produtos.removeIf(p -> p.getNome().equalsIgnoreCase(nome));
    }

    // Getters e Setters
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public List<Produto> getProdutos() { return produtos; }
}