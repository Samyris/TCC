import java.util.*;

public class ProdutoService {
    private final Map<Integer, Produto> produtos = new HashMap<>();
    private int nextId = 1;

    public Produto registrarProduto(String nome, String descricao, double preco, int quantidade) {
        Produto p = new Produto(nextId++, nome, descricao, preco, quantidade);
        produtos.put(p.getId(), p);
        return p;
    }

    public List<Produto> listarProdutos() {
        return new ArrayList<>(produtos.values());
    }

    public Produto atualizarProduto(int id, String nome, String descricao, double preco, int quantidade) {
        Produto p = produtos.get(id);
        if (p != null) {
            p.setNome(nome);
            p.setDescricao(descricao);
            p.setPreco(preco);
            p.setQuantidade(quantidade);
        }
        return p;
    }

    public void excluirProduto(int id) {
        produtos.remove(id);
    }
}
