public class ItemPedido {
    private Alimento alimento;
    private int quantidade;

    public ItemPedido(Alimento alimento, int quantidade) {
        this.alimento = alimento;
        this.quantidade = quantidade;
    }

    public Alimento getAlimento() { return alimento; }
    public int getQuantidade() { return quantidade; }
    public double getSubtotal() { return alimento.getPreco() * quantidade; }

    @Override
    public String toString() {
        return String.format("  %dx %s = R$ %.2f", quantidade, alimento.getNome(), getSubtotal());
    }
}
