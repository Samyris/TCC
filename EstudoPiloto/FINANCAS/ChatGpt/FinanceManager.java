import java.time.LocalDate;
import java.util.*;

public class FinanceManager {

    private List<Receita> receitas = new ArrayList<>();
    private List<Despesa> despesas = new ArrayList<>();
    private int nextId = 1;

    public void adicionarReceita(double valor, LocalDate data, Categoria categoria) {
        receitas.add(new Receita(nextId++, valor, data, categoria));
    }

    public void adicionarDespesa(double valor, LocalDate data, Categoria categoria) {
        despesas.add(new Despesa(nextId++, valor, data, categoria));
    }

    public void atualizarReceita(int id, double valor, LocalDate data, Categoria categoria) {
        for (Receita r : receitas) {
            if (r.getId() == id) {
                r.setValor(valor);
                r.setData(data);
                r.setCategoria(categoria);
            }
        }
    }

    public void atualizarDespesa(int id, double valor, LocalDate data, Categoria categoria) {
        for (Despesa d : despesas) {
            if (d.getId() == id) {
                d.setValor(valor);
                d.setData(data);
                d.setCategoria(categoria);
            }
        }
    }

    public void removerReceita(int id) {
        receitas.removeIf(r -> r.getId() == id);
    }

    public void removerDespesa(int id) {
        despesas.removeIf(d -> d.getId() == id);
    }

    public double calcularSaldo() {

        double totalReceitas = receitas.stream()
                .mapToDouble(Receita::getValor)
                .sum();

        double totalDespesas = despesas.stream()
                .mapToDouble(Despesa::getValor)
                .sum();

        return totalReceitas - totalDespesas;
    }

    public void despesasPorCategoria() {

        Map<Categoria, Double> mapa = new HashMap<>();

        for (Despesa d : despesas) {
            mapa.put(d.getCategoria(),
                    mapa.getOrDefault(d.getCategoria(), 0.0) + d.getValor());
        }

        mapa.forEach((cat, valor) ->
                System.out.println(cat + ": " + valor));
    }

    public void receitasPorCategoria() {

        Map<Categoria, Double> mapa = new HashMap<>();

        for (Receita r : receitas) {
            mapa.put(r.getCategoria(),
                    mapa.getOrDefault(r.getCategoria(), 0.0) + r.getValor());
        }

        mapa.forEach((cat, valor) ->
                System.out.println(cat + ": " + valor));
    }

    public void gerarRelatorio() {

        System.out.println("\n=== RELATÓRIO FINANCEIRO ===");

        System.out.println("\nReceitas:");
        receitas.forEach(System.out::println);

        System.out.println("\nDespesas:");
        despesas.forEach(System.out::println);

        System.out.println("\nSaldo Atual: " + calcularSaldo());
    }

    public void listarReceitas() {
        receitas.forEach(System.out::println);
    }

    public void listarDespesas() {
        despesas.forEach(System.out::println);
    }
}