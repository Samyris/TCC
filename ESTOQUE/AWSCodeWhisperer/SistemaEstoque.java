import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class SistemaEstoque {
    private List<Armazem> armazens = new ArrayList<>();
    private List<Produto> produtos = new ArrayList<>();
    private List<EstoqueArmazem> estoques = new ArrayList<>();
    private List<Movimentacao> movimentacoes = new ArrayList<>();

    // ── Armazém ──────────────────────────────────────────────────────────────

    public Armazem criarArmazem(String nome, String localizacao) {
        Armazem a = new Armazem(nome, localizacao);
        armazens.add(a);
        return a;
    }

    public List<Armazem> listarArmazens() { return armazens; }

    public Optional<Armazem> buscarArmazem(int id) {
        return armazens.stream().filter(a -> a.getId() == id).findFirst();
    }

    public boolean atualizarArmazem(int id, String nome, String localizacao) {
        return buscarArmazem(id).map(a -> {
            a.setNome(nome);
            a.setLocalizacao(localizacao);
            return true;
        }).orElse(false);
    }

    public boolean excluirArmazem(int id) {
        return armazens.removeIf(a -> a.getId() == id);
    }

    // ── Produto ───────────────────────────────────────────────────────────────

    public Produto registrarProduto(String nome, String descricao, double preco) {
        Produto p = new Produto(nome, descricao, preco);
        produtos.add(p);
        return p;
    }

    public List<Produto> listarProdutos() { return produtos; }

    public Optional<Produto> buscarProduto(int id) {
        return produtos.stream().filter(p -> p.getId() == id).findFirst();
    }

    public boolean atualizarProduto(int id, String nome, String descricao, double preco) {
        return buscarProduto(id).map(p -> {
            p.setNome(nome);
            p.setDescricao(descricao);
            p.setPreco(preco);
            return true;
        }).orElse(false);
    }

    public boolean excluirProduto(int id) {
        return produtos.removeIf(p -> p.getId() == id);
    }

    // ── Estoque ───────────────────────────────────────────────────────────────

    private EstoqueArmazem getOuCriarEstoque(Armazem armazem, Produto produto) {
        return estoques.stream()
                .filter(e -> e.getArmazem() == armazem && e.getProduto() == produto)
                .findFirst()
                .orElseGet(() -> {
                    EstoqueArmazem novo = new EstoqueArmazem(armazem, produto, 0);
                    estoques.add(novo);
                    return novo;
                });
    }

    public String registrarEntrada(int armazemId, int produtoId, int quantidade, LocalDate data) {
        Armazem armazem = buscarArmazem(armazemId).orElse(null);
        Produto produto = buscarProduto(produtoId).orElse(null);
        if (armazem == null || produto == null) return "Armazém ou produto não encontrado.";
        if (quantidade <= 0) return "Quantidade deve ser positiva.";

        EstoqueArmazem estoque = getOuCriarEstoque(armazem, produto);
        estoque.setQuantidade(estoque.getQuantidade() + quantidade);
        movimentacoes.add(new Movimentacao(Movimentacao.Tipo.ENTRADA, produto, null, armazem, quantidade, data));
        return "Entrada registrada. Novo estoque: " + estoque.getQuantidade();
    }

    public String registrarSaida(int armazemId, int produtoId, int quantidade, LocalDate data) {
        Armazem armazem = buscarArmazem(armazemId).orElse(null);
        Produto produto = buscarProduto(produtoId).orElse(null);
        if (armazem == null || produto == null) return "Armazém ou produto não encontrado.";

        EstoqueArmazem estoque = getOuCriarEstoque(armazem, produto);
        if (estoque.getQuantidade() < quantidade) return "Estoque insuficiente. Disponível: " + estoque.getQuantidade();

        estoque.setQuantidade(estoque.getQuantidade() - quantidade);
        movimentacoes.add(new Movimentacao(Movimentacao.Tipo.SAIDA, produto, armazem, null, quantidade, data));
        return "Saída registrada. Novo estoque: " + estoque.getQuantidade();
    }

    public String transferirProduto(int origemId, int destinoId, int produtoId, int quantidade, LocalDate data) {
        if (origemId == destinoId) return "Origem e destino não podem ser iguais.";
        Armazem origem = buscarArmazem(origemId).orElse(null);
        Armazem destino = buscarArmazem(destinoId).orElse(null);
        Produto produto = buscarProduto(produtoId).orElse(null);
        if (origem == null || destino == null || produto == null) return "Armazém ou produto não encontrado.";

        EstoqueArmazem estoqueOrigem = getOuCriarEstoque(origem, produto);
        if (estoqueOrigem.getQuantidade() < quantidade) return "Estoque insuficiente na origem. Disponível: " + estoqueOrigem.getQuantidade();

        estoqueOrigem.setQuantidade(estoqueOrigem.getQuantidade() - quantidade);
        getOuCriarEstoque(destino, produto).setQuantidade(getOuCriarEstoque(destino, produto).getQuantidade() + quantidade);
        movimentacoes.add(new Movimentacao(Movimentacao.Tipo.TRANSFERENCIA, produto, origem, destino, quantidade, data));
        return "Transferência realizada com sucesso.";
    }

    public List<EstoqueArmazem> listarEstoques() { return estoques; }

    public List<Movimentacao> listarMovimentacoes() { return movimentacoes; }
}
