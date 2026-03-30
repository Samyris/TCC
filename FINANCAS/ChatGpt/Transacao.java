import java.time.LocalDate;

public abstract class Transacao {

    protected int id;
    protected double valor;
    protected LocalDate data;
    protected Categoria categoria;

    public Transacao(int id, double valor, LocalDate data, Categoria categoria) {
        this.id = id;
        this.valor = valor;
        this.data = data;
        this.categoria = categoria;
    }

    public int getId() {
        return id;
    }

    public double getValor() {
        return valor;
    }

    public LocalDate getData() {
        return data;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    @Override
    public String toString() {
        return "ID: " + id +
                " | Valor: " + valor +
                " | Data: " + data +
                " | Categoria: " + categoria;
    }
}