package biblioteca;

import biblioteca.model.Livro;
import biblioteca.model.Usuario;
import biblioteca.repository.EmprestimoRepository;
import biblioteca.repository.LivroRepository;
import biblioteca.repository.UsuarioRepository;
import biblioteca.service.EmprestimoService;
import biblioteca.service.LivroService;
import biblioteca.service.UsuarioService;
import biblioteca.util.Console;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        // Repositórios
        LivroRepository livroRepo           = new LivroRepository();
        UsuarioRepository usuarioRepo       = new UsuarioRepository();
        EmprestimoRepository emprestimoRepo = new EmprestimoRepository();

        // Serviços
        LivroService livroService       = new LivroService(livroRepo, emprestimoRepo);
        UsuarioService usuarioService   = new UsuarioService(usuarioRepo);
        EmprestimoService empService    = new EmprestimoService(emprestimoRepo, livroRepo, usuarioRepo);

        // Dados de exemplo
        carregarDadosExemplo(livroRepo, usuarioRepo);

        Scanner scanner = new Scanner(System.in);

        // Menus
        MenuLivros menuLivros         = new MenuLivros(livroService, scanner);
        MenuUsuarios menuUsuarios     = new MenuUsuarios(usuarioService, empService, scanner);
        MenuEmprestimos menuEmprest   = new MenuEmprestimos(empService, scanner);

        exibirBoasVindas();

        boolean rodando = true;
        while (rodando) {
            exibirMenuPrincipal();
            System.out.print(Console.BOLD + "\n  Opção: " + Console.RESET);
            String op = scanner.nextLine().trim();
            System.out.println();

            switch (op) {
                case "1": menuLivros.exibir();    break;
                case "2": menuUsuarios.exibir();  break;
                case "3": menuEmprest.exibir();   break;
                case "0":
                    Console.titulo("ATÉ LOGO!");
                    System.out.println("  Sistema encerrado. Obrigado por usar o BiblioSystem.\n");
                    rodando = false;
                    break;
                default:
                    Console.erro("Opção inválida. Tente novamente.");
            }
        }
        scanner.close();
    }

    private static void exibirBoasVindas() {
        System.out.println(Console.BOLD + Console.BLUE);
        System.out.println("  ██████╗ ██╗██████╗ ██╗     ██╗ ██████╗ ");
        System.out.println("  ██╔══██╗██║██╔══██╗██║     ██║██╔═══██╗");
        System.out.println("  ██████╔╝██║██████╔╝██║     ██║██║   ██║");
        System.out.println("  ██╔══██╗██║██╔══██╗██║     ██║██║   ██║");
        System.out.println("  ██████╔╝██║██████╔╝███████╗██║╚██████╔╝");
        System.out.println("  ╚═════╝ ╚═╝╚═════╝ ╚══════╝╚═╝ ╚═════╝ ");
        System.out.println(Console.RESET);
        System.out.println(Console.CYAN + "        S Y S T E M  —  v1.0" + Console.RESET);
        System.out.println(Console.CYAN + "     Sistema de Gestão de Biblioteca" + Console.RESET);
        System.out.println();
        Console.info("Dados de exemplo carregados. Explore o sistema!");
        System.out.println();
    }

    private static void exibirMenuPrincipal() {
        System.out.println(Console.BOLD + Console.BLUE +
            "╔══════════════════════════════════════════════╗\n" +
            "║           MENU PRINCIPAL                     ║\n" +
            "╚══════════════════════════════════════════════╝" + Console.RESET);
        System.out.println("  [1] " + Console.CYAN + "Livros" + Console.RESET +
                           "       — Cadastrar, deletar, buscar");
        System.out.println("  [2] " + Console.CYAN + "Usuários" + Console.RESET +
                           "     — Cadastrar, consultar");
        System.out.println("  [3] " + Console.CYAN + "Empréstimos" + Console.RESET +
                           "  — Emprestar, devolver, listar");
        System.out.println("  [0] " + Console.CYAN + "Sair" + Console.RESET);
    }

    private static void carregarDadosExemplo(LivroRepository livroRepo, UsuarioRepository usuarioRepo) {
        // Livros de exemplo
        livroRepo.salvar(new Livro("9788535902778", "O Senhor dos Anéis", "J.R.R. Tolkien",      "Fantasia",   1954, 3));
        livroRepo.salvar(new Livro("9788532511010", "1984",               "George Orwell",        "Distopia",   1949, 2));
        livroRepo.salvar(new Livro("9788506072667", "Dom Casmurro",       "Machado de Assis",     "Romance",    1899, 4));
        livroRepo.salvar(new Livro("9788520938741", "Clean Code",         "Robert C. Martin",     "Tecnologia", 2008, 2));
        livroRepo.salvar(new Livro("9788575224601", "O Hobbit",           "J.R.R. Tolkien",       "Fantasia",   1937, 3));
        livroRepo.salvar(new Livro("9788532522610", "A Revolução dos Bichos", "George Orwell",    "Distopia",   1945, 5));

        // Usuários de exemplo
        usuarioRepo.salvar(new Usuario("123.456.789-09", "Ana Clara Souza",   "ana@email.com",    "(31) 99999-0001"));
        usuarioRepo.salvar(new Usuario("987.654.321-00", "Bruno Lima",        "bruno@email.com",  "(31) 99999-0002"));
        usuarioRepo.salvar(new Usuario("111.444.777-35", "Carla Mendes",      "carla@email.com",  "(31) 99999-0003"));
    }
}
