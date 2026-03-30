import java.time.LocalDate;

public class Transacao {
    private int id;
    private String tipo; // "RECEITA" ou "DESPESA"
    private double valor;
    private LocalDate data;
    private String categoria;

    public Transacao(int id, String tipo, double valor, LocalDate data, String categoria) {
        this.id = id;
        this.tipo = tipo.toUpperCase();
        this.valor = valor;
        this.data = data;
        this.categoria = categoria;
    }

    // Getters e Setters
    public int getId() { return id; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public double getValor() { return valor; }
    public void setValor(double valor) { this.valor = valor; }
    public LocalDate getData() { return data; }
    public void setData(LocalDate data) { this.data = data; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    @Override
    public String toString() {
        return String.format("ID: %d | %s | R$ %.2f | Data: %s | Categoria: %s", 
                             id, tipo, valor, data, categoria);
    }
}