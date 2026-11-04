import java.time.LocalDate;
import java.util.*;

public class SistemaEstoque {
    private Map<Integer, Armazem> armazens = new HashMap<>();
    private Map<Integer, Produto> produtos = new HashMap<>();
    // chave: "armazemId-produtoId" -> quantidade
    private Map<String, Integer> estoque = new HashMap<>();
    private List<Movimentacao> movimentacoes = new ArrayList<>();

    // ===== ARMAZÉM =====
    public Armazem criarArmazem(String nome, String localizacao) {
        Armazem a = new Armazem(nome, localizacao);
        armazens.put(a.getId(), a);
        return a;
    }

    public Collection<Armazem> listarArmazens() { return armazens.values(); }

    public Armazem buscarArmazem(int id) { return armazens.get(id); }

    public boolean atualizarArmazem(int id, String nome, String localizacao) {
        Armazem a = armazens.get(id);
        if (a == null) return false;
        if (!nome.isBlank()) a.setNome(nome);
        if (!localizacao.isBlank()) a.setLocalizacao(localizacao);
        return true;
    }

    public boolean excluirArmazem(int id) {
        if (!armazens.containsKey(id)) return false;
        armazens.remove(id);
        estoque.entrySet().removeIf(e -> e.getKey().startsWith(id + "-"));
        return true;
    }

    // ===== PRODUTO =====
    public Produto registrarProduto(String nome, String descricao, double preco) {
        Produto p = new Produto(nome, descricao, preco);
        produtos.put(p.getId(), p);
        return p;
    }

    public Collection<Produto> listarProdutos() { return produtos.values(); }

    public Produto buscarProduto(int id) { return produtos.get(id); }

    public boolean atualizarProduto(int id, String nome, String descricao, double preco) {
        Produto p = produtos.get(id);
        if (p == null) return false;
        if (!nome.isBlank()) p.setNome(nome);
        if (!descricao.isBlank()) p.setDescricao(descricao);
        if (preco > 0) p.setPreco(preco);
        return true;
    }

    public boolean excluirProduto(int id) {
        if (!produtos.containsKey(id)) return false;
        produtos.remove(id);
        estoque.entrySet().removeIf(e -> e.getKey().endsWith("-" + id));
        return true;
    }

    // ===== MOVIMENTAÇÕES =====
    private String chave(int armazemId, int produtoId) { return armazemId + "-" + produtoId; }

    public int getQuantidade(int armazemId, int produtoId) {
        return estoque.getOrDefault(chave(armazemId, produtoId), 0);
    }

    public String registrarEntrada(int armazemId, int produtoId, int quantidade, LocalDate data) {
        Armazem a = armazens.get(armazemId);
        Produto p = produtos.get(produtoId);
        if (a == null) return "Armazém não encontrado.";
        if (p == null) return "Produto não encontrado.";
        if (quantidade <= 0) return "Quantidade deve ser positiva.";
        estoque.merge(chave(armazemId, produtoId), quantidade, Integer::sum);
        movimentacoes.add(new Movimentacao(Movimentacao.Tipo.ENTRADA, p, null, a, quantidade, data));
        return "Entrada registrada com sucesso.";
    }

    public String registrarSaida(int armazemId, int produtoId, int quantidade, LocalDate data) {
        Armazem a = armazens.get(armazemId);
        Produto p = produtos.get(produtoId);
        if (a == null) return "Armazém não encontrado.";
        if (p == null) return "Produto não encontrado.";
        if (quantidade <= 0) return "Quantidade deve ser positiva.";
        String chave = chave(armazemId, produtoId);
        int atual = estoque.getOrDefault(chave, 0);
        if (atual < quantidade) return "Estoque insuficiente. Disponível: " + atual;
        estoque.put(chave, atual - quantidade);
        movimentacoes.add(new Movimentacao(Movimentacao.Tipo.SAIDA, p, a, null, quantidade, data));
        return "Saída registrada com sucesso.";
    }

    public String transferirProduto(int origemId, int destinoId, int produtoId, int quantidade, LocalDate data) {
        if (origemId == destinoId) return "Origem e destino não podem ser iguais.";
        Armazem origem = armazens.get(origemId);
        Armazem destino = armazens.get(destinoId);
        Produto p = produtos.get(produtoId);
        if (origem == null) return "Armazém de origem não encontrado.";
        if (destino == null) return "Armazém de destino não encontrado.";
        if (p == null) return "Produto não encontrado.";
        if (quantidade <= 0) return "Quantidade deve ser positiva.";
        String chaveOrigem = chave(origemId, produtoId);
        int atual = estoque.getOrDefault(chaveOrigem, 0);
        if (atual < quantidade) return "Estoque insuficiente na origem. Disponível: " + atual;
        estoque.put(chaveOrigem, atual - quantidade);
        estoque.merge(chave(destinoId, produtoId), quantidade, Integer::sum);
        movimentacoes.add(new Movimentacao(Movimentacao.Tipo.TRANSFERENCIA, p, origem, destino, quantidade, data));
        return "Transferência realizada com sucesso.";
    }

    public List<Movimentacao> getMovimentacoes() { return movimentacoes; }

    public void exibirEstoqueArmazem(int armazemId) {
        Armazem a = armazens.get(armazemId);
        if (a == null) { System.out.println("Armazém não encontrado."); return; }
        System.out.println("Estoque do armazém: " + a);
        boolean vazio = true;
        for (Map.Entry<String, Integer> entry : estoque.entrySet()) {
            String[] partes = entry.getKey().split("-");
            if (Integer.parseInt(partes[0]) == armazemId && entry.getValue() > 0) {
                Produto p = produtos.get(Integer.parseInt(partes[1]));
                if (p != null) {
                    System.out.printf("  %s | Qtd: %d%n", p.getNome(), entry.getValue());
                    vazio = false;
                }
            }
        }
        if (vazio) System.out.println("  (sem produtos)");
    }
}
