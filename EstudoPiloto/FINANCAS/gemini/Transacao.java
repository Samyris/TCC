import java.math.BigDecimal;
import java.time.LocalDate;

public class Transacao {
    private int id;
    private String descricao;
    private BigDecimal valor;
    private LocalDate data;
    private String categoria;
    private boolean isReceita;

    public Transacao(int id, String descricao, BigDecimal valor, LocalDate data, String categoria, boolean isReceita) {
        this.id = id;
        this.descricao = descricao;
        this.valor = valor;
        this.data = data;
        this.categoria = categoria;
        this.isReceita = isReceita;
    }

    // Getters e Setters
    public int getId() { return id; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String d) { this.descricao = d; }
    public BigDecimal getValor() { return valor; }
    public void setValor(BigDecimal v) { this.valor = v; }
    public LocalDate getData() { return data; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String c) { this.categoria = c; }
    public boolean isReceita() { return isReceita; }

    @Override
    public String toString() {
        String tipo = isReceita ? "[RECEITA]" : "[DESPESA]";
        return String.format("%d: %s | %s | R$ %.2f | Data: %s | Cat: %s", 
                id, tipo, descricao, valor, data, categoria);
    }
}