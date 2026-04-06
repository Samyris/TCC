
public class ItemPedido {
    private Alimento alimento;
    private int quantidade;
    private double subtotal;
    
    public ItemPedido(Alimento alimento, int quantidade) {
        this.alimento = alimento;
        this.quantidade = quantidade;
        this.subtotal = alimento.getPreco() * quantidade;
    }
    
    // Getters e Setters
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
        return String.format("  %d x %s = R$ %.2f", quantidade, alimento.getNome(), subtotal);
    }
}