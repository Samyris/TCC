import java.util.*;

public class SistemaEstoque {
    private Map<Integer, Armazem> armazens = new HashMap<>();
    private Map<Integer, Produto> produtos = new HashMap<>();
    private List<Movimentacao> movimentacoes = new ArrayList<>();

    // CRUD Armazém
    public void criarArmazem(int id, String nome, String localizacao) {
        armazens.put(id, new Armazem(id, nome, localizacao));
    }

    public void visualizarArmazens() {
        armazens.values().forEach(System.out::println);
    }

    public void atualizarArmazem(int id, String nome, String localizacao) {
        Armazem a = armazens.get(id);
        if (a != null) {
            a.setNome(nome);
            a.setLocalizacao(localizacao);
        }
    }

    public void excluirArmazem(int id) {
        armazens.remove(id);
    }

    // CRUD Produto
    public void registrarProduto(int id, String nome, String descricao, double preco, int quantidade) {
        produtos.put(id, new Produto(id, nome, descricao, preco, quantidade));
    }

    public void atualizarProduto(int id, String nome, String descricao, double preco, int quantidade) {
        Produto p = produtos.get(id);
        if (p != null) {
            p.setNome(nome);
            p.setDescricao(descricao);
            p.setPreco(preco);
            p.setQuantidade(quantidade);
        }
    }

    public void excluirProduto(int id) {
        produtos.remove(id);
    }

    // Movimentações
    public void entradaProduto(int produtoId, int armazemId, int quantidade) {
        Produto p = produtos.get(produtoId);
        Armazem a = armazens.get(armazemId);
        if (p != null && a != null) {
            p.setQuantidade(p.getQuantidade() + quantidade);
            movimentacoes.add(new Movimentacao(p, null, a, quantidade, "Entrada"));
        }
    }

    public void saidaProduto(int produtoId, int armazemId, int quantidade) {
        Produto p = produtos.get(produtoId);
        Armazem a = armazens.get(armazemId);
        if (p != null && a != null && p.getQuantidade() >= quantidade) {
            p.setQuantidade(p.getQuantidade() - quantidade);
            movimentacoes.add(new Movimentacao(p, a, null, quantidade, "Saída"));
        }
    }

    public void transferenciaProduto(int produtoId, int origemId, int destinoId, int quantidade) {
        Produto p = produtos.get(produtoId);
        Armazem origem = armazens.get(origemId);
        Armazem destino = armazens.get(destinoId);
        if (p != null && origem != null && destino != null && p.getQuantidade() >= quantidade) {
            p.setQuantidade(p.getQuantidade() - quantidade);
            movimentacoes.add(new Movimentacao(p, origem, destino, quantidade, "Transferência"));
        }
    }

    public void visualizarMovimentacoes() {
        movimentacoes.forEach(System.out::println);
    }
}
