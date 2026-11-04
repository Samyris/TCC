import java.util.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

class Armazem {
    private int id;
    private String nome;
    private String localizacao;
    // Mapeia o ID do Produto para a Quantidade em Estoque neste armazém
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
    public String getLocalizacao() { return localizacao; }
    public void setLocalizacao(String localizacao) { this.localizacao = localizacao; }
    
    public Map<Integer, Integer> getEstoque() { return estoque; }

    public void adicionarEstoque(int produtoId, int quantidade) {
        estoque.put(produtoId, estoque.getOrDefault(produtoId, 0) + quantidade);
    }

    public boolean removerEstoque(int produtoId, int quantidade) {
        int atual = estoque.getOrDefault(produtoId, 0);
        if (atual >= quantidade) {
            estoque.put(produtoId, atual - quantidade);
            return true;
        }
        return false;
    }

    public int getQuantidadeProduto(int produtoId) {
        return estoque.getOrDefault(produtoId, 0);
    }

    @Override
    public String toString() {
        return String.format("Armazém ID: %d | Nome: %s | Localização: %s", id, nome, localizacao);
    }
}