import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class GerenciadorFinanceiro {
    private List<Transacao> transacoes = new ArrayList<>();

    public void adicionar(Transacao t) {
        transacoes.add(t);
    }

    public boolean excluir(int id) {
        return transacoes.removeIf(t -> t.getId() == id);
    }

    public Transacao buscarPorId(int id) {
        return transacoes.stream().filter(t -> t.getId() == id).findFirst().orElse(null);
    }

    public double calcularSaldo() {
        double receitas = transacoes.stream()
                .filter(t -> t.getTipo().equals("Receita"))
                .mapToDouble(Transacao::getValor).sum();
        double despesas = transacoes.stream()
                .filter(t -> t.getTipo().equals("Despesa"))
                .mapToDouble(Transacao::getValor).sum();
        return receitas - despesas;
    }

    public List<Transacao> filtrarPorCategoria(String categoria, String tipo) {
        return transacoes.stream()
                .filter(t -> t.getTipo().equalsIgnoreCase(tipo) && t.getCategoria().equalsIgnoreCase(categoria))
                .collect(Collectors.toList());
    }

    public void gerarRelatorioGeral() {
        System.out.println("\n=== RELATÓRIO FINANCEIRO ===");
        transacoes.forEach(System.out::println);
        System.out.println("----------------------------");
        System.out.printf("SALDO ATUAL: R$ %.2f\n", calcularSaldo());
        System.out.println("============================\n");
    }
}