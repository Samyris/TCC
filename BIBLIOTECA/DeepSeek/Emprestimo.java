import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Emprestimo {
    private int id;
    private int idLivro;
    private int idUsuario;
    private LocalDate dataEmprestimo;
    private LocalDate dataDevolucaoPrevista;
    private LocalDate dataDevolucaoReal;
    private boolean ativo;
    private double multa;
    
    private static final int DIAS_EMPRASTIMO = 14; // 14 dias para devolução
    private static final double MULTA_POR_DIA = 2.0; // R$ 2,00 por dia de atraso
    
    public Emprestimo(int id, int idLivro, int idUsuario) {
        this.id = id;
        this.idLivro = idLivro;
        this.idUsuario = idUsuario;
        this.dataEmprestimo = LocalDate.now();
        this.dataDevolucaoPrevista = dataEmprestimo.plusDays(DIAS_EMPRASTIMO);
        this.ativo = true;
        this.multa = 0.0;
    }
    
    public double calcularMulta() {
        if (!ativo && dataDevolucaoReal != null) {
            if (dataDevolucaoReal.isAfter(dataDevolucaoPrevista)) {
                long diasAtraso = ChronoUnit.DAYS.between(dataDevolucaoPrevista, dataDevolucaoReal);
                return diasAtraso * MULTA_POR_DIA;
            }
        }
        return 0.0;
    }
    
    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public int getIdLivro() { return idLivro; }
    public void setIdLivro(int idLivro) { this.idLivro = idLivro; }
    
    public int getIdUsuario() { return idUsuario; }
    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }
    
    public LocalDate getDataEmprestimo() { return dataEmprestimo; }
    public void setDataEmprestimo(LocalDate dataEmprestimo) { this.dataEmprestimo = dataEmprestimo; }
    
    public LocalDate getDataDevolucaoPrevista() { return dataDevolucaoPrevista; }
    public void setDataDevolucaoPrevista(LocalDate dataDevolucaoPrevista) { 
        this.dataDevolucaoPrevista = dataDevolucaoPrevista; 
    }
    
    public LocalDate getDataDevolucaoReal() { return dataDevolucaoReal; }
    public void setDataDevolucaoReal(LocalDate dataDevolucaoReal) { 
        this.dataDevolucaoReal = dataDevolucaoReal; 
    }
    
    public boolean isAtivo() { return ativo; }
    public void setAtivo(boolean ativo) { this.ativo = ativo; }
    
    public double getMulta() { 
        if (ativo) {
            return 0.0;
        }
        return calcularMulta();
    }
    
    public void setMulta(double multa) { this.multa = multa; }
    
    public long getDiasAtraso() {
        if (!ativo && dataDevolucaoReal != null && dataDevolucaoReal.isAfter(dataDevolucaoPrevista)) {
            return ChronoUnit.DAYS.between(dataDevolucaoPrevista, dataDevolucaoReal);
        }
        return 0;
    }
    
    @Override
    public String toString() {
        return String.format("Empréstimo ID: %d | Livro ID: %d | Usuário ID: %d | Data: %s | Devolução Prevista: %s | Status: %s | Multa: R$ %.2f",
                id, idLivro, idUsuario, dataEmprestimo, dataDevolucaoPrevista, 
                ativo ? "Ativo" : "Finalizado", getMulta());
    }
}