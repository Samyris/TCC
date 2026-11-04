import java.time.LocalDate;

public class Transacao {
    private static int contador = 1;

    private int id;
    private double valor;
    private LocalDate data;
    private Categoria categoria;
    private String tipo; // "RECEITA" ou "DESPESA"
    private String descricao;

    public Transacao(double valor, LocalDate data, Categoria categoria, String tipo, String descricao) {
        this.id = contador++;
        this.valor = valor;
        this.data = data;
        this.categoria = categoria;
        this.tipo = tipo;
        this.descricao = descricao;
    }

    public int getId() { return id; }
    public double getValor() { return valor; }
    public LocalDate getData() { return data; }
    public Categoria getCategoria() { return categoria; }
    public String getTipo() { return tipo; }
    public String getDescricao() { return descricao; }

    public void setValor(double valor) { this.valor = valor; }
    public void setData(LocalDate data) { this.data = data; }
    public void setCategoria(Categoria categoria) { this.categoria = categoria; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    @Override
    public String toString() {
        return String.format("[%d] %s | R$ %.2f | %s | %s | %s",
                id, tipo, valor, data, categoria, descricao);
    }
}
