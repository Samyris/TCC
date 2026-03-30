package biblioteca;

import biblioteca.service.EmprestimoService;
import biblioteca.service.UsuarioService;
import biblioteca.util.Console;
import java.util.Scanner;

public class MenuUsuarios {
    private UsuarioService usuarioService;
    private EmprestimoService emprestimoService;
    private Scanner scanner;

    public MenuUsuarios(UsuarioService usuarioService, EmprestimoService emprestimoService, Scanner scanner) {
        this.usuarioService = usuarioService;
        this.emprestimoService = emprestimoService;
        this.scanner = scanner;
    }

    public void exibir() {
        boolean voltar = false;
        while (!voltar) {
            Console.titulo("GERENCIAMENTO DE USUÁRIOS");
            System.out.println("  [1] Cadastrar usuário");
            System.out.println("  [2] Listar todos os usuários");
            System.out.println("  [3] Buscar por nome");
            System.out.println("  [4] Ver empréstimos de um usuário");
            System.out.println("  [0] Voltar");
            System.out.print(Console.BOLD + "\n  Opção: " + Console.RESET);

            String op = scanner.nextLine().trim();
            System.out.println();

            switch (op) {
                case "1": cadastrar(); break;
                case "2": usuarioService.listarTodos(); break;
                case "3": buscarPorNome(); break;
                case "4": verEmprestimos(); break;
                case "0": voltar = true; break;
                default: Console.erro("Opção inválida.");
            }
        }
    }

    private void cadastrar() {
        Console.titulo("CADASTRAR USUÁRIO");
        System.out.print("  CPF (somente números ou formatado): ");
        String cpf = scanner.nextLine().trim();
        System.out.print("  Nome completo: ");
        String nome = scanner.nextLine().trim();
        System.out.print("  E-mail: ");
        String email = scanner.nextLine().trim();
        System.out.print("  Telefone: ");
        String telefone = scanner.nextLine().trim();
        usuarioService.cadastrar(cpf, nome, email, telefone);
    }

    private void buscarPorNome() {
        System.out.print("  Nome para busca: ");
        String nome = scanner.nextLine().trim();
        usuarioService.buscarPorNome(nome);
    }

    private void verEmprestimos() {
        System.out.print("  CPF do usuário: ");
        String cpf = scanner.nextLine().trim();
        emprestimoService.listarPorUsuario(cpf);
    }
}
