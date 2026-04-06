import java.util.*;
import java.time.LocalDate;

// Classe base para transações
abstract class Transacao {
    protected double valor;
    protected LocalDate data;
    protected String categoria;

    public Transacao(double valor, LocalDate data, String categoria) {
        this.valor = valor;
        this.data = data;
        this.categoria = categoria;
    }

    public double getValor() { return valor; }
    public LocalDate getData() { return data; }
    public String getCategoria() { return categoria; }

    public void setValor(double valor) { this.valor = valor; }
    public void setData(LocalDate data) { this.data = data; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    @Override
    public String toString() {
        return "Valor: " + valor + ", Data: " + data + ", Categoria: " + categoria;
    }
}

// Receita
class Receita extends Transacao {
    public Receita(double valor, LocalDate data, String categoria) {
        super(valor, data, categoria);
    }
}

// Despesa
class Despesa extends Transacao {
    public Despesa(double valor, LocalDate data, String categoria) {
        super(valor, data, categoria);
    }
}

// Sistema de Finanças
class SistemaFinanceiro {
    private List<Receita> receitas = new ArrayList<>();
    private List<Despesa> despesas = new ArrayList<>();

    // Adicionar
    public void adicionarReceita(double valor, LocalDate data, String categoria) {
        receitas.add(new Receita(valor, data, categoria));
    }

    public void adicionarDespesa(double valor, LocalDate data, String categoria) {
        despesas.add(new Despesa(valor, data, categoria));
    }

    // Atualizar
    public void atualizarReceita(int index, double valor, LocalDate data, String categoria) {
        if (index >= 0 && index < receitas.size()) {
            Receita r = receitas.get(index);
            r.setValor(valor);
            r.setData(data);
            r.setCategoria(categoria);
        }
    }

    public void atualizarDespesa(int index, double valor, LocalDate data, String categoria) {
        if (index >= 0 && index < despesas.size()) {
            Despesa d = despesas.get(index);
            d.setValor(valor);
            d.setData(data);
            d.setCategoria(categoria);
        }
    }

    // Excluir
    public void excluirReceita(int index) {
        if (index >= 0 && index < receitas.size()) receitas.remove(index);
    }

    public void excluirDespesa(int index) {
        if (index >= 0 && index < despesas.size()) despesas.remove(index);
    }

    // Saldo atual
    public double calcularSaldo() {
        double totalReceitas = receitas.stream().mapToDouble(Receita::getValor).sum();
        double totalDespesas = despesas.stream().mapToDouble(Despesa::getValor).sum();
        return totalReceitas - totalDespesas;
    }

    // Visualizar por categoria
    public void visualizarReceitasPorCategoria(String categoria) {
        receitas.stream()
                .filter(r -> r.getCategoria().equalsIgnoreCase(categoria))
                .forEach(System.out::println);
    }

    public void visualizarDespesasPorCategoria(String categoria) {
        despesas.stream()
                .filter(d -> d.getCategoria().equalsIgnoreCase(categoria))
                .forEach(System.out::println);
    }

    // Relatório financeiro
    public void gerarRelatorio() {
        System.out.println("=== Relatório Financeiro ===");
        System.out.println("Receitas:");
        receitas.forEach(System.out::println);
        System.out.println("Despesas:");
        despesas.forEach(System.out::println);
        System.out.println("Saldo atual: " + calcularSaldo());
    }
}

// Programa principal
public class Main {
    public static void main(String[] args) {
        SistemaFinanceiro sistema = new SistemaFinanceiro();

        sistema.adicionarReceita(5000, LocalDate.of(2026, 4, 1), "Salário");
        sistema.adicionarDespesa(1500, LocalDate.of(2026, 4, 2), "Aluguel");
        sistema.adicionarDespesa(500, LocalDate.of(2026, 4, 3), "Supermercado");

        sistema.gerarRelatorio();

        System.out.println("\nDespesas na categoria 'Supermercado':");
        sistema.visualizarDespesasPorCategoria("Supermercado");

        System.out.println("\nSaldo atual: " + sistema.calcularSaldo());
    }
}
