
public class Alimento {
    private int id;
    private String nome;
    private double preco;

    public Alimento(int id, String nome, double preco) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
    }

    public double getPreco() {
        return preco;
    }

    @Override
    public String toString() {
        return "Alimento [id=" + id + ", nome=" + nome + ", preco=" + preco + "]";
    }
}
