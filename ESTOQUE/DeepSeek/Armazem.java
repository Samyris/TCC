import java.io.Serializable;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

public class Armazem implements Serializable {
    private static final long serialVersionUID = 1L;
    private static AtomicInteger contadorId = new AtomicInteger(1);
    
    private int id;
    private String nome;
    private String localizacao;
    private Map<Integer, Produto> produtos;
    private List<Movimentacao> historicoMovimentacoes;
    
    public Armazem(String nome, String localizacao) {
        this.id = contadorId.getAndIncrement();
        this.nome = nome;
        this.localizacao = localizacao;
        this.produtos = new HashMap<>();
        this.historicoMovimentacoes = new ArrayList<>();
    }
    
    public int getId() { return id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getLocalizacao() { return localizacao; }
    public void setLocalizacao(String localizacao) { this.localizacao = localizacao; }
    public Map<Integer, Produto> getProdutos() { return produtos; }
    public List<Movimentacao> getHistoricoMovimentacoes() { return historicoMovimentacoes; }
    
    public void adicionarProduto(Produto produto) {
        if (produtos.containsKey(produto.getId())) {
            Produto existente = produtos.get(produto.getId());
            existente.setQuantidade(existente.getQuantidade() + produto.getQuantidade());
        } else {
            produtos.put(produto.getId(), produto);
        }
    }
    
    public boolean removerProduto(int idProduto) {
        return produtos.remove(idProduto) != null;
    }
    
    public Produto buscarProduto(int idProduto) {
        return produtos.get(idProduto);
    }
    
    public boolean atualizarProduto(int idProduto, Produto produtoAtualizado) {
        if (produtos.containsKey(idProduto)) {
            produtos.put(idProduto, produtoAtualizado);
            return true;
        }
        return false;
    }
    
    public void registrarEntrada(int idProduto, int quantidade) {
        Produto produto = produtos.get(idProduto);
        if (produto != null) {
            produto.setQuantidade(produto.getQuantidade() + quantidade);
            Movimentacao mov = new Movimentacao(idProduto, produto.getNome(), quantidade,
                    Movimentacao.TipoMovimentacao.ENTRADA, this.id, -1);
            historicoMovimentacoes.add(mov);
        }
    }
    
    public boolean registrarSaida(int idProduto, int quantidade) {
        Produto produto = produtos.get(idProduto);
        if (produto != null && produto.getQuantidade() >= quantidade) {
            produto.setQuantidade(produto.getQuantidade() - quantidade);
            Movimentacao mov = new Movimentacao(idProduto, produto.getNome(), quantidade,
                    Movimentacao.TipoMovimentacao.SAIDA, this.id, -1);
            historicoMovimentacoes.add(mov);
            return true;
        }
        return false;
    }
    
    public void adicionarMovimentacao(Movimentacao movimentacao) {
        historicoMovimentacoes.add(movimentacao);
    }
    
    public void exibirProdutos() {
        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto cadastrado neste armazém.");
        } else {
            System.out.println("\n=== PRODUTOS DO ARMAZÉM: " + nome + " ===");
            produtos.values().forEach(System.out::println);
        }
    }
    
    public void exibirHistorico() {
        if (historicoMovimentacoes.isEmpty()) {
            System.out.println("Nenhuma movimentação registrada neste armazém.");
        } else {
            System.out.println("\n=== HISTÓRICO DO ARMAZÉM: " + nome + " ===");
            historicoMovimentacoes.forEach(System.out::println);
        }
    }
    
    @Override
    public String toString() {
        return String.format("ID: %d | Nome: %s | Localização: %s | Produtos: %d",
                id, nome, localizacao, produtos.size());
    }
}