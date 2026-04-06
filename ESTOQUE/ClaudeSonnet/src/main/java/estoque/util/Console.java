package estoque.util;

public class Console {

    // ANSI color codes
    public static final String RESET   = "\033[0m";
    public static final String BOLD    = "\033[1m";
    public static final String RED     = "\033[0;31m";
    public static final String GREEN   = "\033[0;32m";
    public static final String YELLOW  = "\033[0;33m";
    public static final String BLUE    = "\033[0;34m";
    public static final String MAGENTA = "\033[0;35m";
    public static final String CYAN    = "\033[0;36m";
    public static final String WHITE   = "\033[0;37m";
    public static final String BOLD_GREEN  = "\033[1;32m";
    public static final String BOLD_CYAN   = "\033[1;36m";
    public static final String BOLD_YELLOW = "\033[1;33m";
    public static final String BOLD_RED    = "\033[1;31m";
    public static final String BOLD_BLUE   = "\033[1;34m";
    public static final String BG_BLUE     = "\033[44m";
    public static final String BG_GREEN    = "\033[42m";
    public static final String BG_RED      = "\033[41m";

    public static void limpar() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    public static void linha(char c, int tamanho) {
        System.out.println(CYAN + String.valueOf(c).repeat(tamanho) + RESET);
    }

    public static void linhaDupla(int tamanho) {
        System.out.println(CYAN + "═".repeat(tamanho) + RESET);
    }

    public static void linhaSimplesColor(String cor, int tamanho) {
        System.out.println(cor + "─".repeat(tamanho) + RESET);
    }

    public static void titulo(String texto) {
        System.out.println();
        linhaDupla(60);
        System.out.println(BOLD_CYAN + "  " + texto + RESET);
        linhaDupla(60);
    }

    public static void subtitulo(String texto) {
        System.out.println();
        System.out.println(BOLD_YELLOW + "  ▶ " + texto + RESET);
        linhaSimplesColor(YELLOW, 50);
    }

    public static void sucesso(String msg) {
        System.out.println(BOLD_GREEN + "  ✔  " + msg + RESET);
    }

    public static void erro(String msg) {
        System.out.println(BOLD_RED + "  ✘  " + msg + RESET);
    }

    public static void aviso(String msg) {
        System.out.println(BOLD_YELLOW + "  ⚠  " + msg + RESET);
    }

    public static void info(String msg) {
        System.out.println(CYAN + "  ℹ  " + msg + RESET);
    }

    public static void itemLista(String msg) {
        System.out.println(WHITE + "   • " + msg + RESET);
    }

    public static void campo(String label, String valor) {
        System.out.printf("   %s%-16s%s %s%s%s%n",
                BOLD_CYAN, label + ":", RESET, WHITE, valor, RESET);
    }

    public static void pressEnter() {
        System.out.println();
        System.out.print(YELLOW + "  Pressione ENTER para continuar..." + RESET);
        try { System.in.read(); } catch (Exception ignored) {}
        try {
            // Consume remaining input
            while (System.in.available() > 0) System.in.read();
        } catch (Exception ignored) {}
    }

    public static void cabecalhoTabela(String... colunas) {
        System.out.println();
        StringBuilder sb = new StringBuilder(BOLD_BLUE);
        sb.append("  ");
        for (String col : colunas) {
            sb.append(String.format("%-20s", col));
        }
        sb.append(RESET);
        System.out.println(sb);
        linhaSimplesColor(BLUE, 60);
    }

    public static void banner() {
        limpar();
        System.out.println(BOLD_CYAN);
        System.out.println("  ╔══════════════════════════════════════════════════════════╗");
        System.out.println("  ║                                                          ║");
        System.out.println("  ║     📦  SISTEMA DE CONTROLE DE ESTOQUE                  ║");
        System.out.println("  ║          Multi-Armazéns  •  v1.0                        ║");
        System.out.println("  ║                                                          ║");
        System.out.println("  ╚══════════════════════════════════════════════════════════╝");
        System.out.println(RESET);
    }
}
