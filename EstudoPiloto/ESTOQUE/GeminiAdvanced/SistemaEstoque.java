import java.util.ArrayList;
import java.util.List;

public class SistemaEstoque {
    private List<Armazem> armazens = new ArrayList<>();

    // Gerenciamento de Armazéns
    public void criarArmazem(String nome, String local) {
        armazens.add(new Armazem(nome, local));
    }

    public void listarArmazens() {
        armazens.forEach(a -> System.out.println("Armazém: " + a.getNome()));
    }

    public Armazem getArmazem(String nome) {
        return armazens.stream().filter(a -> a.getNome().equalsIgnoreCase(nome)).findFirst().orElse(null);
    }

    // Movimentações
    public void registrarEntrada(String nomeArmazem, String nomeProd, int qtd) {
        Armazem a = getArmazem(nomeArmazem);
        if (a != null) {
            Produto p = a.buscarProduto(nomeProd);
            if (p != null) p.setQuantidade(p.getQuantidade() + qtd);
        }
    }

    public void transferencia(String origem, String destino, String nomeProd, int qtd) {
        Armazem armOrigem = getArmazem(origem);
        Armazem armDestino = getArmazem(destino);

        if (armOrigem != null && armDestino != null) {
            Produto pOrigem = armOrigem.buscarProduto(nomeProd);
            if (pOrigem != null && pOrigem.getQuantidade() >= qtd) {
                // Remove da origem
                pOrigem.setQuantidade(pOrigem.getQuantidade() - qtd);
                
                // Adiciona no destino (ou cria novo se não existir lá)
                Produto pDestino = armDestino.buscarProduto(nomeProd);
                if (pDestino != null) {
                    pDestino.setQuantidade(pDestino.getQuantidade() + qtd);
                } else {
                    armDestino.adicionarProduto(new Produto(pOrigem.getNome(), "", 0, qtd));
                }
                System.out.println("Transferência concluída!");
            }
        }
    }
}