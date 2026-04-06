import java.time.LocalDate;

public class Movimentacao {
    private int produtoId;
    private int armazemId;
    private int quantidade;
    private LocalDate data;
    private String tipo; // "ENTRADA", "SAIDA", "TRANSFERENCIA"

    public Movimentacao(int produtoId, int armazemId, int quantidade, LocalDate data, String tipo) {
        this.produtoId = produtoId;
        this.armazemId = armazemId;
        this.quantidade = quantidade;
        this.data = data;
        this.tipo = tipo;
    }

    @Override
    public String toString() {
        return "Movimentacao [produtoId=" + produtoId + ", armazemId=" + armazemId +
               ", quantidade=" + quantidade + ", data=" + data + ", tipo=" + tipo + "]";
    }
}
