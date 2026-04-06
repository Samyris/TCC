import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Emprestimo {
    private static int contadorId = 1;

    private int id;
    private Usuario usuario;
    private Livro livro;
    private LocalDate dataEmprestimo;
    private LocalDate dataPrevistaDevolucao;
    private LocalDate dataDevolucaoReal;
    private boolean finalizado;

    private static final double MULTA_POR_DIA = 2.50;
    private static final int PRAZO_DIAS = 14;

    public Emprestimo(Usuario usuario, Livro livro) {
        this.id = contadorId++;
        this.usuario = usuario;
        this.livro = livro;
        this.dataEmprestimo = LocalDate.now();
        this.dataPrevistaDevolucao = dataEmprestimo.plusDays(PRAZO_DIAS);
        this.finalizado = false;
    }

    public void finalizar() {
        this.dataDevolucaoReal = LocalDate.now();
        this.finalizado = true;
    }

    public double calcularMulta() {
        if (dataDevolucaoReal == null) return 0.0;
        long diasAtraso = ChronoUnit.DAYS.between(dataPrevistaDevolucao, dataDevolucaoReal);
        return diasAtraso > 0 ? diasAtraso * MULTA_POR_DIA : 0.0;
    }

    public boolean isAtrasado() {
        LocalDate referencia = finalizado ? dataDevolucaoReal : LocalDate.now();
        return referencia.isAfter(dataPrevistaDevolucao);
    }

    public long getDiasAtraso() {
        LocalDate referencia = finalizado ? dataDevolucaoReal : LocalDate.now();
        long dias = ChronoUnit.DAYS.between(dataPrevistaDevolucao, referencia);
        return dias > 0 ? dias : 0;
    }

    public int getId() { return id; }
    public Usuario getUsuario() { return usuario; }
    public Livro getLivro() { return livro; }
    public LocalDate getDataEmprestimo() { return dataEmprestimo; }
    public LocalDate getDataPrevistaDevolucao() { return dataPrevistaDevolucao; }
    public LocalDate getDataDevolucaoReal() { return dataDevolucaoReal; }
    public boolean isFinalizado() { return finalizado; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("┌─────────────────────────────────────────\n");
        sb.append(String.format("│ Empréstimo #%-28d\n", id));
        sb.append("├─────────────────────────────────────────\n");
        sb.append(String.format("│ Usuário  : %s\n", usuario.getNome()));
        sb.append(String.format("│ CPF      : %s\n", usuario.getCpf()));
        sb.append(String.format("│ Livro    : %s\n", livro.getTitulo()));
        sb.append(String.format("│ ISBN     : %s\n", livro.getIsbn()));
        sb.append(String.format("│ Retirada : %s\n", dataEmprestimo));
        sb.append(String.format("│ Devolução: %s (prevista)\n", dataPrevistaDevolucao));

        if (finalizado) {
            sb.append(String.format("│ Devolvido: %s (real)\n", dataDevolucaoReal));
            double multa = calcularMulta();
            if (multa > 0) {
                sb.append(String.format("│ ⚠ Multa  : R$ %.2f (%d dias de atraso)\n", multa, getDiasAtraso()));
            } else {
                sb.append("│ ✔ Devolvido no prazo — sem multa\n");
            }
            sb.append("│ Status   : FINALIZADO\n");
        } else {
            if (isAtrasado()) {
                sb.append(String.format("│ ⚠ ATRASADO — %d dia(s) | Multa atual: R$ %.2f\n",
                        getDiasAtraso(), getDiasAtraso() * MULTA_POR_DIA));
            } else {
                sb.append("│ Status   : EM ANDAMENTO\n");
            }
        }

        sb.append("└─────────────────────────────────────────");
        return sb.toString();
    }
}
