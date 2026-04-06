package estoque.repository;

import estoque.model.Produto;
import java.util.*;

public class ProdutoRepository {
    private final Map<Integer, Produto> produtos = new LinkedHashMap<>();
    private int nextId = 1;

    public Produto criar(String nome, String descricao, double preco) {
        Produto p = new Produto(nextId++, nome, descricao, preco);
        produtos.put(p.getId(), p);
        return p;
    }

    public Optional<Produto> buscarPorId(int id) {
        return Optional.ofNullable(produtos.get(id));
    }

    public List<Produto> listarTodos() {
        return new ArrayList<>(produtos.values());
    }

    public boolean atualizar(int id, String nome, String descricao, Double preco) {
        Produto p = produtos.get(id);
        if (p == null) return false;
        if (nome != null && !nome.isBlank()) p.setNome(nome);
        if (descricao != null && !descricao.isBlank()) p.setDescricao(descricao);
        if (preco != null && preco > 0) p.setPreco(preco);
        return true;
    }

    public boolean excluir(int id) {
        return produtos.remove(id) != null;
    }

    public boolean existe(int id) {
        return produtos.containsKey(id);
    }
}
