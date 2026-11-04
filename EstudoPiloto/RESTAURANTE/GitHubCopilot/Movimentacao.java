import java.util.Date;

public class Movimentacao {
    private int id;
    private String tipo; // entrada, saída, transferência
    private Produto produto;
    private Armazem armazem;
    private int quantidade;
    private Date data;

    public Movimentacao(int id, String tipo, Produto produto, Armazem armazem, int quantidade, Date data) {
        this.id = id;
        this.tipo = tipo;
        this.produto = produto;
        this.armazem = armazem;
        this.quantidade = quantidade;
        this.data = data;
    }

    @Override
    public String toString() {
        return "Movimentacao [id=" + id + ", tipo=" + tipo + ", produto=" + produto.getNome() +
               ", armazem=" + armazem.getNome() + ", quantidade=" + quantidade + ", data=" + data + "]";
    }
}
