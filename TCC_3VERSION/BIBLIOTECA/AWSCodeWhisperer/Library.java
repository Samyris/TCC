import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Library {
    private List<Book> books = new ArrayList<>();
    private List<User> users = new ArrayList<>();
    private List<Loan> loans = new ArrayList<>();

    // --- Livros ---
    public boolean addBook(Book book) {
        if (findBook(book.getIsbn()).isPresent()) {
            System.out.println("Livro com ISBN " + book.getIsbn() + " já cadastrado.");
            return false;
        }
        books.add(book);
        System.out.println("Livro cadastrado: " + book);
        return true;
    }

    public boolean removeBook(String isbn) {
        Optional<Book> book = findBook(isbn);
        if (book.isEmpty()) { System.out.println("Livro não encontrado."); return false; }
        if (!book.get().isAvailable()) { System.out.println("Livro está emprestado e não pode ser removido."); return false; }
        books.remove(book.get());
        System.out.println("Livro removido com sucesso.");
        return true;
    }

    public void listBooks() {
        if (books.isEmpty()) { System.out.println("Nenhum livro cadastrado."); return; }
        books.forEach(System.out::println);
    }

    // --- Usuários ---
    public boolean addUser(User user) {
        if (findUser(user.getCpf()).isPresent()) {
            System.out.println("Usuário com CPF " + user.getCpf() + " já cadastrado.");
            return false;
        }
        users.add(user);
        System.out.println("Usuário cadastrado: " + user);
        return true;
    }

    public void listUsers() {
        if (users.isEmpty()) { System.out.println("Nenhum usuário cadastrado."); return; }
        users.forEach(System.out::println);
    }

    // --- Empréstimos ---
    public boolean createLoan(String cpf, String isbn) {
        Optional<User> user = findUser(cpf);
        Optional<Book> book = findBook(isbn);

        if (user.isEmpty()) { System.out.println("Usuário não encontrado."); return false; }
        if (book.isEmpty()) { System.out.println("Livro não encontrado."); return false; }
        if (!book.get().isAvailable()) { System.out.println("Livro indisponível para empréstimo."); return false; }

        boolean hasActiveLoan = loans.stream()
                .anyMatch(l -> l.getUser().getCpf().equals(cpf) && l.getBook().getIsbn().equals(isbn) && !l.isReturned());
        if (hasActiveLoan) { System.out.println("Usuário já possui este livro emprestado."); return false; }

        book.get().setAvailable(false);
        loans.add(new Loan(user.get(), book.get()));
        System.out.println("Empréstimo realizado com sucesso!");
        return true;
    }

    public void finishLoan(String cpf, String isbn) {
        loans.stream()
                .filter(l -> l.getUser().getCpf().equals(cpf) && l.getBook().getIsbn().equals(isbn) && !l.isReturned())
                .findFirst()
                .ifPresentOrElse(loan -> {
                    double fine = loan.finishLoan();
                    System.out.println("Livro devolvido com sucesso!");
                    if (fine > 0) System.out.printf("Multa por atraso: R$ %.2f%n", fine);
                    else System.out.println("Devolução no prazo. Sem multa.");
                }, () -> System.out.println("Empréstimo ativo não encontrado."));
    }

    public void listLoans() {
        if (loans.isEmpty()) { System.out.println("Nenhum empréstimo registrado."); return; }
        loans.forEach(System.out::println);
    }

    // --- Helpers ---
    private Optional<Book> findBook(String isbn) {
        return books.stream().filter(b -> b.getIsbn().equals(isbn)).findFirst();
    }

    private Optional<User> findUser(String cpf) {
        return users.stream().filter(u -> u.getCpf().equals(cpf)).findFirst();
    }
}
