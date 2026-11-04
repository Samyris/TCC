import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;

public class EstoqueManager {
    private List<Armazem> armazens = new ArrayList<>();

    // --- Operações de Armazém ---
    public void criarArmazem(String nome, String localizacao) {
        armazens.add(new Armazem(nome, localizacao));
    }

    public void visualizarArmazens() {
        if (armazens.isEmpty()) System.out.println("Nenhum armazém cadastrado.");
        armazens.forEach(System.out::println);
    }

    public Armazem buscarArmazem(String nome) {
        return armazens.stream()
                .filter(a -> a.getNome().equalsIgnoreCase(nome))
                .findFirst()
                .orElse(null);
    }

    public void excluirArmazem(String nome) {
        armazens.removeIf(a -> a.getNome().equalsIgnoreCase(nome));
    }

    // --- Operações de Produto e Movimentação ---
    public void registrarEntrada(String nomeArmazem, Produto produto) {
        Armazem a = buscarArmazem(nomeArmazem);
        if (a != null) {
            Produto existente = a.buscarProduto(produto.getNome());
            if (existente != null) {
                existente.setQuantidade(existente.getQuantidade() + produto.getQuantidade());
            } else {
                a.adicionarProduto(produto);
            }
            System.out.println("Entrada registrada em " + LocalDate.now());
        }
    }

    public void registrarSaida(String nomeArmazem, String nomeProduto, int qtd) {
        Armazem a = buscarArmazem(nomeArmazem);
        if (a != null) {
            Produto p = a.buscarProduto(nomeProduto);
            if (p != null && p.getQuantidade() >= qtd) {
                p.setQuantidade(p.getQuantidade() - qtd);
                System.out.println("Saída concluída.");
            } else {
                System.out.println("Erro: Quantidade insuficiente ou produto não encontrado.");
            }
        }
    }

    public void transferirProduto(String origem, String destino, String nomeProd, int qtd) {
        Armazem aOrigem = buscarArmazem(origem);
        Armazem aDestino = buscarArmazem(destino);

        if (aOrigem != null && aDestino != null) {
            Produto pOrigem = aOrigem.buscarProduto(nomeProd);
            if (pOrigem != null && pOrigem.getQuantidade() >= qtd) {
                // Remove da origem
                pOrigem.setQuantidade(pOrigem.getQuantidade() - qtd);
                
                // Adiciona ao destino
                Produto pDestino = aDestino.buscarProduto(nomeProd);
                if (pDestino != null) {
                    pDestino.setQuantidade(pDestino.getQuantidade() + qtd);
                } else {
                    aDestino.adicionarProduto(new Produto(pOrigem.getNome(), "Transferido", pOrigem.getPreco(), qtd));
                }
                System.out.println("Transferência de " + qtd + " unidades realizada com sucesso.");
            }
        }
    }
}