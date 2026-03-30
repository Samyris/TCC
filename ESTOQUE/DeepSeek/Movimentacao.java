import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

public class Movimentacao implements Serializable {
    private static final long serialVersionUID = 1L;
    private static int contador = 0;
    
    private int id;
    private TipoMovimentacao tipo;
    private Produto produto;
    private int quantidade;
    private LocalDateTime data;
    private Armazem origem;
    private Armazem destino;
    
    public Movimentacao(TipoMovimentacao tipo, Produto produto, int quantidade, Armazem origem) {
        this.id = ++contador;
        this.tipo = tipo;
        this.produto = produto;
        this.quantidade = quantidade;
        this.data = LocalDateTime.now();
        this.origem = origem;
        this.destino = null;
    }
    
    public Movimentacao(TipoMovimentacao tipo, Produto produto, int quantidade, 
                        Armazem origem, Armazem destino) {
        this.id = ++contador;
        this.tipo = tipo;
        this.produto = produto;
        this.quantidade = quantidade;
        this.data = LocalDateTime.now();
        this.origem = origem;
        this.destino = destino;
    }
    
    public enum TipoMovimentacao {
        ENTRADA("Entrada"),
        SAIDA("Saída"),
        TRANSFERENCIA("Transferência");
        
        private String descricao;
        
        TipoMovimentacao(String descricao) {
            this.descricao = descricao;
        }
        
        public String getDescricao() {
            return descricao;
        }
    }
    
    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("ID: %d | Tipo: %s | Produto: %s | Quantidade: %d | Data: %s",
                id, tipo.getDescricao(), produto.getNome(), quantidade, data.format(formatter)));
        
        if (tipo == TipoMovimentacao.TRANSFERENCIA && destino != null) {
            sb.append(String.format(" | Origem: %s | Destino: %s", origem.getNome(), destino.getNome()));
        } else if (origem != null) {
            sb.append(String.format(" | Armazém: %s", origem.getNome()));
        }
        
        return sb.toString();
    }
    
    // Getters
    public int getId() {
        return id;
    }
    
    public TipoMovimentacao getTipo() {
        return tipo;
    }
    
    public Produto getProduto() {
        return produto;
    }
    
    public int getQuantidade() {
        return quantidade;
    }
    
    public LocalDateTime getData() {
        return data;
    }
    
    public Armazem getOrigem() {
        return origem;
    }
    
    public Armazem getDestino() {
        return destino;
    }
}