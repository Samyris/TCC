import java.time.LocalDate;

public class Transacao {
    private static int contadorId = 1;
    private int id;
    private double valor;
    private LocalDate data;
    private String categoria;
    private String tipo; // "Receita" ou "Despesa"

    public Transacao(double valor, LocalDate data, String categoria, String tipo) {
        this.id = contadorId++;
        this.valor = valor;
        this.data = data;
        this.categoria = categoria;
        this.tipo = tipo;
    }

    // Getters e Setters
    public int getId() { return id; }
    public double getValor() { return valor; }
    public void setValor(double valor) { this.valor = valor; }
    public LocalDate getData() { return data; }
    public void setData(LocalDate data) { this.data = data; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    public String getTipo() { return tipo; }

    @Override
    public String toString() {
        return String.format("ID: %d | %s | Valor: R$ %.2f | Data: %s | Categoria: %s", 
                id, tipo, valor, data, categoria);
    }
}
