import java.util.*;

public class EstoqueService {
    private ArmazemService armazemService;
    private List<Movimentacao> movimentacoes;
    
    public EstoqueService(ArmazemService armazemService) {
        this.armazemService = armazemService;
        this.movimentacoes = new ArrayList<>();
    }
    
    public Produto registrarProduto(int idArmazem, String nome, String descricao, double preco, int quantidade) {
        Armazem armazem = armazemService.buscarArmazem(idArmazem);
        if (armazem == null) {
            System.out.println("Armazém não encontrado!");
            return null;
        }
        
        Produto produto = new Produto(armazem.getProximoIdProduto(), nome, descricao, preco, quantidade);
        armazem.adicionarProduto(produto);
        armazem.setProximoIdProduto(armazem.getProximoIdProduto() + 1);
        
        // Registrar movimentação de entrada
        movimentacoes.add(new Movimentacao("ENTRADA", produto.getId(), produto.getNome(), 
                           quantidade, idArmazem, armazem.getNome()));
        
        return produto;
    }
    
    public boolean atualizarProduto(int idArmazem, int idProduto, String nome, String descricao, double preco) {
        Armazem armazem = armazemService.buscarArmazem(idArmazem);
        if (armazem == null) {
            System.out.println("Armazém não encontrado!");
            return false;
        }
        
        Produto produto = armazem.buscarProduto(idProduto);
        if (produto == null) {
            System.out.println("Produto não encontrado!");
            return false;
        }
        
        produto.setNome(nome);
        produto.setDescricao(descricao);
        produto.setPreco(preco);
        return true;
    }
    
    public boolean excluirProduto(int idArmazem, int idProduto) {
        Armazem armazem = armazemService.buscarArmazem(idArmazem);
        if (armazem == null) {
            System.out.println("Armazém não encontrado!");
            return false;
        }
        
        Produto produto = armazem.buscarProduto(idProduto);
        if (produto == null) {
            System.out.println("Produto não encontrado!");
            return false;
        }
        
        armazem.removerProduto(idProduto);
        return true;
    }
    
    public boolean entradaProduto(int idArmazem, int idProduto, int quantidade) {
        Armazem armazem = armazemService.buscarArmazem(idArmazem);
        if (armazem == null) {
            System.out.println("Armazém não encontrado!");
            return false;
        }
        
        Produto produto = armazem.buscarProduto(idProduto);
        if (produto == null) {
            System.out.println("Produto não encontrado!");
            return false;
        }
        
        produto.setQuantidade(produto.getQuantidade() + quantidade);
        movimentacoes.add(new Movimentacao("ENTRADA", produto.getId(), produto.getNome(), 
                           quantidade, idArmazem, armazem.getNome()));
        return true;
    }
    
    public boolean saidaProduto(int idArmazem, int idProduto, int quantidade) {
        Armazem armazem = armazemService.buscarArmazem(idArmazem);
        if (armazem == null) {
            System.out.println("Armazém não encontrado!");
            return false;
        }
        
        Produto produto = armazem.buscarProduto(idProduto);
        if (produto == null) {
            System.out.println("Produto não encontrado!");
            return false;
        }
        
        if (produto.getQuantidade() < quantidade) {
            System.out.println("Quantidade insuficiente em estoque!");
            return false;
        }
        
        produto.setQuantidade(produto.getQuantidade() - quantidade);
        movimentacoes.add(new Movimentacao("SAIDA", produto.getId(), produto.getNome(), 
                           quantidade, idArmazem, armazem.getNome()));
        return true;
    }
    
    public boolean transferirProduto(int idOrigem, int idDestino, int idProduto, int quantidade) {
        Armazem origem = armazemService.buscarArmazem(idOrigem);
        Armazem destino = armazemService.buscarArmazem(idDestino);
        
        if (origem == null || destino == null) {
            System.out.println("Armazém de origem ou destino não encontrado!");
            return false;
        }
        
        Produto produtoOrigem = origem.buscarProduto(idProduto);
        if (produtoOrigem == null) {
            System.out.println("Produto não encontrado no armazém de origem!");
            return false;
        }
        
        if (produtoOrigem.getQuantidade() < quantidade) {
            System.out.println("Quantidade insuficiente no armazém de origem!");
            return false;
        }
        
        // Remover do armazém de origem
        produtoOrigem.setQuantidade(produtoOrigem.getQuantidade() - quantidade);
        
        // Adicionar ao armazém de destino
        Produto produtoDestino = destino.buscarProduto(idProduto);
        if (produtoDestino == null) {
            // Criar uma cópia do produto no destino
            produtoDestino = new Produto(idProduto, produtoOrigem.getNome(), 
                                       produtoOrigem.getDescricao(), 
                                       produtoOrigem.getPreco(), quantidade);
            destino.adicionarProduto(produtoDestino);
        } else {
            produtoDestino.setQuantidade(produtoDestino.getQuantidade() + quantidade);
        }
        
        movimentacoes.add(new Movimentacao("TRANSFERENCIA", produtoOrigem.getId(), 
                           produtoOrigem.getNome(), quantidade, 
                           idOrigem, origem.getNome(), idDestino, destino.getNome()));
        return true;
    }
    
    public void exibirProdutosPorArmazem(int idArmazem) {
        Armazem armazem = armazemService.buscarArmazem(idArmazem);
        if (armazem == null) {
            System.out.println("Armazém não encontrado!");
            return;
        }
        
        if (armazem.getProdutos().isEmpty()) {
            System.out.println("Nenhum produto cadastrado neste armazém.");
        } else {
            System.out.println("\n=== PRODUTOS DO ARMAZÉM: " + armazem.getNome() + " ===");
            armazem.getProdutos().values().forEach(System.out::println);
        }
    }
    
    public void exibirMovimentacoes() {
        if (movimentacoes.isEmpty()) {
            System.out.println("Nenhuma movimentação registrada.");
        } else {
            System.out.println("\n=== HISTÓRICO DE MOVIMENTAÇÕES ===");
            movimentacoes.forEach(System.out::println);
        }
    }
}