import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class GerenciadorFinanceiro {
    private List<Transacao> transacoes = new ArrayList<>();
    private int proximoId = 1;

    public void adicionar(String desc, BigDecimal valor, String cat, boolean isReceita) {
        transacoes.add(new Transacao(proximoId++, desc, valor, LocalDate.now(), cat, isReceita));
    }

    public boolean excluir(int id) {
        return transacoes.removeIf(t -> t.getId() == id);
    }

    public BigDecimal calcularSaldo() {
        BigDecimal receitas = transacoes.stream().filter(Transacao::isReceita)
                .map(Transacao::getValor).reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal despesas = transacoes.stream().filter(t -> !t.isReceita())
                .map(Transacao::getValor).reduce(BigDecimal.ZERO, BigDecimal::add);
        return receitas.subtract(despesas);
    }

    public void listarPorCategoria(boolean buscarReceita) {
        Map<String, BigDecimal> totais = transacoes.stream()
                .filter(t -> t.isReceita() == buscarReceita)
                .collect(Collectors.groupingBy(Transacao::getCategoria, 
                         Collectors.reducing(BigDecimal.ZERO, Transacao::getValor, BigDecimal::add)));
        
        totais.forEach((cat, total) -> System.out.println("Categoria: " + cat + " | Total: R$ " + total));
    }

    public List<Transacao> getTodas() { return transacoes; }
}
