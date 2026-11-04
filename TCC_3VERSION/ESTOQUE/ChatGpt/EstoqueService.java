public class EstoqueService {

    private ProdutoRepository produtoRepo;
    private ArmazemRepository armazemRepo;

    public EstoqueService(ProdutoRepository p, ArmazemRepository a) {
        this.produtoRepo = p;
        this.armazemRepo = a;
    }

    public void entrada(int armazemId, int produtoId, int qtd) {
        Armazem a = armazemRepo.buscar(armazemId);
        if (a != null) {
            a.adicionarProduto(produtoId, qtd);
            System.out.println("Entrada realizada!");
        }
    }

    public void saida(int armazemId, int produtoId, int qtd) {
        Armazem a = armazemRepo.buscar(armazemId);
        if (a != null && a.removerProduto(produtoId, qtd)) {
            System.out.println("Saída realizada!");
        } else {
            System.out.println("Estoque insuficiente!");
        }
    }

    public void transferir(int origemId, int destinoId, int produtoId, int qtd) {
        Armazem origem = armazemRepo.buscar(origemId);
        Armazem destino = armazemRepo.buscar(destinoId);

        if (origem != null && destino != null && origem.removerProduto(produtoId, qtd)) {
            destino.adicionarProduto(produtoId, qtd);
            System.out.println("Transferência realizada!");
        } else {
            System.out.println("Erro na transferência!");
        }
    }
}