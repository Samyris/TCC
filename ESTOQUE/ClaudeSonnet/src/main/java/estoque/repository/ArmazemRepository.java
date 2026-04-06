package estoque.repository;

import estoque.model.Armazem;
import java.util.*;

public class ArmazemRepository {
    private final Map<Integer, Armazem> armazens = new LinkedHashMap<>();
    private int nextId = 1;

    public Armazem criar(String nome, String localizacao) {
        Armazem a = new Armazem(nextId++, nome, localizacao);
        armazens.put(a.getId(), a);
        return a;
    }

    public Optional<Armazem> buscarPorId(int id) {
        return Optional.ofNullable(armazens.get(id));
    }

    public List<Armazem> listarTodos() {
        return new ArrayList<>(armazens.values());
    }

    public boolean atualizar(int id, String nome, String localizacao) {
        Armazem a = armazens.get(id);
        if (a == null) return false;
        if (nome != null && !nome.isBlank()) a.setNome(nome);
        if (localizacao != null && !localizacao.isBlank()) a.setLocalizacao(localizacao);
        return true;
    }

    public boolean excluir(int id) {
        return armazens.remove(id) != null;
    }

    public boolean existeProdutoEmAlgumArmazem(int produtoId) {
        return armazens.values().stream()
                .anyMatch(a -> a.getQuantidadeProduto(produtoId) > 0);
    }

    public int totalProdutoEmTodosArmazens(int produtoId) {
        return armazens.values().stream()
                .mapToInt(a -> a.getQuantidadeProduto(produtoId))
                .sum();
    }
}
