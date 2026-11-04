import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class GerenciadorEstoque {
    private Map<String, Armazem> armazens = new HashMap<>();
    private Map<String, Produto> produtos = new HashMap<>();

    // ==========================================
    // CRUD DE ARMAZÉNS
    // ==========================================
    public String criarArmazem(String nome, String localizacao) {
        Armazem armazem = new Armazem(nome, localizacao);
        armazens.put(armazem.getId(), armazem);
        return armazem.getId();
    }

    public List<Armazem> visualizarArmazens() {
        return new ArrayList<>(armazens.values());
    }

    public void atualizarArmazem(String id, String novoNome, String novaLocalizacao) {
        Armazem armazem = buscarArmazem(id);
        armazem.setNome(novoNome);
        armazem.setLocalizacao(novaLocalizacao);
    }

    public void excluirArmazem(String id) {
        if (!armazens.containsKey(id)) throw new RecursoNaoEncontradoException("Armazém não encontrado.");
        armazens.remove(id);
    }

    // ==========================================
    // CRUD DE PRODUTOS
    // ==========================================
    public String registrarProduto(String nome, String descricao, double preco) {
        Produto produto = new Produto(nome, descricao, preco);
        produtos.put(produto.getId(), produto);
        return produto.getId();
    }

    public void atualizarProduto(String id, String novoNome, String novaDescricao, double novoPreco) {
        Produto produto = buscarProduto(id);
        produto.setNome(novoNome);
        produto.setDescricao(novaDescricao);
        produto.setPreco(novoPreco);
    }

    public void excluirProduto(String id) {
        if (!produtos.containsKey(id)) throw new RecursoNaoEncontradoException("Produto não encontrado.");
        // Opcional: Validar se o produto ainda tem estoque em algum armazém antes de excluir
        produtos.remove(id);
    }

    public Produto buscarProduto(String id) {
        Produto p = produtos.get(id);
        if (p == null) throw new RecursoNaoEncontradoException("Produto não encontrado.");
        return p;
    }

    public Armazem buscarArmazem(String id) {
        Armazem a = armazens.get(id);
        if (a == null) throw new RecursoNaoEncontradoException("Armazém não encontrado.");
        return a;
    }

    // ==========================================
    // MOVIMENTAÇÕES DE ESTOQUE
    // ==========================================
    public void entradaProduto(String armazemId, String produtoId, int quantidade) {
        Armazem armazem = buscarArmazem(armazemId);
        buscarProduto(produtoId); // Valida se o produto existe
        armazem.adicionarEstoque(produtoId, quantidade);
        System.out.println("[ENTRADA] " + quantidade + " unidades do produto " + produtoId + " no armazém " + armazem.getNome() + " em " + LocalDateTime.now());
    }

    public void saidaProduto(String armazemId, String produtoId, int quantidade) {
        Armazem armazem = buscarArmazem(armazemId);
        buscarProduto(produtoId);
        armazem.removerEstoque(produtoId, quantidade);
        System.out.println("[SAÍDA] " + quantidade + " unidades do produto " + produtoId + " do armazém " + armazem.getNome() + " em " + LocalDateTime.now());
    }

    public void transferirProduto(String armazemOrigemId, String armazemDestinoId, String produtoId, int quantidade) {
        if (armazemOrigemId.equals(armazemDestinoId)) {
            throw new EstoqueException("A origem e o destino não podem ser o mesmo armazém.");
        }
        
        Armazem origem = buscarArmazem(armazemOrigemId);
        Armazem destino = buscarArmazem(armazemDestinoId);
        buscarProduto(produtoId);

        // A transação lógica: retira da origem e coloca no destino
        origem.removerEstoque(produtoId, quantidade);
        destino.adicionarEstoque(produtoId, quantidade);
        
        System.out.println("[TRANSFERÊNCIA] " + quantidade + " unidades do produto " + produtoId + 
                           " de " + origem.getNome() + " para " + destino.getNome() + " em " + LocalDateTime.now());
    }

    // Método auxiliar para exibir o estado atual
    public void relatorioEstoque() {
        System.out.println("\n--- RELATÓRIO DE ESTOQUE ---");
        for (Armazem a : armazens.values()) {
            System.out.println("Armazém: " + a.getNome());
            a.getInventario().forEach((prodId, qtd) -> {
                Produto p = produtos.get(prodId);
                System.out.println("  -> " + p.getNome() + ": " + qtd + " unidades");
            });
        }
        System.out.println("----------------------------\n");
    }
}