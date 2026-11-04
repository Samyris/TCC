import java.time.LocalDate;

public class Movimentacao {
    private String tipo; // entrada, saída, transferência
    private Produto produto;
    private int quantidade;
    private LocalDate data;
    private Armazem origem;
    private Armazem destino;

    public Movimentacao(String tipo, Produto produto, int quantidade, LocalDate data,
                        Armazem origem, Armazem destino) {
        this.tipo = tipo;
        this.produto = produto;
        this.quantidade = quantidade;
        this.data = data;
        this.origem = origem;
        this.destino = destino;
    }

    @Override
    public String toString() {
        return "Movimentacao [tipo=" + tipo + ", produto=" + produto.getNome() +
               ", quantidade=" + quantidade + ", data=" + data +
               ", origem=" + (origem != null ? origem.getNome() : "-") +
               ", destino=" + (destino != null ? destino.getNome() : "-") + "]";
    }
}
