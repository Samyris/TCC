import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

public class Armazem implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private int id;
    private String nome;
    private String localizacao;
    private Map<Integer, Produto> produtos;
    private int proximoIdProduto;
    
    public Armazem(int id, String nome, String localizacao) {
        this.id = id;
        this.nome = nome;
        this.localizacao = localizacao;
        this.produtos = new HashMap<>();
        this.proximoIdProduto = 1;
    }
    
    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    
    public String getLocalizacao() { return localizacao; }
    public void setLocalizacao(String localizacao) { this.localizacao = localizacao; }
    
    public Map<Integer, Produto> getProdutos() { return produtos; }
    
    public int getProximoIdProduto() { return proximoIdProduto; }
    public void setProximoIdProduto(int proximoIdProduto) { this.proximoIdProduto = proximoIdProduto; }
    
    public void adicionarProduto(Produto produto) {
        produtos.put(produto.getId(), produto);
    }
    
    public void removerProduto(int idProduto) {
        produtos.remove(idProduto);
    }
    
    public Produto buscarProduto(int idProduto) {
        return produtos.get(idProduto);
    }
    
    @Override
    public String toString() {
        return String.format("ID: %d | Nome: %s | Localização: %s | Total de Produtos: %d",
                id, nome, localizacao, produtos.size());
    }
}