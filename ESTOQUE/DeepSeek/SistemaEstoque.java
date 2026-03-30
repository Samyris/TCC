
import java.util.List;

public interface SistemaEstoque {
    // Métodos para Armazém
    void criarArmazem(String nome, String localizacao);
    List<Armazem> listarArmazens();
    Armazem buscarArmazem(int id);
    void atualizarArmazem(int id, String novoNome, String novaLocalizacao);
    void excluirArmazem(int id);
    
    // Métodos para Produto
    void registrarProduto(String nome, String descricao, double preco, int quantidade, int idArmazem);
    void atualizarProduto(int idProduto, String nome, String descricao, double preco, int idArmazem);
    void excluirProduto(int idProduto, int idArmazem);
    
    // Métodos para Movimentação
    void entradaProduto(int idProduto, int quantidade, int idArmazem);
    void saidaProduto(int idProduto, int quantidade, int idArmazem);
    void transferirProduto(int idProduto, int quantidade, int idArmazemOrigem, int idArmazemDestino);
    
    // Métodos de Consulta
    void visualizarEstoque();
    void visualizarMovimentacoes();
    void visualizarProdutosPorArmazem(int idArmazem);
}