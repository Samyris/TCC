package biblioteca.model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Emprestimo {
    private static int contador = 1;

    private int id;
    private String cpfUsuario;
    private String isbnLivro;
    private LocalDate dataEmprestimo;
    private LocalDate dataPrevistaDevolucao;
    private LocalDate dataDevolucaoReal;
    private StatusEmprestimo status;
    private double multa;

    public static final int DIAS_PRAZO = 14;
    public static final double MULTA_POR_DIA = 2.00;

    public enum StatusEmprestimo {
        ATIVO, DEVOLVIDO, ATRASADO
    }

    public Emprestimo(String cpfUsuario, String isbnLivro) {
        this.id = contador++;
        this.cpfUsuario = cpfUsuario;
        this.isbnLivro = isbnLivro;
        this.dataEmprestimo = LocalDate.now();
        this.dataPrevistaDevolucao = LocalDate.now().plusDays(DIAS_PRAZO);
        this.status = StatusEmprestimo.ATIVO;
        this.multa = 0.0;
    }

    public int getId() { return id; }
    public String getCpfUsuario() { return cpfUsuario; }
    public String getIsbnLivro() { return isbnLivro; }
    public LocalDate getDataEmprestimo() { return dataEmprestimo; }
    public LocalDate getDataPrevistaDevolucao() { return dataPrevistaDevolucao; }
    public LocalDate getDataDevolucaoReal() { return dataDevolucaoReal; }
    public StatusEmprestimo getStatus() { return status; }
    public double getMulta() { return multa; }

    public void setDataDevolucaoReal(LocalDate data) { this.dataDevolucaoReal = data; }
    public void setStatus(StatusEmprestimo status) { this.status = status; }
    public void setMulta(double multa) { this.multa = multa; }

    public void atualizarStatus() {
        if (status == StatusEmprestimo.ATIVO && LocalDate.now().isAfter(dataPrevistaDevolucao)) {
            this.status = StatusEmprestimo.ATRASADO;
        }
    }

    public double calcularMulta(LocalDate dataDevolucao) {
        if (dataDevolucao.isAfter(dataPrevistaDevolucao)) {
            long diasAtraso = ChronoUnit.DAYS.between(dataPrevistaDevolucao, dataDevolucao);
            return diasAtraso * MULTA_POR_DIA;
        }
        return 0.0;
    }

    public long getDiasAtraso() {
        LocalDate referencia = (dataDevolucaoReal != null) ? dataDevolucaoReal : LocalDate.now();
        if (referencia.isAfter(dataPrevistaDevolucao)) {
            return ChronoUnit.DAYS.between(dataPrevistaDevolucao, referencia);
        }
        return 0;
    }

    @Override
    public String toString() {
        return String.format(
            "  ID         : %d\n" +
            "  Usuário    : %s\n" +
            "  ISBN       : %s\n" +
            "  Empréstimo : %s\n" +
            "  Devolução  : %s (previsto)\n" +
            "  Status     : %s\n" +
            "  Multa      : R$ %.2f",
            id, cpfUsuario, isbnLivro, dataEmprestimo,
            dataPrevistaDevolucao, status,
            multa
        );
    }
}
