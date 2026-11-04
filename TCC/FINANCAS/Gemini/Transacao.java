import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

// TipoTransacao.java
enum TipoTransacao {
    RECEITA, DESPESA
}

// Transacao.java
class Transacao {
    private static int contadorId = 1;
    private int id;
    private String descricao;
    private double valor;
    private LocalDate data;
    private String categoria;
    private TipoTransacao tipo;

    public Transacao(String descricao, double valor, LocalDate data, String categoria, TipoTransacao tipo) {
        this.id = contadorId++;
        this.descricao = descricao;
        this.valor = valor;
        this.data = data;
        this.categoria = categoria;
        this.tipo = tipo;
    }

    public int getId() { return id; }
    public double getValor() { return valor; }
    public String getCategoria() { return categoria; }
    public TipoTransacao getTipo() { return tipo; }
    public LocalDate getData() { return data; }

    public void setDescricao(String descricao) { this.descricao = descricao; }
    public void setValor(double valor) { this.valor = valor; }
    public void setData(LocalDate data) { this.data = data; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return String.format("ID: %d | [%s] %s | Categoria: %s | Data: %s | Valor: R$ %.2f",
                id, tipo, descricao, categoria, data.format(formatter), valor);
    }
}