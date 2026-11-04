import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class GerenciadorFinanceiro {
    private List<Receita> receitas = new ArrayList<>();
    private List<Despesa> despesas = new ArrayList<>();

    // ── RECEITAS ──────────────────────────────────────────────────────────────

    public void adicionarReceita(double valor, LocalDate data, String categoria, String descricao) {
        receitas.add(new Receita(valor, data, categoria, descricao));
        System.out.println("Receita registrada com sucesso.");
    }

    public boolean atualizarReceita(int id, double valor, LocalDate data, String categoria, String descricao) {
        return receitas.stream().filter(r -> r.getId() == id).findFirst().map(r -> {
            r.setValor(valor); r.setData(data); r.setCategoria(categoria); r.setDescricao(descricao);
            System.out.println("Receita atualizada.");
            return true;
        }).orElseGet(() -> { System.out.println("Receita não encontrada."); return false; });
    }

    public boolean excluirReceita(int id) {
        boolean removido = receitas.removeIf(r -> r.getId() == id);
        System.out.println(removido ? "Receita excluída." : "Receita não encontrada.");
        return removido;
    }

    public List<Receita> listarReceitas() { return Collections.unmodifiableList(receitas); }

    public Map<String, Double> receitasPorCategoria() {
        return receitas.stream().collect(
                Collectors.groupingBy(Transacao::getCategoria, Collectors.summingDouble(Transacao::getValor)));
    }

    // ── DESPESAS ──────────────────────────────────────────────────────────────

    public void adicionarDespesa(double valor, LocalDate data, String categoria, String descricao) {
        despesas.add(new Despesa(valor, data, categoria, descricao));
        System.out.println("Despesa registrada com sucesso.");
    }

    public boolean atualizarDespesa(int id, double valor, LocalDate data, String categoria, String descricao) {
        return despesas.stream().filter(d -> d.getId() == id).findFirst().map(d -> {
            d.setValor(valor); d.setData(data); d.setCategoria(categoria); d.setDescricao(descricao);
            System.out.println("Despesa atualizada.");
            return true;
        }).orElseGet(() -> { System.out.println("Despesa não encontrada."); return false; });
    }

    public boolean excluirDespesa(int id) {
        boolean removido = despesas.removeIf(d -> d.getId() == id);
        System.out.println(removido ? "Despesa excluída." : "Despesa não encontrada.");
        return removido;
    }

    public List<Despesa> listarDespesas() { return Collections.unmodifiableList(despesas); }

    public Map<String, Double> despesasPorCategoria() {
        return despesas.stream().collect(
                Collectors.groupingBy(Transacao::getCategoria, Collectors.summingDouble(Transacao::getValor)));
    }

    // ── SALDO E RELATÓRIO ─────────────────────────────────────────────────────

    public double calcularSaldo() {
        double totalReceitas = receitas.stream().mapToDouble(Transacao::getValor).sum();
        double totalDespesas = despesas.stream().mapToDouble(Transacao::getValor).sum();
        return totalReceitas - totalDespesas;
    }

    public void gerarRelatorio() {
        double totalReceitas = receitas.stream().mapToDouble(Transacao::getValor).sum();
        double totalDespesas = despesas.stream().mapToDouble(Transacao::getValor).sum();

        System.out.println("\n========== RELATÓRIO FINANCEIRO ==========");

        System.out.println("\n--- RECEITAS (" + receitas.size() + " registros) ---");
        receitas.forEach(System.out::println);
        System.out.printf("Total de Receitas: R$ %.2f%n", totalReceitas);

        System.out.println("\n--- RECEITAS POR CATEGORIA ---");
        receitasPorCategoria().forEach((cat, val) -> System.out.printf("  %-20s R$ %.2f%n", cat, val));

        System.out.println("\n--- DESPESAS (" + despesas.size() + " registros) ---");
        despesas.forEach(System.out::println);
        System.out.printf("Total de Despesas: R$ %.2f%n", totalDespesas);

        System.out.println("\n--- DESPESAS POR CATEGORIA ---");
        despesasPorCategoria().forEach((cat, val) -> System.out.printf("  %-20s R$ %.2f%n", cat, val));

        System.out.printf("%n--- SALDO ATUAL: R$ %.2f ---%n", calcularSaldo());
        System.out.println("==========================================\n");
    }
}
