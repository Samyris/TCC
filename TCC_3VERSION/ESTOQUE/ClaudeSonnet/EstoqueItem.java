public class EstoqueItem {
    private Produto produto;
    private int quantidade;

    public EstoqueItem(Produto produto, int quantidade) {
        this.produto = produto;
        this.quantidade = quantidade;
    }

    public Produto getProduto() { return produto; }
    public int getQuantidade() { return quantidade; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }

    @Override
    public String toString() {
        return String.format("  Produto: %-20s | Qtd: %5d | Preco: R$%8.2f | Subtotal: R$%10.2f",
                produto.getNome(), quantidade, produto.getPreco(), quantidade * produto.getPreco());
    }
}
