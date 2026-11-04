import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Movimentacao {
    public enum Tipo { ENTRADA, SAIDA, TRANSFERENCIA }

    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private int id;
    private Tipo tipo;
    private Produto produto;
    private int quantidade;
    private LocalDateTime data;
    private Armazem armazemOrigem;
    private Armazem armazemDestino;

    // Entrada ou Saída
    public Movimentacao(int id, Tipo tipo, Produto produto, int quantidade, Armazem armazem) {
        this.id = id;
        this.tipo = tipo;
        this.produto = produto;
        this.quantidade = quantidade;
        this.data = LocalDateTime.now();
        if (tipo == Tipo.ENTRADA) this.armazemDestino = armazem;
        else this.armazemOrigem = armazem;
    }

    // Transferência
    public Movimentacao(int id, Produto produto, int quantidade, Armazem origem, Armazem destino) {
        this.id = id;
        this.tipo = Tipo.TRANSFERENCIA;
        this.produto = produto;
        this.quantidade = quantidade;
        this.data = LocalDateTime.now();
        this.armazemOrigem = origem;
        this.armazemDestino = destino;
    }

    @Override
    public String toString() {
        String tipoStr = tipo == Tipo.ENTRADA ? "[ENTRADA    ]" :
                         tipo == Tipo.SAIDA   ? "[SAIDA      ]" : "[TRANSFERENCIA]";
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("  ID: %d | %s | Data: %s | Produto: %-15s | Qtd: %d",
                id, tipoStr, data.format(FMT), produto.getNome(), quantidade));
        if (tipo == Tipo.ENTRADA)
            sb.append(" | Destino: ").append(armazemDestino.getNome());
        else if (tipo == Tipo.SAIDA)
            sb.append(" | Origem: ").append(armazemOrigem.getNome());
        else
            sb.append(" | Origem: ").append(armazemOrigem.getNome())
              .append(" -> Destino: ").append(armazemDestino.getNome());
        return sb.toString();
    }
}
