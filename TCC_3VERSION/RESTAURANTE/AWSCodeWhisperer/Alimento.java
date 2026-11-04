public class Alimento {
    private static int contador = 1;
    private int id;
    private String nome;
    private double preco;

    public Alimento(String nome, double preco) {
        this.id = contador++;
        this.nome = nome;
        this.preco = preco;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public double getPreco() { return preco; }
    public void setPreco(double preco) { this.preco = preco; }

    @Override
    public String toString() {
        return String.format("[%d] %s - R$ %.2f", id, nome, preco);
    }
}
