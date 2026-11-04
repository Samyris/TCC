package estoque.repository;

import estoque.model.Movimentacao;
import java.util.*;
import java.util.stream.Collectors;

public class MovimentacaoRepository {
    private final List<Movimentacao> movimentacoes = new ArrayList<>();
    private int nextId = 1;

    public Movimentacao registrar(Movimentacao.Tipo tipo, int produtoId,
                                  int armazemOrigemId, int armazemDestinoId,
                                  int quantidade, String observacao) {
        Movimentacao m = new Movimentacao(nextId++, tipo, produtoId,
                armazemOrigemId, armazemDestinoId, quantidade, observacao);
        movimentacoes.add(m);
        return m;
    }

    public List<Movimentacao> listarTodas() {
        return Collections.unmodifiableList(movimentacoes);
    }

    public List<Movimentacao> listarPorArmazem(int armazemId) {
        return movimentacoes.stream()
                .filter(m -> m.getArmazemOrigemId() == armazemId
                          || m.getArmazemDestinoId() == armazemId)
                .collect(Collectors.toList());
    }

    public List<Movimentacao> listarPorProduto(int produtoId) {
        return movimentacoes.stream()
                .filter(m -> m.getProdutoId() == produtoId)
                .collect(Collectors.toList());
    }

    public List<Movimentacao> listarPorTipo(Movimentacao.Tipo tipo) {
        return movimentacoes.stream()
                .filter(m -> m.getTipo() == tipo)
                .collect(Collectors.toList());
    }
}
