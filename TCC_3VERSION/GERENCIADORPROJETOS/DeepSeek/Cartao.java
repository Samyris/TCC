import java.io.Serializable;
import java.time.LocalDate;

public class Cartao implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String titulo;
    private String descricao;
    private LocalDate dataVencimento;

    public Cartao(String titulo, String descricao, LocalDate dataVencimento) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.dataVencimento = dataVencimento;
    }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public LocalDate getDataVencimento() { return dataVencimento; }
    public void setDataVencimento(LocalDate dataVencimento) { this.dataVencimento = dataVencimento; }

    @Override
    public String toString() {
        return String.format("📌 %s | Vence: %s\n   📄 %s", titulo, dataVencimento, descricao);
    }
}