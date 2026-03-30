
import java.util.ArrayList;
import java.util.List;

public class GerenciadorEstoque {
    private List<Armazem> armazens = new ArrayList<>();
    private List<Produto> produtos = new ArrayList<>();
    private int proximoIdArmazem = 1;
    private int proximoIdProduto = 1;

    // --- Gestão de Armazéns ---
    public void criarArmazem(String nome, String local) {
        armazens.add(new Armazem(proximoIdArmazem++, nome, local));
    }

    public void listarArmazens() {
        if (armazens.isEmpty()) System.out.println("Nenhum armazém cadastrado.");
        armazens.forEach(System.out::println);
    }

    public Armazem buscarArmazem(int id) {
        return armazens.stream().filter(a -> a.getId() == id).findFirst().orElse(null);
    }

    public void excluirArmazem(int id) {
        armazens.removeIf(a -> a.getId() == id);
    }

    // --- Gestão de Produtos ---
    public void registrarProduto(String nome, String desc, double preco) {
        produtos.add(new Produto(proximoIdProduto++, nome, desc, preco));
    }

    public void listarProdutos() {
        produtos.forEach(System.out::println);
    }

    public Produto buscarProduto(int id) {
        return produtos.stream().filter(p -> p.getId() == id).findFirst().orElse(null);
    }

    public void excluirProduto(int id) {
        produtos.removeIf(p -> p.getId() == id);
        // Remove o produto de todos os armazéns também
        armazens.forEach(a -> a.getEstoque().remove(id));
    }

    // --- Movimentações ---
    public void entrada(int armazemId, int produtoId, int qtd) {
        Armazem a = buscarArmazem(armazemId);
        if (a != null && buscarProduto(produtoId) != null) {
            a.adicionarEstoque(produtoId, qtd);
            System.out.println("Entrada realizada com sucesso!");
        } else {
            System.out.println("Erro: Armazém ou Produto não encontrado.");
        }
    }

    public void transferencia(int idOrigem, int idDestino, int produtoId, int qtd) {
        Armazem origem = buscarArmazem(idOrigem);
        Armazem destino = buscarArmazem(idDestino);

        if (origem != null && destino != null) {
            if (origem.removerEstoque(produtoId, qtd)) {
                destino.adicionarEstoque(produtoId, qtd);
                System.out.println("Transferência concluída!");
            } else {
                System.out.println("Erro: Saldo insuficiente na origem.");
            }
        }
    }
}