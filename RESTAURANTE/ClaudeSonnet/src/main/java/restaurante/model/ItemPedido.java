package restaurante.model;

public class ItemPedido {
    private Alimento alimento;
    private int quantidade;
    private String observacao;

    public ItemPedido(Alimento alimento, int quantidade, String observacao) {
        this.alimento = alimento;
        this.quantidade = quantidade;
        this.observacao = observacao;
    }

    public double getSubtotal() {
        return alimento.getPreco() * quantidade;
    }

    public Alimento getAlimento() { return alimento; }
    public int getQuantidade() { return quantidade; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }
    public String getObservacao() { return observacao; }
    public void setObservacao(String observacao) { this.observacao = observacao; }

    @Override
    public String toString() {
        String obs = (observacao != null && !observacao.isEmpty()) ? " [Obs: " + observacao + "]" : "";
        return String.format("  %-25s x%d  R$ %6.2f%s",
                alimento.getNome(), quantidade, getSubtotal(), obs);
    }
}
