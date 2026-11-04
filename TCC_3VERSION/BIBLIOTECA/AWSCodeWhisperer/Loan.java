import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Loan {
    private static final double FINE_PER_DAY = 2.0;
    private static final int LOAN_DAYS = 14;

    private User user;
    private Book book;
    private LocalDate loanDate;
    private LocalDate dueDate;
    private boolean returned;

    public Loan(User user, Book book) {
        this.user = user;
        this.book = book;
        this.loanDate = LocalDate.now();
        this.dueDate = loanDate.plusDays(LOAN_DAYS);
        this.returned = false;
    }

    public double finishLoan() {
        this.returned = true;
        book.setAvailable(true);
        long daysLate = ChronoUnit.DAYS.between(dueDate, LocalDate.now());
        return daysLate > 0 ? daysLate * FINE_PER_DAY : 0;
    }

    public User getUser() { return user; }
    public Book getBook() { return book; }
    public boolean isReturned() { return returned; }

    @Override
    public String toString() {
        return String.format("Usuário: %s | Livro: %s | Empréstimo: %s | Devolução: %s | %s",
                user.getName(), book.getTitle(), loanDate, dueDate, returned ? "Devolvido" : "Em aberto");
    }
}
