import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

public class FinanceService {
    private final List<Transaction> transactions;

    public FinanceService() {
        this.transactions = new ArrayList<>();
    }

    // --- CRUD ---

    public void addTransaction(Transaction transaction) {
        if (transaction.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O valor deve ser maior que zero.");
        }
        transactions.add(transaction);
    }

    public boolean updateTransaction(String id, Transaction updatedData) {
        Optional<Transaction> existingOpt = transactions.stream()
                .filter(t -> t.getId().equals(id))
                .findFirst();

        if (existingOpt.isPresent()) {
            Transaction t = existingOpt.get();
            t.setDescription(updatedData.getDescription());
            t.setAmount(updatedData.getAmount());
            t.setDate(updatedData.getDate());
            t.setCategory(updatedData.getCategory());
            t.setType(updatedData.getType());
            return true;
        }
        return false;
    }

    public boolean deleteTransaction(String id) {
        return transactions.removeIf(t -> t.getId().equals(id));
    }

    public List<Transaction> getAllTransactions() {
        return Collections.unmodifiableList(transactions);
    }

    // --- VISUALIZAÇÕES E CÁLCULOS ---

    public BigDecimal getCurrentBalance() {
        BigDecimal totalIncome = calculateTotalByType(TransactionType.INCOME);
        BigDecimal totalExpense = calculateTotalByType(TransactionType.EXPENSE);
        return totalIncome.subtract(totalExpense);
    }

    public Map<String, BigDecimal> getExpensesByCategory() {
        return groupByCategoryAndType(TransactionType.EXPENSE);
    }

    public Map<String, BigDecimal> getIncomesByCategory() {
        return groupByCategoryAndType(TransactionType.INCOME);
    }

    // --- RELATÓRIO ---

    public void printFinancialReport() {
        System.out.println("========================================");
        System.out.println("          RELATÓRIO FINANCEIRO          ");
        System.out.println("========================================");
        
        System.out.println("\n--- DETALHAMENTO DE RECEITAS ---");
        transactions.stream()
                .filter(t -> t.getType() == TransactionType.INCOME)
                .forEach(System.out::println);

        System.out.println("\n--- DETALHAMENTO DE DESPESAS ---");
        transactions.stream()
                .filter(t -> t.getType() == TransactionType.EXPENSE)
                .forEach(System.out::println);

        System.out.println("\n--- RESUMO POR CATEGORIA (DESPESAS) ---");
        getExpensesByCategory().forEach((category, total) -> 
                System.out.println(category + ": R$ " + total));

        System.out.println("\n--- RESUMO POR CATEGORIA (RECEITAS) ---");
        getIncomesByCategory().forEach((category, total) -> 
                System.out.println(category + ": R$ " + total));

        System.out.println("\n========================================");
        System.out.println("SALDO ATUAL: R$ " + getCurrentBalance());
        System.out.println("========================================\n");
    }

    // --- MÉTODOS AUXILIARES (LÓGICA INTERNA) ---

    private BigDecimal calculateTotalByType(TransactionType type) {
        return transactions.stream()
                .filter(t -> t.getType() == type)
                .map(Transaction::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    private Map<String, BigDecimal> groupByCategoryAndType(TransactionType type) {
        return transactions.stream()
                .filter(t -> t.getType() == type)
                .collect(Collectors.groupingBy(
                        Transaction::getCategory,
                        Collectors.mapping(
                                Transaction::getAmount,
                                Collectors.reducing(BigDecimal.ZERO, BigDecimal::add)
                        )
                ));
    }
}