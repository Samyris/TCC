public class Alimento {
    private static int contadorId = 1;

    private int id;
    private String nome;
    private String descricao;
    private double preco;
    private String categoria;
    private boolean disponivel;

    public Alimento(String nome, String descricao, double preco, String categoria) {
        this.id = contadorId++;
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.categoria = categoria;
        this.disponivel = true;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getDescricao() { return descricao; }
    public double getPreco() { return preco; }
    public String getCategoria() { return categoria; }
    public boolean isDisponivel() { return disponivel; }

    public void setNome(String nome) { this.nome = nome; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public void setPreco(double preco) { this.preco = preco; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    public void setDisponivel(boolean disponivel) { this.disponivel = disponivel; }

    @Override
    public String toString() {
        return String.format("[%02d] %-25s %-15s R$ %7.2f  %s",
                id, nome, categoria, preco, disponivel ? "✓ Disponível" : "✗ Indisponível");
    }
}
