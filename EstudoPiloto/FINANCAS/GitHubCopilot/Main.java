import java.time.LocalDate;
import java.util.*;

// Classe base para transações
abstract class Transaction {
    private double valor;
    private LocalDate data;
    private String categoria;

    public Transaction(double valor, LocalDate data, String categoria) {
        this.valor = valor;
        this.data = data;
        this.categoria = categoria;
    }

    public double getValor() { return valor; }
    public void setValor(double valor) { this.valor = valor; }

    public LocalDate getData() { return data; }
    public void setData(LocalDate data) { this.data = data; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    @Override
    public String toString() {
        return "Valor: " + valor + ", Data: " + data + ", Categoria: " + categoria;
    }
}

// Receita
class Income extends Transaction {
    public Income(double valor, LocalDate data, String categoria) {
        super(valor, data, categoria);
    }
}

// Despesa
class Expense extends Transaction {
    public Expense(double valor, LocalDate data, String categoria) {
        super(valor, data, categoria);
    }
}

// Gerenciador financeiro
class FinanceManager {
    private List<Income> receitas = new ArrayList<>();
    private List<Expense> despesas = new ArrayList<>();

    // Adicionar
    public void addIncome(Income income) { receitas.add(income); }
    public void addExpense(Expense expense) { despesas.add(expense); }

    // Atualizar
    public void updateIncome(int index, Income income) {
        if(index >= 0 && index < receitas.size()) receitas.set(index, income);
    }
    public void updateExpense(int index, Expense expense) {
        if(index >= 0 && index < despesas.size()) despesas.set(index, expense);
    }

    // Excluir
    public void deleteIncome(int index) {
        if(index >= 0 && index < receitas.size()) receitas.remove(index);
    }
    public void deleteExpense(int index) {
        if(index >= 0 && index < despesas.size()) despesas.remove(index);
    }

    // Saldo atual
    public double getSaldo() {
        double totalReceitas = receitas.stream().mapToDouble(Income::getValor).sum();
        double totalDespesas = despesas.stream().mapToDouble(Expense::getValor).sum();
        return totalReceitas - totalDespesas;
    }

    // Visualização por categoria
    public void viewExpensesByCategory(String categoria) {
        despesas.stream()
                .filter(e -> e.getCategoria().equalsIgnoreCase(categoria))
                .forEach(System.out::println);
    }

    public void viewIncomesByCategory(String categoria) {
        receitas.stream()
                .filter(r -> r.getCategoria().equalsIgnoreCase(categoria))
                .forEach(System.out::println);
    }

    // Relatório financeiro
    public void generateReport() {
        System.out.println("=== Relatório Financeiro ===");
        System.out.println("Receitas:");
        receitas.forEach(System.out::println);
        System.out.println("\nDespesas:");
        despesas.forEach(System.out::println);
        System.out.println("\nSaldo atual: " + getSaldo());
    }
}

// Programa principal
public class Main {
    public static void main(String[] args) {
        FinanceManager fm = new FinanceManager();

        // Exemplos de uso
        fm.addIncome(new Income(5000, LocalDate.of(2026, 3, 1), "Salário"));
        fm.addExpense(new Expense(1200, LocalDate.of(2026, 3, 5), "Aluguel"));
        fm.addExpense(new Expense(300, LocalDate.of(2026, 3, 7), "Supermercado"));

        fm.generateReport();

        System.out.println("\nDespesas na categoria 'Supermercado':");
        fm.viewExpensesByCategory("Supermercado");

        System.out.println("\nSaldo atual: " + fm.getSaldo());
    }
}