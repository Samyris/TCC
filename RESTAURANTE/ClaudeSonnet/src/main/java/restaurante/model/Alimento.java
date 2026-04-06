package restaurante.model;

import java.util.UUID;

public class Alimento {
    private String id;
    private String nome;
    private String categoria;
    private double preco;
    private String descricao;
    private boolean disponivel;

    public Alimento(String nome, String categoria, double preco, String descricao) {
        this.id = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        this.nome = nome;
        this.categoria = categoria;
        this.preco = preco;
        this.descricao = descricao;
        this.disponivel = true;
    }

    // Getters e Setters
    public String getId() { return id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    public double getPreco() { return preco; }
    public void setPreco(double preco) { this.preco = preco; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public boolean isDisponivel() { return disponivel; }
    public void setDisponivel(boolean disponivel) { this.disponivel = disponivel; }

    @Override
    public String toString() {
        return String.format("[%s] %-25s | %-15s | R$ %6.2f | %s | %s",
                id, nome, categoria, preco, descricao,
                disponivel ? "✓ Disponível" : "✗ Indisponível");
    }
}
