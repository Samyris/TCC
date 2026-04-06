import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public abstract class Transacao {
    private static int contadorId = 1;
    private int id;
    private double valor;
    private LocalDate data;
    private String categoria;
    
    public Transacao(double valor, LocalDate data, String categoria) {
        this.id = contadorId++;
        this.valor = valor;
        this.data = data;
        this.categoria = categoria;
    }
    
    public int getId() { return id; }
    public double getValor() { return valor; }
    public void setValor(double valor) { this.valor = valor; }
    public LocalDate getData() { return data; }
    public void setData(LocalDate data) { this.data = data; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    
    public abstract String getTipo();
    
    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return String.format("ID: %d | %s | R$ %.2f | Data: %s | Categoria: %s",
                id, getTipo(), valor, data.format(formatter), categoria);
    }
}