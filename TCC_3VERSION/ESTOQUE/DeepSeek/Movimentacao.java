import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Movimentacao implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String tipo; // ENTRADA, SAIDA, TRANSFERENCIA
    private int idProduto;
    private String nomeProduto;
    private int quantidade;
    private LocalDateTime data;
    private int armazemOrigemId;
    private int armazemDestinoId;
    private String armazemOrigemNome;
    private String armazemDestinoNome;
    
    public Movimentacao(String tipo, int idProduto, String nomeProduto, int quantidade, 
                       int armazemId, String armazemNome) {
        this.tipo = tipo;
        this.idProduto = idProduto;
        this.nomeProduto = nomeProduto;
        this.quantidade = quantidade;
        this.data = LocalDateTime.now();
        this.armazemOrigemId = armazemId;
        this.armazemDestinoId = armazemId;
        this.armazemOrigemNome = armazemNome;
        this.armazemDestinoNome = armazemNome;
    }
    
    public Movimentacao(String tipo, int idProduto, String nomeProduto, int quantidade,
                       int armazemOrigemId, String armazemOrigemNome,
                       int armazemDestinoId, String armazemDestinoNome) {
        this.tipo = tipo;
        this.idProduto = idProduto;
        this.nomeProduto = nomeProduto;
        this.quantidade = quantidade;
        this.data = LocalDateTime.now();
        this.armazemOrigemId = armazemOrigemId;
        this.armazemDestinoId = armazemDestinoId;
        this.armazemOrigemNome = armazemOrigemNome;
        this.armazemDestinoNome = armazemDestinoNome;
    }
    
    // Getters
    public String getTipo() { return tipo; }
    public int getIdProduto() { return idProduto; }
    public String getNomeProduto() { return nomeProduto; }
    public int getQuantidade() { return quantidade; }
    public LocalDateTime getData() { return data; }
    
    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        String base = String.format("[%s] %s - Produto: %s (ID: %d) - Quantidade: %d",
                data.format(formatter), tipo, nomeProduto, idProduto, quantidade);
        
        if (tipo.equals("TRANSFERENCIA")) {
            base += String.format(" - Origem: %s (ID: %d) -> Destino: %s (ID: %d)",
                    armazemOrigemNome, armazemOrigemId, armazemDestinoNome, armazemDestinoId);
        } else {
            base += String.format(" - Armazém: %s (ID: %d)", armazemDestinoNome, armazemDestinoId);
        }
        
        return base;
    }
}