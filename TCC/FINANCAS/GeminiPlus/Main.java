import java.math.BigDecimal;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        FinanceService financeService = new FinanceService();

        // 1. Registrando Receitas
        Transaction salario = new Transaction("Salário Mensal", new BigDecimal("5500.00"), LocalDate.of(2026, 4, 5), "Salário", TransactionType.INCOME);
        Transaction freela = new Transaction("Projeto Freelance", new BigDecimal("1200.00"), LocalDate.of(2026, 4, 10), "Extra", TransactionType.INCOME);
        
        financeService.addTransaction(salario);
        financeService.addTransaction(freela);

        // 2. Registrando Despesas
        Transaction aluguel = new Transaction("Aluguel", new BigDecimal("1500.00"), LocalDate.of(2026, 4, 8), "Moradia", TransactionType.EXPENSE);
        Transaction mercado = new Transaction("Compras Supermercado", new BigDecimal("800.00"), LocalDate.of(2026, 4, 12), "Alimentação", TransactionType.EXPENSE);
        Transaction ifood = new Transaction("Delivery", new BigDecimal("150.00"), LocalDate.of(2026, 4, 15), "Alimentação", TransactionType.EXPENSE);
        
        financeService.addTransaction(aluguel);
        financeService.addTransaction(mercado);
        financeService.addTransaction(ifood);

        // 3. Atualizando uma transação (Ex: O delivery foi mais caro que o esperado)
        Transaction ifoodAtualizado = new Transaction("Delivery", new BigDecimal("180.00"), LocalDate.of(2026, 4, 15), "Alimentação", TransactionType.EXPENSE);
        financeService.updateTransaction(ifood.getId(), ifoodAtualizado);

        // 4. Excluindo uma transação (Ex: Projeto freelance foi cancelado antes de receber)
        financeService.deleteTransaction(freela.getId());

        // 5, 6, 7 e 8. Gerando o relatório completo (Saldo, Agrupamentos e Detalhamentos)
        financeService.printFinancialReport();
    }
}