import java.io.Serializable;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class Armazem implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private int id;
    private String nome;
    private String localizacao;
    private Map<Integer, Produto> produtos;
    private List<Movimentacao> movimentacoes;
    
    public Armazem(int id, String nome, String localizacao) {
        this.id = id;
        this.nome = nome;
        this.localizacao = localizacao;
        this.produtos = new ConcurrentHashMap<>();
        this.movimentacoes = new ArrayList<>();
    }
    
    public void adicionarProduto(Produto produto) {
        produtos.put(produto.getId(), produto);
    }
    
    public void removerProduto(int idProduto) {
        produtos.remove(idProduto);
    }
    
    public Produto buscarProduto(int idProduto) {
        return produtos.get(idProduto);
    }
    
    public void atualizarProduto(Produto produto) {
        if (produtos.containsKey(produto.getId())) {
            produtos.put(produto.getId(), produto);
        }
    }
    
    public void registrarMovimentacao(Movimentacao movimentacao) {
        movimentacoes.add(movimentacao);
    }
    
    public List<Movimentacao> getMovimentacoes() {
        return new ArrayList<>(movimentacoes);
    }
    
    public Collection<Produto> listarProdutos() {
        return produtos.values();
    }
    
    // Getters e Setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getNome() {
        return nome;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public String getLocalizacao() {
        return localizacao;
    }
    
    public void setLocalizacao(String localizacao) {
        this.localizacao = localizacao;
    }
    
    public Map<Integer, Produto> getProdutos() {
        return produtos;
    }
    
    @Override
    public String toString() {
        return String.format("ID: %d | Nome: %s | Localização: %s | Total de Produtos: %d",
                id, nome, localizacao, produtos.size());
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Armazem armazem = (Armazem) o;
        return id == armazem.id;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}