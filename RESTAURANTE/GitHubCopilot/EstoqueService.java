import java.util.ArrayList;
import java.util.List;

public class EstoqueService {
    private List<Armazem> armazens = new ArrayList<>();
    private List<Produto> produtos = new ArrayList<>();

    public void criarArmazem(Armazem a) {
        armazens.add(a);
    }

    public void listarArmazens() {
        armazens.forEach(System.out::println);
    }

    public void registrarProduto(Produto p) {
        produtos.add(p);
    }

    public void listarProdutos() {
        produtos.forEach(System.out::println);
    }
}
