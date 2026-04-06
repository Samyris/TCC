package estoque.model;

import java.util.HashMap;
import java.util.Map;

public class Armazem {
    private int id;
    private String nome;
    private String localizacao;
    private Map<Integer, Integer> estoqueLocal; // produtoId -> quantidade

    public Armazem(int id, String nome, String localizacao) {
        this.id = id;
        this.nome = nome;
        this.localizacao = localizacao;
        this.estoqueLocal = new HashMap<>();
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getLocalizacao() { return localizacao; }
    public void setLocalizacao(String localizacao) { this.localizacao = localizacao; }
    public Map<Integer, Integer> getEstoqueLocal() { return estoqueLocal; }

    public int getQuantidadeProduto(int produtoId) {
        return estoqueLocal.getOrDefault(produtoId, 0);
    }

    public void setQuantidadeProduto(int produtoId, int quantidade) {
        if (quantidade <= 0) {
            estoqueLocal.remove(produtoId);
        } else {
            estoqueLocal.put(produtoId, quantidade);
        }
    }

    public void adicionarQuantidade(int produtoId, int quantidade) {
        int atual = getQuantidadeProduto(produtoId);
        estoqueLocal.put(produtoId, atual + quantidade);
    }

    public boolean removerQuantidade(int produtoId, int quantidade) {
        int atual = getQuantidadeProduto(produtoId);
        if (atual < quantidade) return false;
        setQuantidadeProduto(produtoId, atual - quantidade);
        return true;
    }

    @Override
    public String toString() {
        return String.format("Armazém #%d | %s | %s", id, nome, localizacao);
    }
}
