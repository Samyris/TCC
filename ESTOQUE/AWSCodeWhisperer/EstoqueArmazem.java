public class EstoqueArmazem {
    private Armazem armazem;
    private Produto produto;
    private int quantidade;

    public EstoqueArmazem(Armazem armazem, Produto produto, int quantidade) {
        this.armazem = armazem;
        this.produto = produto;
        this.quantidade = quantidade;
    }

    public Armazem getArmazem() { return armazem; }
    public Produto getProduto() { return produto; }
    public int getQuantidade() { return quantidade; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }

    @Override
    public String toString() {
        return String.format("Armazém: %-20s | Produto: %-20s | Qtd: %d",
                armazem.getNome(), produto.getNome(), quantidade);
    }
}
