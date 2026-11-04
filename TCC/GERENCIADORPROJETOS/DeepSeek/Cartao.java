import java.io.Serializable;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Cartao implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String titulo;
    private String descricao;
    private LocalDate dataVencimento;
    private LocalDate dataCriacao;
    
    public Cartao(String titulo, String descricao, LocalDate dataVencimento) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.dataVencimento = dataVencimento;
        this.dataCriacao = LocalDate.now();
    }
    
    // Getters e Setters
    public String getTitulo() {
        return titulo;
    }
    
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    
    public String getDescricao() {
        return descricao;
    }
    
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
    
    public LocalDate getDataVencimento() {
        return dataVencimento;
    }
    
    public void setDataVencimento(LocalDate dataVencimento) {
        this.dataVencimento = dataVencimento;
    }
    
    public LocalDate getDataCriacao() {
        return dataCriacao;
    }
    
    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return String.format("📌 %s\n   Descrição: %s\n   Vencimento: %s\n   Criado: %s",
            titulo, descricao, 
            dataVencimento.format(formatter),
            dataCriacao.format(formatter));
    }
    
    public String toResumo() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return String.format("%s (Vence: %s)", titulo, dataVencimento.format(formatter));
    }
}