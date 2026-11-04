import java.util.Scanner;

public class Main {
    private static Biblioteca biblioteca = new Biblioteca();
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        int opcao;
        
        do {
            exibirMenu();
            opcao = lerInteiro("Escolha uma opção: ");
            
            switch (opcao) {
                case 1:
                    cadastrarLivro();
                    break;
                case 2:
                    deletarLivro();
                    break;
                case 3:
                    cadastrarUsuario();
                    break;
                case 4:
                    realizarEmprestimo();
                    break;
                case 5:
                    finalizarEmprestimo();
                    break;
                case 6:
                    calcularMulta();
                    break;
                case 7:
                    biblioteca.listarLivros();
                    break;
                case 8:
                    biblioteca.listarUsuarios();
                    break;
                case 9:
                    biblioteca.listarEmprestimos();
                    break;
                case 10:
                    biblioteca.listarLivrosDisponiveis();
                    break;
                case 11:
                    biblioteca.listarEmprestimosAtivos();
                    break;
                case 0:
                    System.out.println("Saindo do sistema...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
            
            if (opcao != 0) {
                System.out.println("\nPressione Enter para continuar...");
                scanner.nextLine();
                scanner.nextLine();
            }
            
        } while (opcao != 0);
        
        scanner.close();
    }
    
    private static void exibirMenu() {
        System.out.println("\n=== SISTEMA DE GERENCIAMENTO DE BIBLIOTECA ===");
        System.out.println("1. Cadastrar Livro");
        System.out.println("2. Deletar Livro");
        System.out.println("3. Cadastrar Usuário");
        System.out.println("4. Realizar Empréstimo");
        System.out.println("5. Finalizar Empréstimo");
        System.out.println("6. Calcular Multa por Atraso");
        System.out.println("7. Listar Todos os Livros");
        System.out.println("8. Listar Todos os Usuários");
        System.out.println("9. Listar Todos os Empréstimos");
        System.out.println("10. Listar Livros Disponíveis");
        System.out.println("11. Listar Empréstimos Ativos");
        System.out.println("0. Sair");
    }
    
    private static void cadastrarLivro() {
        System.out.println("\n--- CADASTRO DE LIVRO ---");
        System.out.print("Título: ");
        String titulo = scanner.nextLine();
        System.out.print("Autor: ");
        String autor = scanner.nextLine();
        System.out.print("ISBN: ");
        String isbn = scanner.nextLine();
        int ano = lerInteiro("Ano de Publicação: ");
        
        biblioteca.cadastrarLivro(titulo, autor, isbn, ano);
    }
    
    private static void deletarLivro() {
        System.out.println("\n--- DELETAR LIVRO ---");
        int id = lerInteiro("ID do livro: ");
        biblioteca.deletarLivro(id);
    }
    
    private static void cadastrarUsuario() {
        System.out.println("\n--- CADASTRO DE USUÁRIO ---");
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Telefone: ");
        String telefone = scanner.nextLine();
        System.out.print("Endereço: ");
        String endereco = scanner.nextLine();
        
        biblioteca.cadastrarUsuario(nome, email, telefone, endereco);
    }
    
    private static void realizarEmprestimo() {
        System.out.println("\n--- REALIZAR EMPRÉSTIMO ---");
        int idLivro = lerInteiro("ID do livro: ");
        int idUsuario = lerInteiro("ID do usuário: ");
        biblioteca.realizarEmprestimo(idLivro, idUsuario);
    }
    
    private static void finalizarEmprestimo() {
        System.out.println("\n--- FINALIZAR EMPRÉSTIMO ---");
        int idEmprestimo = lerInteiro("ID do empréstimo: ");
        biblioteca.finalizarEmprestimo(idEmprestimo);
    }
    
    private static void calcularMulta() {
        System.out.println("\n--- CALCULAR MULTA ---");
        int idEmprestimo = lerInteiro("ID do empréstimo: ");
        biblioteca.calcularMultaEmprestimo(idEmprestimo);
    }
    
    private static int lerInteiro(String mensagem) {
        System.out.print(mensagem);
        while (!scanner.hasNextInt()) {
            System.out.print("Valor inválido! " + mensagem);
            scanner.next();
        }
        int valor = scanner.nextInt();
        scanner.nextLine(); // Limpar o buffer
        return valor;
    }
}