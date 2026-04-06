import java.time.LocalDate;

public class Transacao {
    private static int contador = 1;

    private int id;
    private double valor;
    private LocalDate data;
    private Categoria categoria;
    private String descricao;
    private boolean ehReceita;

    public Transacao(double valor, LocalDate data, Categoria categoria, String descricao, boolean ehReceita) {
        this.id = contador++;
        this.valor = valor;
        this.data = data;
        this.categoria = categoria;
        this.descricao = descricao;
        this.ehReceita = ehReceita;
    }

    public int getId() { return id; }
    public double getValor() { return valor; }
    public LocalDate getData() { return data; }
    public Categoria getCategoria() { return categoria; }
    public String getDescricao() { return descricao; }
    public boolean isReceita() { return ehReceita; }

    public void setValor(double valor) { this.valor = valor; }
    public void setData(LocalDate data) { this.data = data; }
    public void setCategoria(Categoria categoria) { this.categoria = categoria; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    @Override
    public String toString() {
        return String.format("[%d] %s | R$ %.2f | %s | %s | %s",
                id, ehReceita ? "RECEITA" : "DESPESA", valor, data, categoria, descricao);
    }
}
