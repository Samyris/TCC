// ========== MODELOS ==========

// Alimento.java


// ItemPedido.java
import java.io.Serializable;

public class ItemPedido implements Serializable {
    private static final long serialVersionUID = 1L;
    private Alimento alimento;
    private int quantidade;
    private double subtotal;
    
    public ItemPedido(Alimento alimento, int quantidade) {
        this.alimento = alimento;
        this.quantidade = quantidade;
        this.subtotal = alimento.getPreco() * quantidade;
    }
    
    public Alimento getAlimento() { return alimento; }
    public void setAlimento(Alimento alimento) { this.alimento = alimento; }
    public int getQuantidade() { return quantidade; }
    public void setQuantidade(int quantidade) { 
        this.quantidade = quantidade;
        this.subtotal = alimento.getPreco() * quantidade;
    }
    public double getSubtotal() { return subtotal; }
    
    @Override
    public String toString() {
        return String.format("%s x%d - R$ %.2f", alimento.getNome(), quantidade, subtotal);
    }
}



