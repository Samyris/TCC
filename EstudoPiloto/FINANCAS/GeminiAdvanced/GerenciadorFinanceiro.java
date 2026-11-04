import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class GerenciadorFinanceiro {
    private List<Transacao> transacoes;
    private int proximoId;

    public GerenciadorFinanceiro() {
        this.transacoes = new ArrayList<>();
        this.proximoId = 1;
    }

    // Adicionar transação
    public void adicionarTransacao(String tipo, double valor, LocalDate data, String categoria) {
        Transacao novaTransacao = new Transacao(proximoId++, tipo, valor, data, categoria);
        transacoes.add(novaTransacao);
        System.out.println("Transação registrada com sucesso! ID: " + novaTransacao.getId());
    }

    // Atualizar transação
    public boolean atualizarTransacao(int id, double novoValor, LocalDate novaData, String novaCategoria) {
        for (Transacao t : transacoes) {
            if (t.getId() == id) {
                t.setValor(novoValor);
                t.setData(novaData);
                t.setCategoria(novaCategoria);
                System.out.println("Transação atualizada com sucesso.");
                return true;
            }
        }
        System.out.println("Transação não encontrada.");
        return false;
    }

    // Excluir transação
    public boolean excluirTransacao(int id) {
        boolean removido = transacoes.removeIf(t -> t.getId() == id);
        if (removido) {
            System.out.println("Transação excluída com sucesso.");
        } else {
            System.out.println("Transação não encontrada.");
        }
        return removido;
    }

    // Visualizar saldo atual
    public double calcularSaldo() {
        double receitas = transacoes.stream()
                .filter(t -> t.getTipo().equals("RECEITA"))
                .mapToDouble(Transacao::getValor)
                .sum();
        
        double despesas = transacoes.stream()
                .filter(t -> t.getTipo().equals("DESPESA"))
                .mapToDouble(Transacao::getValor)
                .sum();

        return receitas - despesas;
    }

    // Visualizar por categoria (Receitas ou Despesas)
    public void exibirPorCategoria(String tipo) {
        System.out.println("\n--- Resumo de " + tipo + " por Categoria ---");
        Map<String, Double> resumo = transacoes.stream()
                .filter(t -> t.getTipo().equals(tipo.toUpperCase()))
                .collect(Collectors.groupingBy(
                        Transacao::getCategoria,
                        Collectors.summingDouble(Transacao::getValor)
                ));

        if (resumo.isEmpty()) {
            System.out.println("Nenhum registro encontrado para " + tipo + ".");
        } else {
            resumo.forEach((categoria, total) -> 
                System.out.printf("Categoria: %s | Total: R$ %.2f\n", categoria, total));
        }
    }

    // Gerar relatório financeiro
    public void gerarRelatorioDetalhado() {
        System.out.println("\n========== RELATÓRIO FINANCEIRO ==========");
        if (transacoes.isEmpty()) {
            System.out.println("Não há transações registradas.");
            return;
        }

        System.out.println("--- Todas as Transações ---");
        transacoes.forEach(System.out::println);

        double totalReceitas = transacoes.stream()
                .filter(t -> t.getTipo().equals("RECEITA"))
                .mapToDouble(Transacao::getValor).sum();

        double totalDespesas = transacoes.stream()
                .filter(t -> t.getTipo().equals("DESPESA"))
                .mapToDouble(Transacao::getValor).sum();

        System.out.println("\n--- Resumo ---");
        System.out.printf("Total de Receitas: R$ %.2f\n", totalReceitas);
        System.out.printf("Total de Despesas: R$ %.2f\n", totalDespesas);
        System.out.printf("Saldo Atual: R$ %.2f\n", calcularSaldo());
        System.out.println("==========================================");
    }
}