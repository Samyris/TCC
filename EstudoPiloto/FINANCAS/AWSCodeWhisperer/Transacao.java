import java.time.LocalDate;

public abstract class Transacao {
    private static int contadorId = 1;

    private int id;
    private double valor;
    private LocalDate data;
    private String categoria;
    private String descricao;

    public Transacao(double valor, LocalDate data, String categoria, String descricao) {
        this.id = contadorId++;
        this.valor = valor;
        this.data = data;
        this.categoria = categoria;
        this.descricao = descricao;
    }

    public int getId() { return id; }
    public double getValor() { return valor; }
    public LocalDate getData() { return data; }
    public String getCategoria() { return categoria; }
    public String getDescricao() { return descricao; }

    public void setValor(double valor) { this.valor = valor; }
    public void setData(LocalDate data) { this.data = data; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public abstract String getTipo();

    @Override
    public String toString() {
        return String.format("[%d] %s | R$ %.2f | %s | Categoria: %s | %s",
                id, getTipo(), valor, data, categoria, descricao);
    }
}
