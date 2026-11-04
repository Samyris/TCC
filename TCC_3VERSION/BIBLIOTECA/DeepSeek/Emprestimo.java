import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Emprestimo {
    private static final double MULTA_POR_DIA = 2.0;
    
    private String id;
    private String livroId;
    private String usuarioId;
    private LocalDate dataEmprestimo;
    private LocalDate dataDevolucaoPrevista;
    private LocalDate dataDevolucaoReal;
    private boolean ativo;
    private double multa;

    public Emprestimo(String livroId, String usuarioId, LocalDate dataEmprestimo, int diasEmprestimo) {
        this.livroId = livroId;
        this.usuarioId = usuarioId;
        this.dataEmprestimo = dataEmprestimo;
        this.dataDevolucaoPrevista = dataEmprestimo.plusDays(diasEmprestimo);
        this.ativo = true;
        this.multa = 0.0;
    }

    public double calcularMulta() {
        if (dataDevolucaoReal == null) {
            dataDevolucaoReal = LocalDate.now();
        }
        
        if (dataDevolucaoReal.isAfter(dataDevolucaoPrevista)) {
            long diasAtraso = ChronoUnit.DAYS.between(dataDevolucaoPrevista, dataDevolucaoReal);
            multa = diasAtraso * MULTA_POR_DIA;
        } else {
            multa = 0.0;
        }
        
        return multa;
    }

    // Getters e Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getLivroId() { return livroId; }
    public String getUsuarioId() { return usuarioId; }
    public LocalDate getDataEmprestimo() { return dataEmprestimo; }
    public LocalDate getDataDevolucaoPrevista() { return dataDevolucaoPrevista; }
    public LocalDate getDataDevolucaoReal() { return dataDevolucaoReal; }
    public void setDataDevolucaoReal(LocalDate dataDevolucaoReal) { this.dataDevolucaoReal = dataDevolucaoReal; }
    public boolean isAtivo() { return ativo; }
    public void setAtivo(boolean ativo) { this.ativo = ativo; }
    public double getMulta() { return multa; }
}