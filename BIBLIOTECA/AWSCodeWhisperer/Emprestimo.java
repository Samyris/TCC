import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Emprestimo {
    private static final int PRAZO_DIAS = 7;
    private static final double MULTA_POR_DIA = 2.0;

    private Usuario usuario;
    private Livro livro;
    private LocalDate dataEmprestimo;
    private LocalDate dataDevolucao;
    private boolean ativo;

    public Emprestimo(Usuario usuario, Livro livro) {
        this.usuario = usuario;
        this.livro = livro;
        this.dataEmprestimo = LocalDate.now();
        this.ativo = true;
        livro.setDisponivel(false);
    }

    public Livro getLivro() { return livro; }
    public boolean isAtivo() { return ativo; }

    public double finalizar() {
        this.dataDevolucao = LocalDate.now();
        this.ativo = false;
        livro.setDisponivel(true);
        return calcularMulta();
    }

    public double calcularMulta() {
        if (dataDevolucao == null) return 0;
        long atraso = ChronoUnit.DAYS.between(dataEmprestimo, dataDevolucao) - PRAZO_DIAS;
        return atraso > 0 ? atraso * MULTA_POR_DIA : 0;
    }

    @Override
    public String toString() {
        return "Empréstimo: " + livro + " | Usuário: " + usuario + " | Data: " + dataEmprestimo
                + (dataDevolucao != null ? " | Devolvido: " + dataDevolucao : " | Em aberto");
    }
}
