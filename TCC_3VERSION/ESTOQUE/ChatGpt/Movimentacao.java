import java.time.LocalDateTime;

public class Movimentacao {
    private String tipo;
    private int produtoId;
    private int quantidade;
    private LocalDateTime data;

    public Movimentacao(String tipo, int produtoId, int quantidade) {
        this.tipo = tipo;
        this.produtoId = produtoId;
        this.quantidade = quantidade;
        this.data = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return tipo + " | Produto: " + produtoId + 
               " | Qtd: " + quantidade + 
               " | Data: " + data;
    }
}