
import java.time.LocalDate;

public class Cartao {
    private String titulo;
    private String descricao;
    private LocalDate dataVencimento;

    public Cartao(String titulo, String descricao, LocalDate dataVencimento) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.dataVencimento = dataVencimento;
    }

    // Getters e Setters
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public void setDataVencimento(LocalDate data) { this.dataVencimento = data; }

    @Override
    public String toString() {
        return String.format("[Cartão] %s - Vence em: %s", titulo, dataVencimento);
    }
}