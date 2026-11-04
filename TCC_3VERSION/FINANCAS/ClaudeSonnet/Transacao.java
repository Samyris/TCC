import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public abstract class Transacao {
    protected String id;
    protected double valor;
    protected LocalDate data;
    protected Categoria categoria;
    protected String descricao;

    public static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public Transacao(double valor, LocalDate data, Categoria categoria, String descricao) {
        this.id = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        this.valor = valor;
        this.data = data;
        this.categoria = categoria;
        this.descricao = descricao;
    }

    public String getId() { return id; }
    public double getValor() { return valor; }
    public LocalDate getData() { return data; }
    public Categoria getCategoria() { return categoria; }
    public String getDescricao() { return descricao; }

    public void setValor(double valor) { this.valor = valor; }
    public void setData(LocalDate data) { this.data = data; }
    public void setCategoria(Categoria categoria) { this.categoria = categoria; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public abstract String getTipo();

    public String toResumo() {
        return String.format("[%s] %-8s | %-20s | R$ %10.2f | %s | %s",
            id, getTipo(), categoria.getDescricao(),
            valor, data.format(FORMATTER), descricao);
    }
}
