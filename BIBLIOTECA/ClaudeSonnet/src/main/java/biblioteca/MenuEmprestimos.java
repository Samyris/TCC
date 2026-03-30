package biblioteca;

import biblioteca.service.EmprestimoService;
import biblioteca.util.Console;
import java.util.Scanner;

public class MenuEmprestimos {
    private EmprestimoService emprestimoService;
    private Scanner scanner;

    public MenuEmprestimos(EmprestimoService emprestimoService, Scanner scanner) {
        this.emprestimoService = emprestimoService;
        this.scanner = scanner;
    }

    public void exibir() {
        boolean voltar = false;
        while (!voltar) {
            Console.titulo("GERENCIAMENTO DE EMPRÉSTIMOS");
            System.out.println("  [1] Realizar empréstimo");
            System.out.println("  [2] Finalizar empréstimo (devolução)");
            System.out.println("  [3] Listar empréstimos ativos");
            System.out.println("  [4] Listar todos os empréstimos");
            System.out.println("  [0] Voltar");
            System.out.print(Console.BOLD + "\n  Opção: " + Console.RESET);

            String op = scanner.nextLine().trim();
            System.out.println();

            switch (op) {
                case "1": realizarEmprestimo(); break;
                case "2": finalizarEmprestimo(); break;
                case "3": emprestimoService.listarAtivos(); break;
                case "4": emprestimoService.listarTodos(); break;
                case "0": voltar = true; break;
                default: Console.erro("Opção inválida.");
            }
        }
    }

    private void realizarEmprestimo() {
        Console.titulo("REALIZAR EMPRÉSTIMO");
        System.out.print("  CPF do usuário: ");
        String cpf = scanner.nextLine().trim();
        System.out.print("  ISBN do livro: ");
        String isbn = scanner.nextLine().trim();
        emprestimoService.realizarEmprestimo(cpf, isbn);
    }

    private void finalizarEmprestimo() {
        Console.titulo("FINALIZAR EMPRÉSTIMO (DEVOLUÇÃO)");
        System.out.print("  ID do empréstimo: ");
        int id = lerInteiro();
        emprestimoService.finalizarEmprestimo(id);
    }

    private int lerInteiro() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("  Valor inválido. Digite um número: ");
            }
        }
    }
}
