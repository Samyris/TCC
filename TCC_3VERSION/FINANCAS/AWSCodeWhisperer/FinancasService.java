import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class FinancasService {
    private final List<Transacao> transacoes = new ArrayList<>();

    public Transacao adicionar(double valor, LocalDate data, Categoria categoria, String tipo, String descricao) {
        Transacao t = new Transacao(valor, data, categoria, tipo, descricao);
        transacoes.add(t);
        return t;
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

    public Optional<Transacao> buscarPorId(int id) {
        return transacoes.stream().filter(t -> t.getId() == id).findFirst();
    }

    public List<Transacao> listarPorTipo(String tipo) {
        return transacoes.stream().filter(t -> t.getTipo().equals(tipo)).collect(Collectors.toList());
    }

    public Map<Categoria, List<Transacao>> agruparPorCategoria(String tipo) {
        return listarPorTipo(tipo).stream().collect(Collectors.groupingBy(Transacao::getCategoria));
    }

    public double calcularSaldo() {
        double receitas = listarPorTipo("RECEITA").stream().mapToDouble(Transacao::getValor).sum();
        double despesas = listarPorTipo("DESPESA").stream().mapToDouble(Transacao::getValor).sum();
        return receitas - despesas;
    }

    public void gerarRelatorio() {
        double totalReceitas = listarPorTipo("RECEITA").stream().mapToDouble(Transacao::getValor).sum();
        double totalDespesas = listarPorTipo("DESPESA").stream().mapToDouble(Transacao::getValor).sum();

        System.out.println("\n========== RELATÓRIO FINANCEIRO ==========");
        System.out.println("--- RECEITAS ---");
        listarPorTipo("RECEITA").forEach(System.out::println);
        System.out.printf("Total Receitas: R$ %.2f%n", totalReceitas);

        System.out.println("\n--- DESPESAS ---");
        listarPorTipo("DESPESA").forEach(System.out::println);
        System.out.printf("Total Despesas: R$ %.2f%n", totalDespesas);

        System.out.printf("\nSALDO ATUAL: R$ %.2f%n", calcularSaldo());
        System.out.println("==========================================");
    }
}
