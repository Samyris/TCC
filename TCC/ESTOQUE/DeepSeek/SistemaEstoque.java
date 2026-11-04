import java.io.*;
import java.util.*;

public class SistemaEstoque implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private Map<Integer, Armazem> armazens;
    private Map<Integer, Produto> catalogoProdutos;
    private int proximoIdProduto;
    
    public SistemaEstoque() {
        this.armazens = new HashMap<>();
        this.catalogoProdutos = new HashMap<>();
        this.proximoIdProduto = 1;
    }
    
    // Gerenciamento de Armazéns
    public void criarArmazem(String nome, String localizacao) {
        Armazem armazem = new Armazem(nome, localizacao);
        armazens.put(armazem.getId(), armazem);
        System.out.println("Armazém criado com sucesso! ID: " + armazem.getId());
    }
    
    public void listarArmazens() {
        if (armazens.isEmpty()) {
            System.out.println("Nenhum armazém cadastrado.");
        } else {
            System.out.println("\n=== LISTA DE ARMAZÉNS ===");
            armazens.values().forEach(System.out::println);
        }
    }
    
    public Armazem buscarArmazem(int id) {
        return armazens.get(id);
    }
    
    public void atualizarArmazem(int id, String novoNome, String novaLocalizacao) {
        Armazem armazem = armazens.get(id);
        if (armazem != null) {
            armazem.setNome(novoNome);
            armazem.setLocalizacao(novaLocalizacao);
            System.out.println("Armazém atualizado com sucesso!");
        } else {
            System.out.println("Armazém não encontrado!");
        }
    }
    
    public void excluirArmazem(int id) {
        if (armazens.remove(id) != null) {
            System.out.println("Armazém excluído com sucesso!");
        } else {
            System.out.println("Armazém não encontrado!");
        }
    }
    
    // Gerenciamento de Produtos
    public void registrarProduto(String nome, String descricao, double preco, int quantidade) {
        Produto produto = new Produto(proximoIdProduto++, nome, descricao, preco, quantidade);
        catalogoProdutos.put(produto.getId(), produto);
        System.out.println("Produto registrado com sucesso! ID: " + produto.getId());
    }
    
    public void listarProdutos() {
        if (catalogoProdutos.isEmpty()) {
            System.out.println("Nenhum produto cadastrado no catálogo.");
        } else {
            System.out.println("\n=== CATÁLOGO DE PRODUTOS ===");
            catalogoProdutos.values().forEach(System.out::println);
        }
    }
    
    public Produto buscarProdutoCatalogo(int id) {
        return catalogoProdutos.get(id);
    }
    
    public void atualizarProduto(int id, String novoNome, String novaDescricao, double novoPreco) {
        Produto produto = catalogoProdutos.get(id);
        if (produto != null) {
            produto.setNome(novoNome);
            produto.setDescricao(novaDescricao);
            produto.setPreco(novoPreco);
            System.out.println("Produto atualizado com sucesso!");
        } else {
            System.out.println("Produto não encontrado!");
        }
    }
    
    public void excluirProduto(int id) {
        Produto produto = catalogoProdutos.remove(id);
        if (produto != null) {
            // Remover produto de todos os armazéns
            for (Armazem armazem : armazens.values()) {
                armazem.removerProduto(id);
            }
            System.out.println("Produto excluído com sucesso!");
        } else {
            System.out.println("Produto não encontrado!");
        }
    }
    
    // Movimentações
    public void entradaProduto(int idArmazem, int idProduto, int quantidade) {
        Armazem armazem = armazens.get(idArmazem);
        Produto produto = catalogoProdutos.get(idProduto);
        
        if (armazem == null) {
            System.out.println("Armazém não encontrado!");
            return;
        }
        
        if (produto == null) {
            System.out.println("Produto não encontrado!");
            return;
        }
        
        // Verificar se produto já existe no armazém
        Produto produtoArmazem = armazem.buscarProduto(idProduto);
        if (produtoArmazem == null) {
            // Criar cópia do produto para o armazém
            Produto novoProduto = new Produto(produto.getId(), produto.getNome(), 
                    produto.getDescricao(), produto.getPreco(), quantidade);
            armazem.adicionarProduto(novoProduto);
        } else {
            armazem.registrarEntrada(idProduto, quantidade);
        }
        
        System.out.println("Entrada registrada com sucesso!");
    }
    
    public void saidaProduto(int idArmazem, int idProduto, int quantidade) {
        Armazem armazem = armazens.get(idArmazem);
        Produto produto = catalogoProdutos.get(idProduto);
        
        if (armazem == null) {
            System.out.println("Armazém não encontrado!");
            return;
        }
        
        if (produto == null) {
            System.out.println("Produto não encontrado!");
            return;
        }
        
        if (armazem.registrarSaida(idProduto, quantidade)) {
            System.out.println("Saída registrada com sucesso!");
        } else {
            System.out.println("Erro: Quantidade insuficiente em estoque!");
        }
    }
    
    public void transferirProduto(int idArmazemOrigem, int idArmazemDestino, int idProduto, int quantidade) {
        Armazem origem = armazens.get(idArmazemOrigem);
        Armazem destino = armazens.get(idArmazemDestino);
        Produto produto = catalogoProdutos.get(idProduto);
        
        if (origem == null || destino == null) {
            System.out.println("Armazém de origem ou destino não encontrado!");
            return;
        }
        
        if (produto == null) {
            System.out.println("Produto não encontrado!");
            return;
        }
        
        // Verificar se há estoque suficiente no armazém de origem
        Produto produtoOrigem = origem.buscarProduto(idProduto);
        if (produtoOrigem == null || produtoOrigem.getQuantidade() < quantidade) {
            System.out.println("Erro: Quantidade insuficiente no armazém de origem!");
            return;
        }
        
        // Registrar saída no armazém de origem
        origem.registrarSaida(idProduto, quantidade);
        
        // Registrar entrada no armazém de destino
        Produto produtoDestino = destino.buscarProduto(idProduto);
        if (produtoDestino == null) {
            Produto novoProduto = new Produto(produto.getId(), produto.getNome(),
                    produto.getDescricao(), produto.getPreco(), quantidade);
            destino.adicionarProduto(novoProduto);
        } else {
            destino.registrarEntrada(idProduto, quantidade);
        }
        
        // Adicionar movimentações de transferência
        Movimentacao movOrigem = new Movimentacao(idProduto, produto.getNome(), quantidade,
                Movimentacao.TipoMovimentacao.TRANSFERENCIA_SAIDA, idArmazemOrigem, idArmazemDestino);
        Movimentacao movDestino = new Movimentacao(idProduto, produto.getNome(), quantidade,
                Movimentacao.TipoMovimentacao.TRANSFERENCIA_ENTRADA, idArmazemOrigem, idArmazemDestino);
        
        origem.adicionarMovimentacao(movOrigem);
        destino.adicionarMovimentacao(movDestino);
        
        System.out.println("Transferência realizada com sucesso!");
    }
    
    public void exibirHistoricoArmazem(int idArmazem) {
        Armazem armazem = armazens.get(idArmazem);
        if (armazem != null) {
            armazem.exibirHistorico();
        } else {
            System.out.println("Armazém não encontrado!");
        }
    }
    
    // Persistência
    public void salvarDados(String arquivo) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(arquivo))) {
            oos.writeObject(this);
            System.out.println("Dados salvos com sucesso!");
        }
    }
    
    public static SistemaEstoque carregarDados(String arquivo) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(arquivo))) {
            return (SistemaEstoque) ois.readObject();
        }
    }
}