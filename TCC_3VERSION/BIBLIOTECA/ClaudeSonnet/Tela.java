import java.util.List;

public class Tela {

    public static final String RESET  = "\u001B[0m";
    public static final String BOLD   = "\u001B[1m";
    public static final String VERDE  = "\u001B[32m";
    public static final String AMARELO= "\u001B[33m";
    public static final String AZUL   = "\u001B[34m";
    public static final String CIANO  = "\u001B[36m";
    public static final String ROXO   = "\u001B[35m";
    public static final String VERMELHO = "\u001B[31m";
    public static final String BRANCO = "\u001B[37m";

    public static void limparTela() {
        System.out.println("\n\n\n\n\n");
    }

    public static void cabecalho() {
        System.out.println(CIANO + BOLD);
        System.out.println("╔══════════════════════════════════════════════════════╗");
        System.out.println("║          📚  SISTEMA DE BIBLIOTECA  📚               ║");
        System.out.println("║              Gerenciamento Completo                  ║");
        System.out.println("╚══════════════════════════════════════════════════════╝");
        System.out.println(RESET);
    }

    public static void menuPrincipal() {
        System.out.println(AZUL + BOLD + "\n╔══════════════════════════════╗");
        System.out.println("║         MENU PRINCIPAL       ║");
        System.out.println("╠══════════════════════════════╣" + RESET);
        System.out.println(AZUL + "║ " + RESET + BOLD + "1." + RESET + " 📖 Gerenciar Livros         " + AZUL + "║" + RESET);
        System.out.println(AZUL + "║ " + RESET + BOLD + "2." + RESET + " 👤 Gerenciar Usuários        " + AZUL + "║" + RESET);
        System.out.println(AZUL + "║ " + RESET + BOLD + "3." + RESET + " 🔄 Gerenciar Empréstimos     " + AZUL + "║" + RESET);
        System.out.println(AZUL + "║ " + RESET + BOLD + "4." + RESET + " 📊 Relatórios                " + AZUL + "║" + RESET);
        System.out.println(AZUL + "║ " + RESET + BOLD + "0." + RESET + " 🚪 Sair                      " + AZUL + "║" + RESET);
        System.out.println(AZUL + BOLD + "╚══════════════════════════════╝" + RESET);
    }

    public static void menuLivros() {
        System.out.println(VERDE + BOLD + "\n╔══════════════════════════════╗");
        System.out.println("║        MENU DE LIVROS        ║");
        System.out.println("╠══════════════════════════════╣" + RESET);
        System.out.println(VERDE + "║ " + RESET + BOLD + "1." + RESET + " Cadastrar Livro              " + VERDE + "║" + RESET);
        System.out.println(VERDE + "║ " + RESET + BOLD + "2." + RESET + " Deletar Livro                " + VERDE + "║" + RESET);
        System.out.println(VERDE + "║ " + RESET + BOLD + "3." + RESET + " Listar Todos os Livros       " + VERDE + "║" + RESET);
        System.out.println(VERDE + "║ " + RESET + BOLD + "4." + RESET + " Listar Livros Disponíveis    " + VERDE + "║" + RESET);
        System.out.println(VERDE + "║ " + RESET + BOLD + "5." + RESET + " Buscar Livro por Título      " + VERDE + "║" + RESET);
        System.out.println(VERDE + "║ " + RESET + BOLD + "0." + RESET + " Voltar                       " + VERDE + "║" + RESET);
        System.out.println(VERDE + BOLD + "╚══════════════════════════════╝" + RESET);
    }

    public static void menuUsuarios() {
        System.out.println(ROXO + BOLD + "\n╔══════════════════════════════╗");
        System.out.println("║       MENU DE USUÁRIOS       ║");
        System.out.println("╠══════════════════════════════╣" + RESET);
        System.out.println(ROXO + "║ " + RESET + BOLD + "1." + RESET + " Cadastrar Usuário            " + ROXO + "║" + RESET);
        System.out.println(ROXO + "║ " + RESET + BOLD + "2." + RESET + " Listar Usuários              " + ROXO + "║" + RESET);
        System.out.println(ROXO + "║ " + RESET + BOLD + "3." + RESET + " Buscar por CPF               " + ROXO + "║" + RESET);
        System.out.println(ROXO + "║ " + RESET + BOLD + "4." + RESET + " Histórico de Empréstimos     " + ROXO + "║" + RESET);
        System.out.println(ROXO + "║ " + RESET + BOLD + "0." + RESET + " Voltar                       " + ROXO + "║" + RESET);
        System.out.println(ROXO + BOLD + "╚══════════════════════════════╝" + RESET);
    }

    public static void menuEmprestimos() {
        System.out.println(AMARELO + BOLD + "\n╔══════════════════════════════╗");
        System.out.println("║     MENU DE EMPRÉSTIMOS      ║");
        System.out.println("╠══════════════════════════════╣" + RESET);
        System.out.println(AMARELO + "║ " + RESET + BOLD + "1." + RESET + " Realizar Empréstimo          " + AMARELO + "║" + RESET);
        System.out.println(AMARELO + "║ " + RESET + BOLD + "2." + RESET + " Finalizar Empréstimo         " + AMARELO + "║" + RESET);
        System.out.println(AMARELO + "║ " + RESET + BOLD + "3." + RESET + " Consultar Multa              " + AMARELO + "║" + RESET);
        System.out.println(AMARELO + "║ " + RESET + BOLD + "4." + RESET + " Listar Empréstimos Ativos    " + AMARELO + "║" + RESET);
        System.out.println(AMARELO + "║ " + RESET + BOLD + "5." + RESET + " Listar Todos os Empréstimos  " + AMARELO + "║" + RESET);
        System.out.println(AMARELO + "║ " + RESET + BOLD + "0." + RESET + " Voltar                       " + AMARELO + "║" + RESET);
        System.out.println(AMARELO + BOLD + "╚══════════════════════════════╝" + RESET);
    }

    public static void exibirLivros(List<Livro> livros) {
        if (livros.isEmpty()) {
            System.out.println(AMARELO + "  Nenhum livro encontrado." + RESET);
            return;
        }
        System.out.println(CIANO);
        System.out.println("┌──────┬─────────────────────────────────────┬───────────────────────────┬─────────────────┬──────┬──────────────┐");
        System.out.println("│  ID  │ Título                              │ Autor                     │ ISBN            │ Ano  │ Status       │");
        System.out.println("├──────┼─────────────────────────────────────┼───────────────────────────┼─────────────────┼──────┼──────────────┤");
        for (Livro l : livros) {
            System.out.println(l);
        }
        System.out.println("└──────┴─────────────────────────────────────┴───────────────────────────┴─────────────────┴──────┴──────────────┘");
        System.out.println(RESET + "  Total: " + livros.size() + " livro(s).");
    }

    public static void exibirUsuarios(List<Usuario> usuarios) {
        if (usuarios.isEmpty()) {
            System.out.println(AMARELO + "  Nenhum usuário encontrado." + RESET);
            return;
        }
        System.out.println(ROXO);
        System.out.println("┌──────┬───────────────────────────┬────────────────┬──────────────────────────────┬─────────────────┐");
        System.out.println("│  ID  │ Nome                      │ CPF            │ E-mail                       │ Telefone        │");
        System.out.println("├──────┼───────────────────────────┼────────────────┼──────────────────────────────┼─────────────────┤");
        for (Usuario u : usuarios) {
            System.out.println(u);
        }
        System.out.println("└──────┴───────────────────────────┴────────────────┴──────────────────────────────┴─────────────────┘");
        System.out.println(RESET + "  Total: " + usuarios.size() + " usuário(s).");
    }

    public static void exibirEmprestimos(List<Emprestimo> emprestimos) {
        if (emprestimos.isEmpty()) {
            System.out.println(AMARELO + "  Nenhum empréstimo encontrado." + RESET);
            return;
        }
        System.out.println(AMARELO);
        System.out.println("┌──────┬──────────────────────┬────────────────────────────────┬──────────────┬──────────────┬──────────────┬──────────────┬────────────┐");
        System.out.println("│  ID  │ Usuário              │ Livro                          │ Empréstimo   │ Prev.Devol.  │ Devolução    │ Status       │ Multa      │");
        System.out.println("├──────┼──────────────────────┼────────────────────────────────┼──────────────┼──────────────┼──────────────┼──────────────┼────────────┤");
        for (Emprestimo e : emprestimos) {
            System.out.println(e);
        }
        System.out.println("└──────┴──────────────────────┴────────────────────────────────┴──────────────┴──────────────┴──────────────┴──────────────┴────────────┘");
        System.out.println(RESET + "  Total: " + emprestimos.size() + " empréstimo(s).");
    }

    public static void sucesso(String msg) {
        System.out.println("\n" + VERDE + BOLD + "✔ " + msg + RESET);
    }

    public static void erro(String msg) {
        System.out.println("\n" + VERMELHO + BOLD + "✘ " + msg + RESET);
    }

    public static void info(String msg) {
        System.out.println("\n" + CIANO + "ℹ " + msg + RESET);
    }

    public static void separador() {
        System.out.println(BRANCO + "──────────────────────────────────────────────────────" + RESET);
    }

    public static void prompt(String msg) {
        System.out.print(BOLD + msg + RESET + " ");
    }
}
