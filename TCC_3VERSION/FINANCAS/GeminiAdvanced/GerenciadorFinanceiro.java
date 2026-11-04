import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class GerenciadorFinanceiro {
    private List<Transacao> transacoes;

    public GerenciadorFinanceiro() {
        this.transacoes = new ArrayList<>();
    }

    // 1 e 2: Registrar Receitas e Despesas
    public Transacao registrarTransacao(Transacao transacao) {
        transacoes.add(transacao);
        return transacao;
    }

    // 3: Atualizar Transação
    public boolean atualizarTransacao(int id, double novoValor, LocalDate novaData, String novaCategoria, String novaDescricao) {
        Optional<Transacao> transacaoOpt = transacoes.stream().filter(t -> t.getId() == id)
                .findFirst();

        if (transacaoOpt.isPresent()) {
            Transacao t = transacaoOpt.get();
            t.setValor(novoValor);
            if (novaData != null) t.setData(novaData);
            if (novaCategoria != null) t.setCategoria(novaCategoria);
            return true;
        }
        return false;
    }

    // 4: Excluir Transação
    public boolean excluirTransacao(int id) {
        return transacoes.removeIf(t -> t.getId() == id);
    }

    // 5: Visualizar Saldo Atual
    public double calcularSaldoAtual() {
        return somarPorTipo("Receita") - somarPorTipo("Despesa");
    }

    // 6 e 7: Visualizar por Categoria
    public Map<String, Double> agruparPorCategoria(String tipo) {
        return transacoes.stream()
                .filter(t -> t.getTipo().equals(tipo))
                .collect(Collectors.groupingBy(
                        Transacao::getCategoria,
                        Collectors.summingDouble(Transacao::getValor)
                ));
    }

    // Auxiliar para soma total
    private double somarPorTipo(String tipo) {
        return transacoes.stream()
                .filter(t -> t.getTipo().equals(tipo))
                .mapToDouble(Transacao::getValor)
                .sum();
    }

    // 8: Geração de Relatório Financeiro
    public void gerarRelatorio() {
        System.out.println("\n========== RELATÓRIO FINANCEIRO ==========");
        
        System.out.println("\n--- RECEITAS POR CATEGORIA ---");
        agruparPorCategoria("Receita").forEach((cat, valor) ->
            System.out.printf("%s: R$ %.2f\n", cat, valor));

        System.out.println("\n--- DESPESAS POR CATEGORIA ---");
        agruparPorCategoria("Despesa").forEach((cat, valor) ->
            System.out.printf("%s: R$ %.2f\n", cat, valor));

        System.out.println("\n--- RESUMO ---");
        System.out.printf("Total de Receitas: R$ %.2f\n", somarPorTipo("Receita"));
        System.out.printf("Total de Despesas: R$ %.2f\n", somarPorTipo("Despesa"));
        System.out.printf("SALDO ATUAL: R$ %.2f\n", calcularSaldoAtual());
        System.out.println("==========================================\n");
    }
    
    public List<Transacao> listarTodas() {
        return Collections.unmodifiableList(transacoes);
    }
}