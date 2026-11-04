import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Objects;

class Emprestimo {
    private String id;
    private Usuario usuario;
    private Livro livro;
    private LocalDate dataEmprestimo;
    private LocalDate dataDevolucaoPrevista;
    private LocalDate dataDevolucaoReal;
    private double valorMulta;

    public Emprestimo(String id, Usuario usuario, Livro livro, int diasParaDevolucao) {
        this.id = id;
        this.usuario = usuario;
        this.livro = livro;
        this.dataEmprestimo = LocalDate.now();
        this.dataDevolucaoPrevista = this.dataEmprestimo.plusDays(diasParaDevolucao);
        this.valorMulta = 0.0;
    }

    public String getId() { return id; }
    public Livro getLivro() { return livro; }
    public LocalDate getDataDevolucaoPrevista() { return dataDevolucaoPrevista; }
    public double getValorMulta() { return valorMulta; }
    public boolean isAtivo() { return dataDevolucaoReal == null; }

    public void finalizarEmprestimo(double valorMultaDiaria) {
        this.dataDevolucaoReal = LocalDate.now();
        
        if (dataDevolucaoReal.isAfter(dataDevolucaoPrevista)) {
            long diasAtraso = ChronoUnit.DAYS.between(dataDevolucaoPrevista, dataDevolucaoReal);
            this.valorMulta = diasAtraso * valorMultaDiaria;
        }
        
        this.livro.devolver();
    }
}