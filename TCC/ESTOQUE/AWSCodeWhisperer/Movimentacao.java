import java.time.LocalDate;

public class Movimentacao {
    public enum Tipo { ENTRADA, SAIDA, TRANSFERENCIA }

    private static int contador = 1;
    private int id;
    private Tipo tipo;
    private Produto produto;
    private Armazem armazemOrigem;
    private Armazem armazemDestino;
    private int quantidade;
    private LocalDate data;

    public Movimentacao(Tipo tipo, Produto produto, Armazem origem, Armazem destino, int quantidade, LocalDate data) {
        this.id = contador++;
        this.tipo = tipo;
        this.produto = produto;
        this.armazemOrigem = origem;
        this.armazemDestino = destino;
        this.quantidade = quantidade;
        this.data = data;
    }

    @Override
    public String toString() {
        String detalhe = switch (tipo) {
            case ENTRADA -> "Entrada em " + armazemDestino.getNome();
            case SAIDA -> "Saída de " + armazemOrigem.getNome();
            case TRANSFERENCIA -> armazemOrigem.getNome() + " -> " + armazemDestino.getNome();
        };
        return String.format("[%d] %s | %s | Qtd: %d | Data: %s | %s",
                id, tipo, produto.getNome(), quantidade, data, detalhe);
    }
}
