import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Emprestimo {
    private int id;
    private Usuario usuario;
    private Livro livro;
    private LocalDate dataEmprestimo;
    private LocalDate dataPrevistaDevolucao;
    private LocalDate dataDevolucao;
    private boolean ativo;
    private static final double MULTA_POR_DIA = 2.50;

    public Emprestimo(int id, Usuario usuario, Livro livro, int diasPrazo) {
        this.id = id;
        this.usuario = usuario;
        this.livro = livro;
        this.dataEmprestimo = LocalDate.now();
        this.dataPrevistaDevolucao = LocalDate.now().plusDays(diasPrazo);
        this.dataDevolucao = null;
        this.ativo = true;
    }

    public double calcularMulta() {
        LocalDate dataReferencia = (dataDevolucao != null) ? dataDevolucao : LocalDate.now();
        long diasAtraso = ChronoUnit.DAYS.between(dataPrevistaDevolucao, dataReferencia);
        if (diasAtraso > 0) {
            return diasAtraso * MULTA_POR_DIA;
        }
        return 0.0;
    }

    public long calcularDiasAtraso() {
        LocalDate dataReferencia = (dataDevolucao != null) ? dataDevolucao : LocalDate.now();
        long diasAtraso = ChronoUnit.DAYS.between(dataPrevistaDevolucao, dataReferencia);
        return Math.max(0, diasAtraso);
    }

    public void finalizar() {
        this.dataDevolucao = LocalDate.now();
        this.ativo = false;
        this.livro.setDisponivel(true);
    }

    // Getters
    public int getId() { return id; }
    public Usuario getUsuario() { return usuario; }
    public Livro getLivro() { return livro; }
    public LocalDate getDataEmprestimo() { return dataEmprestimo; }
    public LocalDate getDataPrevistaDevolucao() { return dataPrevistaDevolucao; }
    public LocalDate getDataDevolucao() { return dataDevolucao; }
    public boolean isAtivo() { return ativo; }
    public static double getMultaPorDia() { return MULTA_POR_DIA; }

    @Override
    public String toString() {
        String status = ativo ? "ATIVO" : "FINALIZADO";
        String devolucao = (dataDevolucao != null) ? dataDevolucao.toString() : "Pendente";
        double multa = calcularMulta();
        long atraso = calcularDiasAtraso();

        return String.format("| %-4d | %-20s | %-30s | %-12s | %-12s | %-12s | %-12s | R$ %-8.2f |",
                id,
                usuario.getNome().length() > 20 ? usuario.getNome().substring(0, 17) + "..." : usuario.getNome(),
                livro.getTitulo().length() > 30 ? livro.getTitulo().substring(0, 27) + "..." : livro.getTitulo(),
                dataEmprestimo, dataPrevistaDevolucao, devolucao,
                status + (atraso > 0 ? "(" + atraso + "d)" : ""),
                multa);
    }
}
