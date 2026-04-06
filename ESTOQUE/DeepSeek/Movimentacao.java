import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Movimentacao implements Serializable {
    private static final long serialVersionUID = 1L;
    
    public enum TipoMovimentacao {
        ENTRADA, SAIDA, TRANSFERENCIA_SAIDA, TRANSFERENCIA_ENTRADA
    }
    
    private int idProduto;
    private String nomeProduto;
    private int quantidade;
    private LocalDateTime data;
    private TipoMovimentacao tipo;
    private int armazemOrigem;
    private int armazemDestino;
    
    public Movimentacao(int idProduto, String nomeProduto, int quantidade, 
                        TipoMovimentacao tipo, int armazemOrigem, int armazemDestino) {
        this.idProduto = idProduto;
        this.nomeProduto = nomeProduto;
        this.quantidade = quantidade;
        this.data = LocalDateTime.now();
        this.tipo = tipo;
        this.armazemOrigem = armazemOrigem;
        this.armazemDestino = armazemDestino;
    }
    
    // Getters
    public int getIdProduto() { return idProduto; }
    public String getNomeProduto() { return nomeProduto; }
    public int getQuantidade() { return quantidade; }
    public LocalDateTime getData() { return data; }
    public TipoMovimentacao getTipo() { return tipo; }
    public int getArmazemOrigem() { return armazemOrigem; }
    public int getArmazemDestino() { return armazemDestino; }
    
    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        String tipoStr = "";
        switch (tipo) {
            case ENTRADA:
                tipoStr = "ENTRADA";
                break;
            case SAIDA:
                tipoStr = "SAÍDA";
                break;
            case TRANSFERENCIA_SAIDA:
                tipoStr = "TRANSFERÊNCIA (SAÍDA)";
                break;
            case TRANSFERENCIA_ENTRADA:
                tipoStr = "TRANSFERÊNCIA (ENTRADA)";
                break;
        }
        
        if (tipo == TipoMovimentacao.TRANSFERENCIA_SAIDA) {
            return String.format("[%s] %s - Produto: %s (ID: %d) | Quantidade: %d | Destino: Armazém %d",
                    data.format(formatter), tipoStr, nomeProduto, idProduto, quantidade, armazemDestino);
        } else if (tipo == TipoMovimentacao.TRANSFERENCIA_ENTRADA) {
            return String.format("[%s] %s - Produto: %s (ID: %d) | Quantidade: %d | Origem: Armazém %d",
                    data.format(formatter), tipoStr, nomeProduto, idProduto, quantidade, armazemOrigem);
        } else {
            return String.format("[%s] %s - Produto: %s (ID: %d) | Quantidade: %d",
                    data.format(formatter), tipoStr, nomeProduto, idProduto, quantidade);
        }
    }
}