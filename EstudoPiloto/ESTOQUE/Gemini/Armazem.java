import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public  class Armazem {
    private int id;
    private String nome;
    private String localizacao;
    // O estoque é um mapa de ID do Produto -> Quantidade
    private Map<Integer, Integer> estoque;

    public Armazem(int id, String nome, String localizacao) {
        this.id = id;
        this.nome = nome;
        this.localizacao = localizacao;
        this.estoque = new HashMap<>();
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public void setLocalizacao(String localizacao) { this.localizacao = localizacao; }
    public Map<Integer, Integer> getEstoque() { return estoque; }

    public void adicionarEstoque(int produtoId, int qtd) {
        estoque.put(produtoId, estoque.getOrDefault(produtoId, 0) + qtd);
    }

    public boolean removerEstoque(int produtoId, int qtd) {
        int atual = estoque.getOrDefault(produtoId, 0);
        if (atual >= qtd) {
            estoque.put(produtoId, atual - qtd);
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return String.format("ID: %d | Armazém: %s | Local: %s", id, nome, localizacao);
    }
}