import java.time.LocalDate;

public class Movimentacao {
    public enum Tipo { ENTRADA, SAIDA, TRANSFERENCIA }

    private Tipo tipo;
    private Produto produto;
    private Armazem armazemOrigem;
    private Armazem armazemDestino;
    private int quantidade;
    private LocalDate data;

    public Movimentacao(Tipo tipo, Produto produto, Armazem origem, Armazem destino, int quantidade, LocalDate data) {
        this.tipo = tipo;
        this.produto = produto;
        this.armazemOrigem = origem;
        this.armazemDestino = destino;
        this.quantidade = quantidade;
        this.data = data;
    }

    @Override
    public String toString() {
        String base = String.format("[%s] %s | Qtd: %d | Data: %s", tipo, produto.getNome(), quantidade, data);
        if (tipo == Tipo.TRANSFERENCIA)
            return base + String.format(" | De: %s -> Para: %s", armazemOrigem.getNome(), armazemDestino.getNome());
        if (tipo == Tipo.ENTRADA)
            return base + " | Armazém: " + armazemDestino.getNome();
        return base + " | Armazém: " + armazemOrigem.getNome();
    }
}
