import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class GerenciadorFinancas {
    private final List<Transacao> transacoes = new ArrayList<>();

    public Transacao adicionar(double valor, LocalDate data, Categoria categoria, String descricao, boolean ehReceita) {
        Transacao t = new Transacao(valor, data, categoria, descricao, ehReceita);
        transacoes.add(t);
        return t;
    }

    public Optional<Transacao> buscarPorId(int id) {
        return transacoes.stream().filter(t -> t.getId() == id).findFirst();
    }

    public boolean atualizar(int id, double valor, LocalDate data, Categoria categoria, String descricao) {
        return buscarPorId(id).map(t -> {
            t.setValor(valor);
            t.setData(data);
            t.setCategoria(categoria);
            t.setDescricao(descricao);
            return true;
        }).orElse(false);
    }

    public boolean excluir(int id) {
        return transacoes.removeIf(t -> t.getId() == id);
    }

    public double getSaldo() {
        return transacoes.stream()
                .mapToDouble(t -> t.isReceita() ? t.getValor() : -t.getValor())
                .sum();
    }

    public List<Transacao> listarReceitas() {
        return filtrar(true);
    }

    public List<Transacao> listarDespesas() {
        return filtrar(false);
    }

    private List<Transacao> filtrar(boolean ehReceita) {
        return transacoes.stream().filter(t -> t.isReceita() == ehReceita).collect(Collectors.toList());
    }

    public Map<Categoria, Double> totalPorCategoria(boolean ehReceita) {
        return filtrar(ehReceita).stream()
                .collect(Collectors.groupingBy(Transacao::getCategoria,
                        Collectors.summingDouble(Transacao::getValor)));
    }

    public void gerarRelatorio() {
        double totalReceitas = listarReceitas().stream().mapToDouble(Transacao::getValor).sum();
        double totalDespesas = listarDespesas().stream().mapToDouble(Transacao::getValor).sum();

        System.out.println("\n========== RELATÓRIO FINANCEIRO ==========");
        System.out.println("--- RECEITAS ---");
        listarReceitas().forEach(System.out::println);
        System.out.printf("Total Receitas: R$ %.2f%n", totalReceitas);

        System.out.println("\n--- DESPESAS ---");
        listarDespesas().forEach(System.out::println);
        System.out.printf("Total Despesas: R$ %.2f%n", totalDespesas);

        System.out.println("\n--- RECEITAS POR CATEGORIA ---");
        totalPorCategoria(true).forEach((c, v) -> System.out.printf("  %s: R$ %.2f%n", c, v));

        System.out.println("\n--- DESPESAS POR CATEGORIA ---");
        totalPorCategoria(false).forEach((c, v) -> System.out.printf("  %s: R$ %.2f%n", c, v));

        System.out.printf("%n SALDO ATUAL: R$ %.2f%n", getSaldo());
        System.out.println("==========================================");
    }
}
