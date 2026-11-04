import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final Biblioteca biblioteca = new Biblioteca();

    public static void main(String[] args) {
        int opcao;
        do {
            System.out.println("\n=== BIBLIOTECA ===");
            System.out.println("1. Cadastrar livro");
            System.out.println("2. Deletar livro");
            System.out.println("3. Listar livros");
            System.out.println("4. Cadastrar usuário");
            System.out.println("5. Listar usuários");
            System.out.println("6. Realizar empréstimo");
            System.out.println("7. Finalizar empréstimo");
            System.out.println("8. Listar empréstimos");
            System.out.println("0. Sair");
            System.out.print("Opção: ");
            opcao = Integer.parseInt(sc.nextLine());

            switch (opcao) {
                case 1 -> cadastrarLivro();
                case 2 -> deletarLivro();
                case 3 -> biblioteca.listarLivros().forEach(System.out::println);
                case 4 -> cadastrarUsuario();
                case 5 -> biblioteca.listarUsuarios().forEach(System.out::println);
                case 6 -> realizarEmprestimo();
                case 7 -> finalizarEmprestimo();
                case 8 -> biblioteca.listarEmprestimos().forEach(System.out::println);
                case 0 -> System.out.println("Encerrando...");
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    private static void cadastrarLivro() {
        System.out.print("ISBN: "); String isbn = sc.nextLine();
        System.out.print("Título: "); String titulo = sc.nextLine();
        System.out.print("Autor: "); String autor = sc.nextLine();
        System.out.println(biblioteca.cadastrarLivro(isbn, titulo, autor)
                ? "Livro cadastrado!" : "ISBN já cadastrado.");
    }

    private static void deletarLivro() {
        System.out.print("ISBN: "); String isbn = sc.nextLine();
        System.out.println(biblioteca.deletarLivro(isbn)
                ? "Livro removido!" : "Livro não encontrado ou está emprestado.");
    }

    private static void cadastrarUsuario() {
        System.out.print("CPF: "); String cpf = sc.nextLine();
        System.out.print("Nome: "); String nome = sc.nextLine();
        System.out.println(biblioteca.cadastrarUsuario(cpf, nome)
                ? "Usuário cadastrado!" : "CPF já cadastrado.");
    }

    private static void realizarEmprestimo() {
        System.out.print("CPF do usuário: "); String cpf = sc.nextLine();
        System.out.print("ISBN do livro: "); String isbn = sc.nextLine();
        System.out.println(biblioteca.realizarEmprestimo(cpf, isbn));
    }

    private static void finalizarEmprestimo() {
        System.out.print("CPF do usuário: "); String cpf = sc.nextLine();
        System.out.print("ISBN do livro: "); String isbn = sc.nextLine();
        System.out.println(biblioteca.finalizarEmprestimo(cpf, isbn));
    }
}
