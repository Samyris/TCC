public class ItemPedido {
    private Alimento alimento;
    private int quantidade;
    private String observacao;

    public ItemPedido(Alimento alimento, int quantidade, String observacao) {
        this.alimento = alimento;
        this.quantidade = quantidade;
        this.observacao = observacao;
    }

    public Alimento getAlimento() { return alimento; }
    public int getQuantidade() { return quantidade; }
    public String getObservacao() { return observacao; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }

    public double getSubtotal() {
        return alimento.getPreco() * quantidade;
    }

    @Override
    public String toString() {
        String obs = (observacao != null && !observacao.isBlank()) ? "  [Obs: " + observacao + "]" : "";
        return String.format("  %-25s x%d  R$ %6.2f%s",
                alimento.getNome(), quantidade, getSubtotal(), obs);
    }
}
