import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final Library library = new Library();

    public static void main(String[] args) {
        int option;
        do {
            System.out.println("\n=== BIBLIOTECA ===");
            System.out.println("1. Cadastrar livro");
            System.out.println("2. Remover livro");
            System.out.println("3. Listar livros");
            System.out.println("4. Cadastrar usuário");
            System.out.println("5. Listar usuários");
            System.out.println("6. Realizar empréstimo");
            System.out.println("7. Finalizar empréstimo");
            System.out.println("8. Listar empréstimos");
            System.out.println("0. Sair");
            System.out.print("Opção: ");
            option = Integer.parseInt(sc.nextLine());

            switch (option) {
                case 1 -> addBook();
                case 2 -> removeBook();
                case 3 -> library.listBooks();
                case 4 -> addUser();
                case 5 -> library.listUsers();
                case 6 -> createLoan();
                case 7 -> finishLoan();
                case 8 -> library.listLoans();
                case 0 -> System.out.println("Encerrando...");
                default -> System.out.println("Opção inválida.");
            }
        } while (option != 0);
    }

    private static void addBook() {
        System.out.print("ISBN: "); String isbn = sc.nextLine();
        System.out.print("Título: "); String title = sc.nextLine();
        System.out.print("Autor: "); String author = sc.nextLine();
        library.addBook(new Book(isbn, title, author));
    }

    private static void removeBook() {
        System.out.print("ISBN do livro a remover: ");
        library.removeBook(sc.nextLine());
    }

    private static void addUser() {
        System.out.print("CPF: "); String cpf = sc.nextLine();
        System.out.print("Nome: "); String name = sc.nextLine();
        System.out.print("Email: "); String email = sc.nextLine();
        library.addUser(new User(cpf, name, email));
    }

    private static void createLoan() {
        System.out.print("CPF do usuário: "); String cpf = sc.nextLine();
        System.out.print("ISBN do livro: "); String isbn = sc.nextLine();
        library.createLoan(cpf, isbn);
    }

    private static void finishLoan() {
        System.out.print("CPF do usuário: "); String cpf = sc.nextLine();
        System.out.print("ISBN do livro: "); String isbn = sc.nextLine();
        library.finishLoan(cpf, isbn);
    }
}
