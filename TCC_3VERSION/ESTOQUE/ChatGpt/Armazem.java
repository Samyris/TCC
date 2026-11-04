import java.util.HashMap;
import java.util.Map;

public class Armazem {
    private int id;
    private String nome;
    private String localizacao;
    private Map<Integer, Integer> estoque = new HashMap<>();

    public Armazem(int id, String nome, String localizacao) {
        this.id = id;
        this.nome = nome;
        this.localizacao = localizacao;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getLocalizacao() { return localizacao; }

    public void setNome(String nome) { this.nome = nome; }
    public void setLocalizacao(String localizacao) { this.localizacao = localizacao; }

    public Map<Integer, Integer> getEstoque() {
        return estoque;
    }

    public void adicionarProduto(int produtoId, int quantidade) {
        estoque.put(produtoId, estoque.getOrDefault(produtoId, 0) + quantidade);
    }

    public boolean removerProduto(int produtoId, int quantidade) {
        int atual = estoque.getOrDefault(produtoId, 0);
        if (atual < quantidade) return false;

        estoque.put(produtoId, atual - quantidade);
        return true;
    }

    @Override
    public String toString() {
        return id + " - " + nome + " (" + localizacao + ")";
    }
}