import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

// GerenciadorFinanceiro.java
class GerenciadorFinanceiro {
    private List<Transacao> transacoes;

    public GerenciadorFinanceiro() {
        this.transacoes = new ArrayList<>();
    }

    public void adicionarTransacao(String descricao, double valor, LocalDate data, String categoria, TipoTransacao tipo) {
        Transacao novaTransacao = new Transacao(descricao, valor, data, categoria, tipo);
        transacoes.add(novaTransacao);
        System.out.println("Transação registrada com sucesso! (ID: " + novaTransacao.getId() + ")");
    }

    public void atualizarTransacao(int id, String descricao, double valor, LocalDate data, String categoria) {
        Transacao transacao = buscarPorId(id);
        if (transacao != null) {
            transacao.setDescricao(descricao);
            transacao.setValor(valor);
            transacao.setData(data);
            transacao.setCategoria(categoria);
            System.out.println("Transação atualizada com sucesso!");
        } else {
            System.out.println("Transação não encontrada.");
        }
    }

    public void excluirTransacao(int id) {
        Transacao transacao = buscarPorId(id);
        if (transacao != null) {
            transacoes.remove(transacao);
            System.out.println("Transação excluída com sucesso!");
        } else {
            System.out.println("Transação não encontrada.");
        }
    }

    public double calcularSaldoAtual() {
        return transacoes.stream()
                .mapToDouble(t -> t.getTipo() == TipoTransacao.RECEITA ? t.getValor() : -t.getValor())
                .sum();
    }

    public void exibirTransacoesPorCategoria(TipoTransacao tipo) {
        Map<String, Double> totalPorCategoria = transacoes.stream()
                .filter(t -> t.getTipo() == tipo)
                .collect(Collectors.groupingBy(
                        Transacao::getCategoria,
                        Collectors.summingDouble(Transacao::getValor)
                ));

        if (totalPorCategoria.isEmpty()) {
            System.out.println("Nenhuma transação encontrada para este tipo.");
            return;
        }

        System.out.println("\n--- " + tipo + " POR CATEGORIA ---");
        totalPorCategoria.forEach((categoria, total) -> 
            System.out.printf("Categoria: %s | Total: R$ %.2f\n", categoria, total)
        );
    }

    public void gerarRelatorioGeral() {
        System.out.println("\n========== RELATÓRIO FINANCEIRO DETALHADO ==========");
        double totalReceitas = 0;
        double totalDespesas = 0;

        System.out.println("\n[ RECEITAS ]");
        for (Transacao t : transacoes) {
            if (t.getTipo() == TipoTransacao.RECEITA) {
                System.out.println(t);
                totalReceitas += t.getValor();
            }
        }

        System.out.println("\n[ DESPESAS ]");
        for (Transacao t : transacoes) {
            if (t.getTipo() == TipoTransacao.DESPESA) {
                System.out.println(t);
                totalDespesas += t.getValor();
            }
        }

        System.out.println("\n----------------------------------------------------");
        System.out.printf("Total de Receitas: R$ %.2f\n", totalReceitas);
        System.out.printf("Total de Despesas: R$ %.2f\n", totalDespesas);
        System.out.printf("SALDO ATUAL: R$ %.2f\n", calcularSaldoAtual());
        System.out.println("====================================================");
    }

    private Transacao buscarPorId(int id) {
        return transacoes.stream().filter(t -> t.getId() == id).findFirst().orElse(null);
    }
}