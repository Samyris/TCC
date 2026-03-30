import java.time.LocalDate;

public class Movimentacao {
    private Produto produto;
    private Armazem armazemOrigem;
    private Armazem armazemDestino;
    private int quantidade;
    private LocalDate data;
    private String tipo; // Entrada, Saída, Transferência

    public Movimentacao(Produto produto, Armazem origem, Armazem destino, int quantidade, String tipo) {
        this.produto = produto;
        this.armazemOrigem = origem;
        this.armazemDestino = destino;
        this.quantidade = quantidade;
        this.data = LocalDate.now();
        this.tipo = tipo;
    }

    @Override
    public String toString() {
        return "Movimentacao [produto=" + produto.getNome() + ", tipo=" + tipo +
               ", quantidade=" + quantidade + ", data=" + data + "]";
    }
}
