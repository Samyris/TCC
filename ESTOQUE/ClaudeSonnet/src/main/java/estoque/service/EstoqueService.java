package estoque.service;

import estoque.model.*;
import estoque.repository.*;
import java.util.List;
import java.util.Optional;

public class EstoqueService {

    private final ArmazemRepository armazemRepo;
    private final ProdutoRepository produtoRepo;
    private final MovimentacaoRepository movimentacaoRepo;

    public EstoqueService() {
        this.armazemRepo = new ArmazemRepository();
        this.produtoRepo = new ProdutoRepository();
        this.movimentacaoRepo = new MovimentacaoRepository();
    }

    // ─── ARMAZÉNS ────────────────────────────────────────────────────────────

    public Armazem criarArmazem(String nome, String localizacao) {
        validarNaoVazio(nome, "Nome do armazém");
        validarNaoVazio(localizacao, "Localização do armazém");
        return armazemRepo.criar(nome, localizacao);
    }

    public List<Armazem> listarArmazens() {
        return armazemRepo.listarTodos();
    }

    public Optional<Armazem> buscarArmazem(int id) {
        return armazemRepo.buscarPorId(id);
    }

    public void atualizarArmazem(int id, String nome, String localizacao) {
        if (!armazemRepo.atualizar(id, nome, localizacao)) {
            throw new IllegalArgumentException("Armazém #" + id + " não encontrado.");
        }
    }

    public void excluirArmazem(int id) {
        Optional<Armazem> opt = armazemRepo.buscarPorId(id);
        if (opt.isEmpty()) throw new IllegalArgumentException("Armazém #" + id + " não encontrado.");
        Armazem a = opt.get();
        boolean temEstoque = a.getEstoqueLocal().values().stream().anyMatch(q -> q > 0);
        if (temEstoque) {
            throw new IllegalStateException("Não é possível excluir o armazém pois possui produtos em estoque.");
        }
        armazemRepo.excluir(id);
    }

    // ─── PRODUTOS ────────────────────────────────────────────────────────────

    public Produto registrarProduto(String nome, String descricao, double preco) {
        validarNaoVazio(nome, "Nome do produto");
        if (preco < 0) throw new IllegalArgumentException("Preço não pode ser negativo.");
        return produtoRepo.criar(nome, descricao, preco);
    }

    public List<Produto> listarProdutos() {
        return produtoRepo.listarTodos();
    }

    public Optional<Produto> buscarProduto(int id) {
        return produtoRepo.buscarPorId(id);
    }

    public void atualizarProduto(int id, String nome, String descricao, Double preco) {
        if (preco != null && preco < 0) throw new IllegalArgumentException("Preço não pode ser negativo.");
        if (!produtoRepo.atualizar(id, nome, descricao, preco)) {
            throw new IllegalArgumentException("Produto #" + id + " não encontrado.");
        }
    }

    public void excluirProduto(int id) {
        if (!produtoRepo.existe(id)) throw new IllegalArgumentException("Produto #" + id + " não encontrado.");
        if (armazemRepo.existeProdutoEmAlgumArmazem(id)) {
            throw new IllegalStateException("Produto possui estoque em armazéns. Remova o estoque antes de excluir.");
        }
        produtoRepo.excluir(id);
    }

    // ─── MOVIMENTAÇÕES ───────────────────────────────────────────────────────

    public Movimentacao registrarEntrada(int armazemId, int produtoId, int quantidade, String obs) {
        Armazem armazem = getArmazemOuErro(armazemId);
        getProdutoOuErro(produtoId);
        validarQuantidade(quantidade);

        armazem.adicionarQuantidade(produtoId, quantidade);
        return movimentacaoRepo.registrar(Movimentacao.Tipo.ENTRADA, produtoId,
                -1, armazemId, quantidade, obs != null ? obs : "Entrada de estoque");
    }

    public Movimentacao registrarSaida(int armazemId, int produtoId, int quantidade, String obs) {
        Armazem armazem = getArmazemOuErro(armazemId);
        getProdutoOuErro(produtoId);
        validarQuantidade(quantidade);

        int disponivel = armazem.getQuantidadeProduto(produtoId);
        if (disponivel < quantidade) {
            throw new IllegalStateException(String.format(
                    "Estoque insuficiente. Disponível: %d | Solicitado: %d", disponivel, quantidade));
        }

        armazem.removerQuantidade(produtoId, quantidade);
        return movimentacaoRepo.registrar(Movimentacao.Tipo.SAIDA, produtoId,
                armazemId, -1, quantidade, obs != null ? obs : "Saída de estoque");
    }

    public Movimentacao transferirProduto(int origemId, int destinoId, int produtoId, int quantidade, String obs) {
        if (origemId == destinoId) throw new IllegalArgumentException("Origem e destino não podem ser iguais.");
        Armazem origem = getArmazemOuErro(origemId);
        Armazem destino = getArmazemOuErro(destinoId);
        getProdutoOuErro(produtoId);
        validarQuantidade(quantidade);

        int disponivel = origem.getQuantidadeProduto(produtoId);
        if (disponivel < quantidade) {
            throw new IllegalStateException(String.format(
                    "Estoque insuficiente na origem. Disponível: %d | Solicitado: %d", disponivel, quantidade));
        }

        origem.removerQuantidade(produtoId, quantidade);
        destino.adicionarQuantidade(produtoId, quantidade);

        String descObs = String.format("Transferência Arm.#%d → Arm.#%d%s",
                origemId, destinoId, obs != null && !obs.isBlank() ? " | " + obs : "");
        return movimentacaoRepo.registrar(Movimentacao.Tipo.TRANSFERENCIA, produtoId,
                origemId, destinoId, quantidade, descObs);
    }

    // ─── RELATÓRIOS ──────────────────────────────────────────────────────────

    public List<Movimentacao> listarMovimentacoes() {
        return movimentacaoRepo.listarTodas();
    }

    public List<Movimentacao> listarMovimentacoesPorArmazem(int armazemId) {
        return movimentacaoRepo.listarPorArmazem(armazemId);
    }

    public List<Movimentacao> listarMovimentacoesPorProduto(int produtoId) {
        return movimentacaoRepo.listarPorProduto(produtoId);
    }

    public int totalProdutoGlobal(int produtoId) {
        return armazemRepo.totalProdutoEmTodosArmazens(produtoId);
    }

    // ─── HELPERS ─────────────────────────────────────────────────────────────

    private Armazem getArmazemOuErro(int id) {
        return armazemRepo.buscarPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("Armazém #" + id + " não encontrado."));
    }

    private Produto getProdutoOuErro(int id) {
        return produtoRepo.buscarPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("Produto #" + id + " não encontrado."));
    }

    private void validarNaoVazio(String valor, String campo) {
        if (valor == null || valor.isBlank())
            throw new IllegalArgumentException(campo + " não pode ser vazio.");
    }

    private void validarQuantidade(int quantidade) {
        if (quantidade <= 0)
            throw new IllegalArgumentException("Quantidade deve ser maior que zero.");
    }
}
