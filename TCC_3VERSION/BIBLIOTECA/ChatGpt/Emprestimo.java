import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Emprestimo {
    private Livro livro;
    private Usuario usuario;
    private LocalDate dataEmprestimo;
    private LocalDate dataDevolucao;
    private boolean devolvido;

    private static final int DIAS_PRAZO = 7;
    private static final double MULTA_POR_DIA = 2.0;

    public Emprestimo(Livro livro, Usuario usuario) {
        this.livro = livro;
        this.usuario = usuario;
        this.dataEmprestimo = LocalDate.now();
        this.devolvido = false;
    }

    public void finalizarEmprestimo() {
        this.dataDevolucao = LocalDate.now();
        this.devolvido = true;
        livro.setDisponivel(true);
    }

    public double calcularMulta() {
        if (!devolvido) return 0;

        long diasAtraso = ChronoUnit.DAYS.between(
                dataEmprestimo.plusDays(DIAS_PRAZO),
                dataDevolucao
        );

        return diasAtraso > 0 ? diasAtraso * MULTA_POR_DIA : 0;
    }

    public Livro getLivro() {
        return livro;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public boolean isDevolvido() {
        return devolvido;
    }
}