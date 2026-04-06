import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Emprestimo {
    private static final double MULTA_POR_DIA = 2.0;
    private static final int PRAZO_DIAS = 14;

    private Usuario usuario;
    private Livro livro;
    private LocalDate dataEmprestimo;
    private LocalDate dataDevolucao;

    public Emprestimo(Usuario usuario, Livro livro) {
        this.usuario = usuario;
        this.livro = livro;
        this.dataEmprestimo = LocalDate.now();
    }

    public double finalizar() {
        this.dataDevolucao = LocalDate.now();
        LocalDate prazo = dataEmprestimo.plusDays(PRAZO_DIAS);
        long diasAtraso = ChronoUnit.DAYS.between(prazo, dataDevolucao);
        return diasAtraso > 0 ? diasAtraso * MULTA_POR_DIA : 0;
    }

    public boolean isFinalizado() { return dataDevolucao != null; }
    public Usuario getUsuario() { return usuario; }
    public Livro getLivro() { return livro; }
    public LocalDate getDataEmprestimo() { return dataEmprestimo; }

    @Override
    public String toString() {
        return String.format("Usuário: %s | Livro: %s | Data: %s | Status: %s",
                usuario.getNome(), livro.getTitulo(), dataEmprestimo,
                isFinalizado() ? "Devolvido em " + dataDevolucao : "Em andamento");
    }
}
