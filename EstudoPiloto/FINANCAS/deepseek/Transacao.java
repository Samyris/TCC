
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Transacao {
    private double valor;
    private LocalDate data;
    private String categoria;

    public Transacao(double valor, LocalDate data, String categoria) {
        this.valor = valor;
        this.data = data;
        this.categoria = categoria;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public LocalDate getData() {
        return data;
    }

    public String getDataFormatada() {
        return data.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    @Override
    public String toString() {
        return String.format("R$ %.2f | %s | %s", valor, getDataFormatada(), categoria);
    }
}
