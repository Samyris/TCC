import java.util.InputMismatchException;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Main {

    private static Biblioteca biblioteca = new Biblioteca();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        Tela.cabecalho();
        Tela.info("Sistema iniciado com dados de exemplo. Bem-vindo!");

        int opcao = -1;
        while (opcao != 0) {
            Tela.menuPrincipal();
            Tela.prompt("Escolha uma opção:");
            opcao = lerInt();
            switch (opcao) {
                case 1 -> menuLivros();
                case 2 -> menuUsuarios();
                case 3 -> menuEmprestimos();
                case 4 -> menuRelatorios();
                case 0 -> System.out.println(Tela.CIANO + "\n  Obrigado por usar o Sistema de Biblioteca. Até logo! 📚\n" + Tela.RESET);
                default -> Tela.erro("Opção inválida. Tente novamente.");
            }
        }
        scanner.close();
    }

    // ===================== LIVROS =====================

    private static void menuLivros() {
        int opcao = -1;
        while (opcao != 0) {
            Tela.menuLivros();
            Tela.prompt("Escolha uma opção:");
            opcao = lerInt();
            switch (opcao) {
                case 1 -> cadastrarLivro();
                case 2 -> deletarLivro();
                case 3 -> listarTodosLivros();
                case 4 -> listarLivrosDisponiveis();
                case 5 -> buscarLivroPorTitulo();
                case 0 -> { /* voltar */ }
                default -> Tela.erro("Opção inválida.");
            }
        }
    }

    private static void cadastrarLivro() {
        System.out.println(Tela.VERDE + Tela.BOLD + "\n── CADASTRAR LIVRO ──" + Tela.RESET);
        Tela.prompt("Título:");
        String titulo = scanner.nextLine().trim();
        if (titulo.isEmpty()) { Tela.erro("Título não pode ser vazio."); return; }

        Tela.prompt("Autor:");
        String autor = scanner.nextLine().trim();
        if (autor.isEmpty()) { Tela.erro("Autor não pode ser vazio."); return; }

        Tela.prompt("ISBN:");
        String isbn = scanner.nextLine().trim();
        if (isbn.isEmpty()) { Tela.erro("ISBN não pode ser vazio."); return; }

        Tela.prompt("Ano de Publicação:");
        int ano = lerInt();
        if (ano < 1000 || ano > 2100) { Tela.erro("Ano inválido."); return; }

        String resultado = biblioteca.cadastrarLivro(titulo, autor, isbn, ano);
        if (resultado.startsWith("SUCESSO")) {
            Tela.sucesso(resultado.replace("SUCESSO: ", ""));
        } else {
            Tela.erro(resultado.replace("ERRO: ", ""));
        }
    }

    private static void deletarLivro() {
        System.out.println(Tela.VERMELHO + Tela.BOLD + "\n── DELETAR LIVRO ──" + Tela.RESET);
        listarTodosLivros();
        Tela.prompt("ID do livro a deletar:");
        int id = lerInt();
        Tela.prompt("Confirma a remoção do livro #" + id + "? (s/n):");
        String confirm = scanner.nextLine().trim().toLowerCase();
        if (!confirm.equals("s")) {
            Tela.info("Operação cancelada."); return;
        }
        String resultado = biblioteca.deletarLivro(id);
        if (resultado.startsWith("SUCESSO")) {
            Tela.sucesso(resultado.replace("SUCESSO: ", ""));
        } else {
            Tela.erro(resultado.replace("ERRO: ", ""));
        }
    }

    private static void listarTodosLivros() {
        System.out.println(Tela.VERDE + Tela.BOLD + "\n── TODOS OS LIVROS ──" + Tela.RESET);
        Tela.exibirLivros(biblioteca.listarLivros());
    }

    private static void listarLivrosDisponiveis() {
        System.out.println(Tela.VERDE + Tela.BOLD + "\n── LIVROS DISPONÍVEIS ──" + Tela.RESET);
        Tela.exibirLivros(biblioteca.listarLivrosDisponiveis());
    }

    private static void buscarLivroPorTitulo() {
        System.out.println(Tela.VERDE + Tela.BOLD + "\n── BUSCAR LIVRO ──" + Tela.RESET);
        Tela.prompt("Digite parte do título:");
        String titulo = scanner.nextLine().trim();
        List<Livro> resultado = biblioteca.buscarLivrosPorTitulo(titulo);
        Tela.exibirLivros(resultado);
    }

    // ===================== USUÁRIOS =====================

    private static void menuUsuarios() {
        int opcao = -1;
        while (opcao != 0) {
            Tela.menuUsuarios();
            Tela.prompt("Escolha uma opção:");
            opcao = lerInt();
            switch (opcao) {
                case 1 -> cadastrarUsuario();
                case 2 -> listarUsuarios();
                case 3 -> buscarPorCpf();
                case 4 -> historicoEmprestimosPorUsuario();
                case 0 -> { /* voltar */ }
                default -> Tela.erro("Opção inválida.");
            }
        }
    }

    private static void cadastrarUsuario() {
        System.out.println(Tela.ROXO + Tela.BOLD + "\n── CADASTRAR USUÁRIO ──" + Tela.RESET);
        Tela.prompt("Nome completo:");
        String nome = scanner.nextLine().trim();
        if (nome.isEmpty()) { Tela.erro("Nome não pode ser vazio."); return; }

        Tela.prompt("CPF (formato: 000.000.000-00):");
        String cpf = scanner.nextLine().trim();
        if (!cpf.matches("\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2}")) {
            Tela.erro("CPF em formato inválido. Use: 000.000.000-00"); return;
        }

        Tela.prompt("E-mail:");
        String email = scanner.nextLine().trim();
        if (!email.contains("@")) { Tela.erro("E-mail inválido."); return; }

        Tela.prompt("Telefone:");
        String telefone = scanner.nextLine().trim();

        String resultado = biblioteca.cadastrarUsuario(nome, cpf, email, telefone);
        if (resultado.startsWith("SUCESSO")) {
            Tela.sucesso(resultado.replace("SUCESSO: ", ""));
        } else {
            Tela.erro(resultado.replace("ERRO: ", ""));
        }
    }

    private static void listarUsuarios() {
        System.out.println(Tela.ROXO + Tela.BOLD + "\n── LISTA DE USUÁRIOS ──" + Tela.RESET);
        Tela.exibirUsuarios(biblioteca.listarUsuarios());
    }

    private static void buscarPorCpf() {
        System.out.println(Tela.ROXO + Tela.BOLD + "\n── BUSCAR USUÁRIO POR CPF ──" + Tela.RESET);
        Tela.prompt("CPF:");
        String cpf = scanner.nextLine().trim();
        Optional<Usuario> resultado = biblioteca.buscarUsuarioPorCpf(cpf);
        if (resultado.isPresent()) {
            Tela.exibirUsuarios(List.of(resultado.get()));
        } else {
            Tela.erro("Nenhum usuário encontrado com CPF: " + cpf);
        }
    }

    private static void historicoEmprestimosPorUsuario() {
        System.out.println(Tela.ROXO + Tela.BOLD + "\n── HISTÓRICO DE EMPRÉSTIMOS DO USUÁRIO ──" + Tela.RESET);
        listarUsuarios();
        Tela.prompt("ID do usuário:");
        int id = lerInt();
        Optional<Usuario> usuario = biblioteca.buscarUsuarioPorId(id);
        if (usuario.isEmpty()) { Tela.erro("Usuário não encontrado."); return; }
        System.out.println("\n  Histórico de: " + Tela.BOLD + usuario.get().getNome() + Tela.RESET);
        List<Emprestimo> historico = biblioteca.listarEmprestimosPorUsuario(id);
        Tela.exibirEmprestimos(historico);
    }

    // ===================== EMPRÉSTIMOS =====================

    private static void menuEmprestimos() {
        int opcao = -1;
        while (opcao != 0) {
            Tela.menuEmprestimos();
            Tela.prompt("Escolha uma opção:");
            opcao = lerInt();
            switch (opcao) {
                case 1 -> realizarEmprestimo();
                case 2 -> finalizarEmprestimo();
                case 3 -> consultarMulta();
                case 4 -> listarEmprestimosAtivos();
                case 5 -> listarTodosEmprestimos();
                case 0 -> { /* voltar */ }
                default -> Tela.erro("Opção inválida.");
            }
        }
    }

    private static void realizarEmprestimo() {
        System.out.println(Tela.AMARELO + Tela.BOLD + "\n── REALIZAR EMPRÉSTIMO ──" + Tela.RESET);

        System.out.println("\n  " + Tela.BOLD + "Usuários disponíveis:" + Tela.RESET);
        Tela.exibirUsuarios(biblioteca.listarUsuarios());
        Tela.prompt("ID do usuário:");
        int idUsuario = lerInt();

        System.out.println("\n  " + Tela.BOLD + "Livros disponíveis:" + Tela.RESET);
        Tela.exibirLivros(biblioteca.listarLivrosDisponiveis());
        Tela.prompt("ID do livro:");
        int idLivro = lerInt();

        Tela.prompt("Prazo em dias (ex: 7, 14, 30):");
        int dias = lerInt();
        if (dias <= 0) { Tela.erro("Prazo deve ser maior que zero."); return; }

        String resultado = biblioteca.realizarEmprestimo(idUsuario, idLivro, dias);
        if (resultado.startsWith("SUCESSO")) {
            Tela.sucesso(resultado.replace("SUCESSO: ", ""));
        } else {
            Tela.erro(resultado.replace("ERRO: ", ""));
        }
    }

    private static void finalizarEmprestimo() {
        System.out.println(Tela.AMARELO + Tela.BOLD + "\n── FINALIZAR EMPRÉSTIMO ──" + Tela.RESET);
        List<Emprestimo> ativos = biblioteca.listarEmprestimosAtivos();
        if (ativos.isEmpty()) {
            Tela.info("Não há empréstimos ativos no momento.");
            return;
        }
        Tela.exibirEmprestimos(ativos);
        Tela.prompt("ID do empréstimo a finalizar:");
        int id = lerInt();

        String resultado = biblioteca.finalizarEmprestimo(id);
        if (resultado.startsWith("SUCESSO")) {
            Tela.sucesso(resultado.replace("SUCESSO: ", ""));
        } else {
            Tela.erro(resultado.replace("ERRO: ", ""));
        }
    }

    private static void consultarMulta() {
        System.out.println(Tela.AMARELO + Tela.BOLD + "\n── CONSULTAR MULTA ──" + Tela.RESET);
        List<Emprestimo> ativos = biblioteca.listarEmprestimosAtivos();
        if (!ativos.isEmpty()) {
            Tela.exibirEmprestimos(ativos);
        }
        Tela.prompt("ID do empréstimo:");
        int id = lerInt();
        String resultado = biblioteca.consultarMulta(id);
        Tela.info(resultado);
    }

    private static void listarEmprestimosAtivos() {
        System.out.println(Tela.AMARELO + Tela.BOLD + "\n── EMPRÉSTIMOS ATIVOS ──" + Tela.RESET);
        Tela.exibirEmprestimos(biblioteca.listarEmprestimosAtivos());
    }

    private static void listarTodosEmprestimos() {
        System.out.println(Tela.AMARELO + Tela.BOLD + "\n── TODOS OS EMPRÉSTIMOS ──" + Tela.RESET);
        Tela.exibirEmprestimos(biblioteca.listarEmprestimos());
    }

    // ===================== RELATÓRIOS =====================

    private static void menuRelatorios() {
        System.out.println(Tela.CIANO + Tela.BOLD + "\n── RELATÓRIOS ──" + Tela.RESET);
        List<Livro> livros = biblioteca.listarLivros();
        List<Livro> disponiveis = biblioteca.listarLivrosDisponiveis();
        List<Emprestimo> ativos = biblioteca.listarEmprestimosAtivos();
        List<Emprestimo> emAtraso = biblioteca.listarEmprestimosEmAtraso();
        List<Emprestimo> todos = biblioteca.listarEmprestimos();

        double totalMultas = todos.stream().mapToDouble(Emprestimo::calcularMulta).sum();

        System.out.println(Tela.CIANO);
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║         RESUMO DO SISTEMA            ║");
        System.out.println("╠══════════════════════════════════════╣");
        System.out.printf("║  📚 Total de livros     : %-10d║%n", livros.size());
        System.out.printf("║  ✅ Livros disponíveis  : %-10d║%n", disponiveis.size());
        System.out.printf("║  📤 Livros emprestados  : %-10d║%n", livros.size() - disponiveis.size());
        System.out.printf("║  👥 Total de usuários   : %-10d║%n", biblioteca.listarUsuarios().size());
        System.out.printf("║  🔄 Empréstimos ativos  : %-10d║%n", ativos.size());
        System.out.printf("║  ⚠  Em atraso           : %-10d║%n", emAtraso.size());
        System.out.printf("║  💰 Total de multas     : R$ %-7.2f║%n", totalMultas);
        System.out.println("╚══════════════════════════════════════╝");
        System.out.println(Tela.RESET);

        if (!emAtraso.isEmpty()) {
            System.out.println(Tela.VERMELHO + Tela.BOLD + "  ⚠  EMPRÉSTIMOS EM ATRASO:" + Tela.RESET);
            Tela.exibirEmprestimos(emAtraso);
        }
        aguardarEnter();
    }

    // ===================== UTILITÁRIOS =====================

    private static int lerInt() {
        try {
            int valor = scanner.nextInt();
            scanner.nextLine(); // consome o \n
            return valor;
        } catch (InputMismatchException e) {
            scanner.nextLine(); // limpa buffer
            return -99;
        }
    }

    private static void aguardarEnter() {
        Tela.prompt("\nPressione ENTER para continuar...");
        scanner.nextLine();
    }
}
