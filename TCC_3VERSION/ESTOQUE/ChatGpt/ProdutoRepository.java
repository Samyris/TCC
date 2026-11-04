
import java.util.*;

public class ProdutoRepository {
    private Map<Integer, Produto> produtos = new HashMap<>();
    private int sequence = 1;

    public Produto salvar(String nome, String descricao, double preco) {
        Produto p = new Produto(sequence++, nome, descricao, preco);
        produtos.put(p.getId(), p);
        return p;
    }

    public Collection<Produto> listar() {
        return produtos.values();
    }

    public Produto buscar(int id) {
        return produtos.get(id);
    }

    public void deletar(int id) {
        produtos.remove(id);
    }
}