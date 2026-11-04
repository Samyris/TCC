import java.time.LocalDate;
import java.time.Month;
import java.time.format.TextStyle;
import java.util.*;
import java.util.stream.Collectors;

public class GerenciadorFinancas {
    private List<Receita> receitas;
    private List<Despesa> despesas;

    public GerenciadorFinancas() {
        this.receitas = new ArrayList<>();
        this.despesas = new ArrayList<>();
    }

    // ─── RECEITAS ────────────────────────────────────────────────────────────

    public Receita adicionarReceita(double valor, LocalDate data, Categoria categoria, String descricao) {
        Receita r = new Receita(valor, data, categoria, descricao);
        receitas.add(r);
        return r;
    }

    public boolean atualizarReceita(String id, Double novoValor, LocalDate novaData,
                                     Categoria novaCategoria, String novaDescricao) {
        Receita r = buscarReceitaPorId(id);
        if (r == null) return false;
        if (novoValor != null)    r.setValor(novoValor);
        if (novaData != null)     r.setData(novaData);
        if (novaCategoria != null) r.setCategoria(novaCategoria);
        if (novaDescricao != null && !novaDescricao.isBlank()) r.setDescricao(novaDescricao);
        return true;
    }

    public boolean excluirReceita(String id) {
        return receitas.removeIf(r -> r.getId().equalsIgnoreCase(id));
    }

    public Receita buscarReceitaPorId(String id) {
        return receitas.stream()
            .filter(r -> r.getId().equalsIgnoreCase(id))
            .findFirst().orElse(null);
    }

    public List<Receita> getReceitas() {
        return Collections.unmodifiableList(receitas);
    }

    public List<Receita> getReceitasPorCategoria(Categoria cat) {
        return receitas.stream()
            .filter(r -> r.getCategoria() == cat)
            .collect(Collectors.toList());
    }

    // ─── DESPESAS ────────────────────────────────────────────────────────────

    public Despesa adicionarDespesa(double valor, LocalDate data, Categoria categoria, String descricao) {
        Despesa d = new Despesa(valor, data, categoria, descricao);
        despesas.add(d);
        return d;
    }

    public boolean atualizarDespesa(String id, Double novoValor, LocalDate novaData,
                                     Categoria novaCategoria, String novaDescricao) {
        Despesa d = buscarDespesaPorId(id);
        if (d == null) return false;
        if (novoValor != null)    d.setValor(novoValor);
        if (novaData != null)     d.setData(novaData);
        if (novaCategoria != null) d.setCategoria(novaCategoria);
        if (novaDescricao != null && !novaDescricao.isBlank()) d.setDescricao(novaDescricao);
        return true;
    }

    public boolean excluirDespesa(String id) {
        return despesas.removeIf(d -> d.getId().equalsIgnoreCase(id));
    }

    public Despesa buscarDespesaPorId(String id) {
        return despesas.stream()
            .filter(d -> d.getId().equalsIgnoreCase(id))
            .findFirst().orElse(null);
    }

    public List<Despesa> getDespesas() {
        return Collections.unmodifiableList(despesas);
    }

    public List<Despesa> getDespesasPorCategoria(Categoria cat) {
        return despesas.stream()
            .filter(d -> d.getCategoria() == cat)
            .collect(Collectors.toList());
    }

    // ─── SALDOS E TOTAIS ─────────────────────────────────────────────────────

    public double getTotalReceitas() {
        return receitas.stream().mapToDouble(Transacao::getValor).sum();
    }

    public double getTotalDespesas() {
        return despesas.stream().mapToDouble(Transacao::getValor).sum();
    }

    public double getSaldoAtual() {
        return getTotalReceitas() - getTotalDespesas();
    }

    public Map<Categoria, Double> getTotaisDespesasPorCategoria() {
        return despesas.stream()
            .collect(Collectors.groupingBy(Transacao::getCategoria,
                Collectors.summingDouble(Transacao::getValor)));
    }

    public Map<Categoria, Double> getTotaisReceitasPorCategoria() {
        return receitas.stream()
            .collect(Collectors.groupingBy(Transacao::getCategoria,
                Collectors.summingDouble(Transacao::getValor)));
    }

    // ─── RELATÓRIO POR PERÍODO ───────────────────────────────────────────────

    public List<Receita> getReceitasPorPeriodo(LocalDate inicio, LocalDate fim) {
        return receitas.stream()
            .filter(r -> !r.getData().isBefore(inicio) && !r.getData().isAfter(fim))
            .sorted(Comparator.comparing(Transacao::getData))
            .collect(Collectors.toList());
    }

    public List<Despesa> getDespesasPorPeriodo(LocalDate inicio, LocalDate fim) {
        return despesas.stream()
            .filter(d -> !d.getData().isBefore(inicio) && !d.getData().isAfter(fim))
            .sorted(Comparator.comparing(Transacao::getData))
            .collect(Collectors.toList());
    }

    public List<Receita> getReceitasOrdenadas() {
        return receitas.stream()
            .sorted(Comparator.comparing(Transacao::getData).reversed())
            .collect(Collectors.toList());
    }

    public List<Despesa> getDespesasOrdenadas() {
        return despesas.stream()
            .sorted(Comparator.comparing(Transacao::getData).reversed())
            .collect(Collectors.toList());
    }
}
