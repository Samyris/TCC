import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class MenuPrincipal {
    private final Scanner sc = new Scanner(System.in);
    private final LivroService livroService = new LivroService();
    private final UsuarioService usuarioService = new UsuarioService();
    private final EmprestimoService emprestimoService = new EmprestimoService();

    // ─── ANSI Colors ────────────────────────────────────────────
    private static final String RESET  = "\033[0m";
    private static final String BOLD   = "\033[1m";
    private static final String CYAN   = "\033[36m";
    private static final String GREEN  = "\033[32m";
    private static final String YELLOW = "\033[33m";
    private static final String RED    = "\033[31m";
    private static final String BLUE   = "\033[34m";
    private static final String MAGENTA= "\033[35m";

    public void iniciar() {
        cabecalho();
        boolean rodando = true;
        while (rodando) {
            menuPrincipalOpcoes();
            int op = lerInt("Escolha: ");
            switch (op) {
                case 1 -> menuLivros();
                case 2 -> menuUsuarios();
                case 3 -> menuEmprestimos();
                case 4 -> menuRelatorios();
                case 0 -> { rodando = false; print(GREEN + "\n  Até logo! 📚" + RESET); }
                default -> erro("Opção inválida.");
            }
        }
    }

    // ═══════════════════════════════════════════════════════════
    //  MENUS PRINCIPAIS
    // ═══════════════════════════════════════════════════════════

    private void menuLivros() {
        boolean voltar = false;
        while (!voltar) {
            titulo("GERENCIAMENTO DE LIVROS");
            print(CYAN + "  [1]" + RESET + " Cadastrar livro");
            print(CYAN + "  [2]" + RESET + " Deletar livro");
            print(CYAN + "  [3]" + RESET + " Listar todos os livros");
            print(CYAN + "  [4]" + RESET + " Listar livros disponíveis");
            print(CYAN + "  [5]" + RESET + " Buscar livro por ISBN");
            print(CYAN + "  [0]" + RESET + " Voltar");
            int op = lerInt("Escolha: ");
            switch (op) {
                case 1 -> cadastrarLivro();
                case 2 -> deletarLivro();
                case 3 -> listarLivros();
                case 4 -> listarLivrosDisponiveis();
                case 5 -> buscarLivroPorIsbn();
                case 0 -> voltar = true;
                default -> erro("Opção inválida.");
            }
        }
    }

    private void menuUsuarios() {
        boolean voltar = false;
        while (!voltar) {
            titulo("GERENCIAMENTO DE USUÁRIOS");
            print(MAGENTA + "  [1]" + RESET + " Cadastrar usuário");
            print(MAGENTA + "  [2]" + RESET + " Buscar usuário por CPF");
            print(MAGENTA + "  [3]" + RESET + " Listar todos os usuários");
            print(MAGENTA + "  [0]" + RESET + " Voltar");
            int op = lerInt("Escolha: ");
            switch (op) {
                case 1 -> cadastrarUsuario();
                case 2 -> buscarUsuarioPorCpf();
                case 3 -> listarUsuarios();
                case 0 -> voltar = true;
                default -> erro("Opção inválida.");
            }
        }
    }

    private void menuEmprestimos() {
        boolean voltar = false;
        while (!voltar) {
            titulo("GERENCIAMENTO DE EMPRÉSTIMOS");
            print(YELLOW + "  [1]" + RESET + " Realizar empréstimo");
            print(YELLOW + "  [2]" + RESET + " Finalizar empréstimo");
            print(YELLOW + "  [3]" + RESET + " Listar empréstimos ativos");
            print(YELLOW + "  [4]" + RESET + " Buscar empréstimo por ID");
            print(YELLOW + "  [0]" + RESET + " Voltar");
            int op = lerInt("Escolha: ");
            switch (op) {
                case 1 -> realizarEmprestimo();
                case 2 -> finalizarEmprestimo();
                case 3 -> listarEmprestimosAtivos();
                case 4 -> buscarEmprestimoPorId();
                case 0 -> voltar = true;
                default -> erro("Opção inválida.");
            }
        }
    }

    private void menuRelatorios() {
        boolean voltar = false;
        while (!voltar) {
            titulo("RELATÓRIOS");
            print(BLUE + "  [1]" + RESET + " Empréstimos em atraso");
            print(BLUE + "  [2]" + RESET + " Histórico completo de empréstimos");
            print(BLUE + "  [0]" + RESET + " Voltar");
            int op = lerInt("Escolha: ");
            switch (op) {
                case 1 -> relatorioAtrasados();
                case 2 -> relatorioHistorico();
                case 0 -> voltar = true;
                default -> erro("Opção inválida.");
            }
        }
    }

    // ═══════════════════════════════════════════════════════════
    //  AÇÕES — LIVROS
    // ═══════════════════════════════════════════════════════════

    private void cadastrarLivro() {
        titulo("CADASTRAR LIVRO");
        String isbn   = lerString("ISBN        : ");
        String titulo = lerString("Título      : ");
        String autor  = lerString("Autor       : ");
        String genero = lerString("Gênero      : ");
        int ano       = lerInt("Ano de pub. : ");
        String res = livroService.cadastrar(isbn, titulo, autor, genero, ano);
        exibirResultado(res);
    }

    private void deletarLivro() {
        titulo("DELETAR LIVRO");
        String isbn = lerString("ISBN do livro: ");
        String res = livroService.deletar(isbn);
        exibirResultado(res);
    }

    private void listarLivros() {
        titulo("TODOS OS LIVROS");
        List<Livro> lista = livroService.listarTodos();
        if (lista.isEmpty()) { print(YELLOW + "  Nenhum livro cadastrado." + RESET); return; }
        print(BOLD + "  Total: " + lista.size() + " livro(s)" + RESET);
        lista.forEach(l -> { print(""); print(l.toString()); });
    }

    private void listarLivrosDisponiveis() {
        titulo("LIVROS DISPONÍVEIS");
        List<Livro> lista = livroService.listarDisponiveis();
        if (lista.isEmpty()) { print(YELLOW + "  Nenhum livro disponível no momento." + RESET); return; }
        print(BOLD + "  Total: " + lista.size() + " livro(s)" + RESET);
        lista.forEach(l -> { print(""); print(l.toString()); });
    }

    private void buscarLivroPorIsbn() {
        titulo("BUSCAR LIVRO POR ISBN");
        String isbn = lerString("ISBN: ");
        Optional<Livro> opt = livroService.buscarPorIsbn(isbn);
        if (opt.isEmpty()) erro("Livro não encontrado.");
        else { print(""); print(opt.get().toString()); }
    }

    // ═══════════════════════════════════════════════════════════
    //  AÇÕES — USUÁRIOS
    // ═══════════════════════════════════════════════════════════

    private void cadastrarUsuario() {
        titulo("CADASTRAR USUÁRIO");
        String cpf      = lerString("CPF (somente números): ");
        String nome     = lerString("Nome completo         : ");
        String email    = lerString("E-mail                : ");
        String telefone = lerString("Telefone              : ");
        String res = usuarioService.cadastrar(cpf, nome, email, telefone);
        exibirResultado(res);
    }

    private void buscarUsuarioPorCpf() {
        titulo("BUSCAR USUÁRIO POR CPF");
        String cpf = lerString("CPF: ");
        Optional<Usuario> opt = usuarioService.buscarPorCpf(cpf);
        if (opt.isEmpty()) erro("Usuário não encontrado.");
        else { print(""); print(opt.get().toString()); }
    }

    private void listarUsuarios() {
        titulo("TODOS OS USUÁRIOS");
        List<Usuario> lista = usuarioService.listarTodos();
        if (lista.isEmpty()) { print(YELLOW + "  Nenhum usuário cadastrado." + RESET); return; }
        print(BOLD + "  Total: " + lista.size() + " usuário(s)" + RESET);
        lista.forEach(u -> { print(""); print(u.toString()); });
    }

    // ═══════════════════════════════════════════════════════════
    //  AÇÕES — EMPRÉSTIMOS
    // ═══════════════════════════════════════════════════════════

    private void realizarEmprestimo() {
        titulo("REALIZAR EMPRÉSTIMO");
        String cpf = lerString("CPF do usuário : ");
        Optional<Usuario> optU = usuarioService.buscarPorCpf(cpf);
        if (optU.isEmpty()) { erro("Usuário não encontrado. Cadastre-o primeiro."); return; }

        String isbn = lerString("ISBN do livro  : ");
        Optional<Livro> optL = livroService.buscarPorIsbn(isbn);
        if (optL.isEmpty()) { erro("Livro não encontrado."); return; }

        String res = emprestimoService.realizarEmprestimo(optU.get(), optL.get());
        exibirResultado(res);
    }

    private void finalizarEmprestimo() {
        titulo("FINALIZAR EMPRÉSTIMO");
        int id = lerInt("ID do empréstimo: #");
        String res = emprestimoService.finalizarEmprestimo(id);
        exibirResultado(res);
    }

    private void listarEmprestimosAtivos() {
        titulo("EMPRÉSTIMOS ATIVOS");
        List<Emprestimo> lista = emprestimoService.listarAtivos();
        if (lista.isEmpty()) { print(YELLOW + "  Nenhum empréstimo ativo." + RESET); return; }
        print(BOLD + "  Total: " + lista.size() + " empréstimo(s)" + RESET);
        lista.forEach(e -> { print(""); print(e.toString()); });
    }

    private void buscarEmprestimoPorId() {
        titulo("BUSCAR EMPRÉSTIMO");
        int id = lerInt("ID: #");
        Optional<Emprestimo> opt = emprestimoService.buscarPorId(id);
        if (opt.isEmpty()) erro("Empréstimo não encontrado.");
        else { print(""); print(opt.get().toString()); }
    }

    // ═══════════════════════════════════════════════════════════
    //  RELATÓRIOS
    // ═══════════════════════════════════════════════════════════

    private void relatorioAtrasados() {
        titulo("EMPRÉSTIMOS EM ATRASO");
        List<Emprestimo> lista = emprestimoService.listarAtrasados();
        if (lista.isEmpty()) { print(GREEN + "  ✔ Nenhum empréstimo em atraso!" + RESET); return; }
        print(RED + BOLD + "  ⚠ Total em atraso: " + lista.size() + RESET);
        lista.forEach(e -> { print(""); print(e.toString()); });
    }

    private void relatorioHistorico() {
        titulo("HISTÓRICO COMPLETO DE EMPRÉSTIMOS");
        List<Emprestimo> lista = emprestimoService.listarTodos();
        if (lista.isEmpty()) { print(YELLOW + "  Nenhum empréstimo registrado." + RESET); return; }
        print(BOLD + "  Total: " + lista.size() + " empréstimo(s)" + RESET);
        lista.forEach(e -> { print(""); print(e.toString()); });
    }

    // ═══════════════════════════════════════════════════════════
    //  HELPERS DE EXIBIÇÃO
    // ═══════════════════════════════════════════════════════════

    private void cabecalho() {
        print(CYAN + BOLD);
        print("  ╔═══════════════════════════════════════╗");
        print("  ║        SISTEMA DE BIBLIOTECA          ║");
        print("  ║         Gestão Completa v1.0          ║");
        print("  ╚═══════════════════════════════════════╝" + RESET);
    }

    private void menuPrincipalOpcoes() {
        print("\n" + BOLD + "  ══ MENU PRINCIPAL ══" + RESET);
        print(CYAN    + "  [1]" + RESET + " 📚  Livros");
        print(MAGENTA + "  [2]" + RESET + " 👤  Usuários");
        print(YELLOW  + "  [3]" + RESET + " 🔄  Empréstimos");
        print(BLUE    + "  [4]" + RESET + " 📊  Relatórios");
        print(RED     + "  [0]" + RESET + " ❌  Sair");
        print("");
    }

    private void titulo(String texto) {
        print("\n" + BOLD + CYAN + "  ══ " + texto + " ══" + RESET + "\n");
    }

    private void exibirResultado(String msg) {
        print("");
        if (msg.startsWith("OK:")) print(GREEN + "  " + msg + RESET);
        else if (msg.startsWith("ERRO:")) erro(msg.substring(5).trim());
        else print(msg);
    }

    private void erro(String msg) {
        print(RED + "  ✘ " + msg + RESET);
    }

    private void print(String s) { System.out.println(s); }

    // ═══════════════════════════════════════════════════════════
    //  HELPERS DE INPUT
    // ═══════════════════════════════════════════════════════════

    private String lerString(String prompt) {
        System.out.print(BOLD + "  " + prompt + RESET);
        return sc.nextLine().trim();
    }

    private int lerInt(String prompt) {
        while (true) {
            System.out.print(BOLD + "  " + prompt + RESET);
            String linha = sc.nextLine().trim();
            try { return Integer.parseInt(linha); }
            catch (NumberFormatException e) { erro("Insira um número válido."); }
        }
    }
}
