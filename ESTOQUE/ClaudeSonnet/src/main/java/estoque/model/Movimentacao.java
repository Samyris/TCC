package estoque.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Movimentacao {
    public enum Tipo { ENTRADA, SAIDA, TRANSFERENCIA }

    private int id;
    private Tipo tipo;
    private int produtoId;
    private int armazemOrigemId;   // -1 se não aplicável
    private int armazemDestinoId;  // -1 se não aplicável
    private int quantidade;
    private LocalDateTime dataHora;
    private String observacao;

    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public Movimentacao(int id, Tipo tipo, int produtoId,
                        int armazemOrigemId, int armazemDestinoId,
                        int quantidade, String observacao) {
        this.id = id;
        this.tipo = tipo;
        this.produtoId = produtoId;
        this.armazemOrigemId = armazemOrigemId;
        this.armazemDestinoId = armazemDestinoId;
        this.quantidade = quantidade;
        this.dataHora = LocalDateTime.now();
        this.observacao = observacao;
    }

    public int getId() { return id; }
    public Tipo getTipo() { return tipo; }
    public int getProdutoId() { return produtoId; }
    public int getArmazemOrigemId() { return armazemOrigemId; }
    public int getArmazemDestinoId() { return armazemDestinoId; }
    public int getQuantidade() { return quantidade; }
    public LocalDateTime getDataHora() { return dataHora; }
    public String getObservacao() { return observacao; }

    public String getDataHoraFormatada() {
        return dataHora.format(FMT);
    }

    @Override
    public String toString() {
        return String.format("#%d | %-14s | Prod#%d | Qtd: %4d | %s | %s",
                id, tipo.name(), produtoId, quantidade, getDataHoraFormatada(), observacao);
    }
}
