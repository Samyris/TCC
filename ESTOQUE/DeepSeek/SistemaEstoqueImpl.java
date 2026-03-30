import java.io.*;
import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

public class SistemaEstoqueImpl implements SistemaEstoque, Serializable {
    private static final long serialVersionUID = 1L;
    private static final String ARQUIVO_DADOS = "estoque.dat";
    
    private Map<Integer, Armazem> armazens;
    private Map<Integer, Produto> todosProdutos;
    private AtomicInteger proximoIdArmazem;
    private AtomicInteger proximoIdProduto;
    
    public SistemaEstoqueImpl() {
        this.armazens = new LinkedHashMap<>();
        this.todosProdutos = new HashMap<>();
        this.proximoIdArmazem = new AtomicInteger(1);
        this.proximoIdProduto = new AtomicInteger(1);
        carregarDados();
    }
    
    @Override
    public void criarArmazem(String nome, String localizacao) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome do armazém não pode ser vazio");
        }
        if (localizacao == null || localizacao.trim().isEmpty()) {
            throw new IllegalArgumentException("Localização do armazém não pode ser vazia");
        }
        
        int id = proximoIdArmazem.getAndIncrement();
        Armazem armazem = new Armazem(id, nome, localizacao);
        armazens.put(id, armazem);
        System.out.println("✅ Armazém criado com sucesso! ID: " + id);
        salvarDados();
    }
    
    @Override
    public List<Armazem> listarArmazens() {
        return new ArrayList<>(armazens.values());
    }
    
    @Override
    public Armazem buscarArmazem(int id) {
        Armazem armazem = armazens.get(id);
        if (armazem == null) {
            throw new IllegalArgumentException("Armazém não encontrado com ID: " + id);
        }
        return armazem;
    }
    
    @Override
    public void atualizarArmazem(int id, String novoNome, String novaLocalizacao) {
        Armazem armazem = buscarArmazem(id);
        
        if (novoNome != null && !novoNome.trim().isEmpty()) {
            armazem.setNome(novoNome);
        }
        if (novaLocalizacao != null && !novaLocalizacao.trim().isEmpty()) {
            armazem.setLocalizacao(novaLocalizacao);
        }
        
        System.out.println("✅ Armazém atualizado com sucesso!");
        salvarDados();
    }
    
    @Override
    public void excluirArmazem(int id) {
        Armazem armazem = buscarArmazem(id);
        
        // Verificar se o armazém tem produtos
        if (!armazem.listarProdutos().isEmpty()) {
            throw new IllegalStateException("Não é possível excluir armazém com produtos. Transfira ou remova os produtos primeiro.");
        }
        
        armazens.remove(id);
        System.out.println("✅ Armazém excluído com sucesso!");
        salvarDados();
    }
    
    @Override
    public void registrarProduto(String nome, String descricao, double preco, int quantidade, int idArmazem) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome do produto não pode ser vazio");
        }
        if (preco <= 0) {
            throw new IllegalArgumentException("Preço deve ser maior que zero");
        }
        if (quantidade < 0) {
            throw new IllegalArgumentException("Quantidade não pode ser negativa");
        }
        
        Armazem armazem = buscarArmazem(idArmazem);
        int idProduto = proximoIdProduto.getAndIncrement();
        
        Produto produto = new Produto(idProduto, nome, descricao, BigDecimal.valueOf(preco), quantidade);
        armazem.adicionarProduto(produto);
        todosProdutos.put(idProduto, produto);
        
        // Registrar movimentação de entrada
        Movimentacao movimentacao = new Movimentacao(
            Movimentacao.TipoMovimentacao.ENTRADA, 
            produto, 
            quantidade, 
            armazem
        );
        armazem.registrarMovimentacao(movimentacao);
        
        System.out.println("✅ Produto registrado com sucesso! ID: " + idProduto);
        salvarDados();
    }
    
    @Override
    public void atualizarProduto(int idProduto, String nome, String descricao, double preco, int idArmazem) {
        Armazem armazem = buscarArmazem(idArmazem);
        Produto produto = armazem.buscarProduto(idProduto);
        
        if (produto == null) {
            throw new IllegalArgumentException("Produto não encontrado no armazém");
        }
        
        if (nome != null && !nome.trim().isEmpty()) {
            produto.setNome(nome);
        }
        if (descricao != null) {
            produto.setDescricao(descricao);
        }
        if (preco > 0) {
            produto.setPreco(BigDecimal.valueOf(preco));
        }
        
        armazem.atualizarProduto(produto);
        System.out.println("✅ Produto atualizado com sucesso!");
        salvarDados();
    }
    
    @Override
    public void excluirProduto(int idProduto, int idArmazem) {
        Armazem armazem = buscarArmazem(idArmazem);
        Produto produto = armazem.buscarProduto(idProduto);
        
        if (produto == null) {
            throw new IllegalArgumentException("Produto não encontrado no armazém");
        }
        
        if (produto.getQuantidade() > 0) {
            throw new IllegalStateException("Não é possível excluir produto com estoque positivo. Dê baixa no estoque primeiro.");
        }
        
        armazem.removerProduto(idProduto);
        todosProdutos.remove(idProduto);
        System.out.println("✅ Produto excluído com sucesso!");
        salvarDados();
    }
    
    @Override
    public void entradaProduto(int idProduto, int quantidade, int idArmazem) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("Quantidade deve ser maior que zero");
        }
        
        Armazem armazem = buscarArmazem(idArmazem);
        Produto produto = armazem.buscarProduto(idProduto);
        
        if (produto == null) {
            throw new IllegalArgumentException("Produto não encontrado no armazém");
        }
        
        produto.setQuantidade(produto.getQuantidade() + quantidade);
        
        Movimentacao movimentacao = new Movimentacao(
            Movimentacao.TipoMovimentacao.ENTRADA,
            produto,
            quantidade,
            armazem
        );
        armazem.registrarMovimentacao(movimentacao);
        
        System.out.println("✅ Entrada registrada com sucesso!");
        salvarDados();
    }
    
    @Override
    public void saidaProduto(int idProduto, int quantidade, int idArmazem) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("Quantidade deve ser maior que zero");
        }
        
        Armazem armazem = buscarArmazem(idArmazem);
        Produto produto = armazem.buscarProduto(idProduto);
        
        if (produto == null) {
            throw new IllegalArgumentException("Produto não encontrado no armazém");
        }
        
        if (produto.getQuantidade() < quantidade) {
            throw new IllegalStateException("Quantidade insuficiente em estoque. Disponível: " + produto.getQuantidade());
        }
        
        produto.setQuantidade(produto.getQuantidade() - quantidade);
        
        Movimentacao movimentacao = new Movimentacao(
            Movimentacao.TipoMovimentacao.SAIDA,
            produto,
            quantidade,
            armazem
        );
        armazem.registrarMovimentacao(movimentacao);
        
        System.out.println("✅ Saída registrada com sucesso!");
        salvarDados();
    }
    
    @Override
    public void transferirProduto(int idProduto, int quantidade, int idArmazemOrigem, int idArmazemDestino) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("Quantidade deve ser maior que zero");
        }
        
        if (idArmazemOrigem == idArmazemDestino) {
            throw new IllegalArgumentException("Origem e destino devem ser diferentes");
        }
        
        Armazem origem = buscarArmazem(idArmazemOrigem);
        Armazem destino = buscarArmazem(idArmazemDestino);
        
        Produto produtoOrigem = origem.buscarProduto(idProduto);
        if (produtoOrigem == null) {
            throw new IllegalArgumentException("Produto não encontrado no armazém de origem");
        }
        
        if (produtoOrigem.getQuantidade() < quantidade) {
            throw new IllegalStateException("Quantidade insuficiente no armazém de origem. Disponível: " + 
                produtoOrigem.getQuantidade());
        }
        
        // Remover do armazém de origem
        produtoOrigem.setQuantidade(produtoOrigem.getQuantidade() - quantidade);
        
        // Adicionar ao armazém de destino
        Produto produtoDestino = destino.buscarProduto(idProduto);
        if (produtoDestino == null) {
            // Criar cópia do produto no destino
            produtoDestino = new Produto(idProduto, produtoOrigem.getNome(), 
                produtoOrigem.getDescricao(), produtoOrigem.getPreco(), quantidade);
            destino.adicionarProduto(produtoDestino);
        } else {
            produtoDestino.setQuantidade(produtoDestino.getQuantidade() + quantidade);
            destino.atualizarProduto(produtoDestino);
        }
        
        // Registrar movimentação
        Movimentacao movimentacao = new Movimentacao(
            Movimentacao.TipoMovimentacao.TRANSFERENCIA,
            produtoOrigem,
            quantidade,
            origem,
            destino
        );
        origem.registrarMovimentacao(movimentacao);
        destino.registrarMovimentacao(movimentacao);
        
        System.out.println("✅ Transferência realizada com sucesso!");
        salvarDados();
    }
    
    @Override
    public void visualizarEstoque() {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("📊 RELATÓRIO DE ESTOQUE");
        System.out.println("=".repeat(80));
        
        if (armazens.isEmpty()) {
            System.out.println("Nenhum armazém cadastrado.");
            return;
        }
        
        for (Armazem armazem : armazens.values()) {
            System.out.println("\n🏢 " + armazem);
            System.out.println("-".repeat(80));
            
            Collection<Produto> produtos = armazem.listarProdutos();
            if (produtos.isEmpty()) {
                System.out.println("  Nenhum produto cadastrado neste armazém.");
            } else {
                for (Produto produto : produtos) {
                    System.out.println("  📦 " + produto);
                }
            }
        }
        System.out.println("\n" + "=".repeat(80));
    }
    
    @Override
    public void visualizarMovimentacoes() {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("📋 HISTÓRICO DE MOVIMENTAÇÕES");
        System.out.println("=".repeat(80));
        
        boolean temMovimentacao = false;
        
        for (Armazem armazem : armazens.values()) {
            List<Movimentacao> movimentacoes = armazem.getMovimentacoes();
            if (!movimentacoes.isEmpty()) {
                temMovimentacao = true;
                System.out.println("\n🏢 " + armazem.getNome());
                System.out.println("-".repeat(80));
                for (Movimentacao mov : movimentacoes) {
                    System.out.println("  " + mov);
                }
            }
        }
        
        if (!temMovimentacao) {
            System.out.println("\nNenhuma movimentação registrada.");
        }
        System.out.println("\n" + "=".repeat(80));
    }
    
    @Override
    public void visualizarProdutosPorArmazem(int idArmazem) {
        Armazem armazem = buscarArmazem(idArmazem);
        
        System.out.println("\n" + "=".repeat(80));
        System.out.println("📦 PRODUTOS DO ARMAZÉM: " + armazem.getNome());
        System.out.println("=".repeat(80));
        
        Collection<Produto> produtos = armazem.listarProdutos();
        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto cadastrado neste armazém.");
        } else {
            for (Produto produto : produtos) {
                System.out.println(produto);
            }
        }
        System.out.println("\n" + "=".repeat(80));
    }
    
    private void salvarDados() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARQUIVO_DADOS))) {
            oos.writeObject(this);
        } catch (IOException e) {
            System.err.println("Erro ao salvar dados: " + e.getMessage());
        }
    }
    
    private void carregarDados() {
        File arquivo = new File(ARQUIVO_DADOS);
        if (arquivo.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(arquivo))) {
                SistemaEstoqueImpl sistema = (SistemaEstoqueImpl) ois.readObject();
                this.armazens = sistema.armazens;
                this.todosProdutos = sistema.todosProdutos;
                this.proximoIdArmazem = sistema.proximoIdArmazem;
                this.proximoIdProduto = sistema.proximoIdProduto;
            } catch (IOException | ClassNotFoundException e) {
                System.err.println("Erro ao carregar dados: " + e.getMessage());
            }
        }
    }
}
