package biblioteca.util;

public class Console {
    public static final String RESET  = "\u001B[0m";
    public static final String BOLD   = "\u001B[1m";
    public static final String RED    = "\u001B[31m";
    public static final String GREEN  = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE   = "\u001B[34m";
    public static final String CYAN   = "\u001B[36m";
    public static final String WHITE  = "\u001B[37m";

    public static void sucesso(String msg) {
        System.out.println(GREEN + "  ✔  " + msg + RESET);
    }

    public static void erro(String msg) {
        System.out.println(RED + "  ✖  " + msg + RESET);
    }

    public static void aviso(String msg) {
        System.out.println(YELLOW + "  ⚠  " + msg + RESET);
    }

    public static void info(String msg) {
        System.out.println(CYAN + "  ℹ  " + msg + RESET);
    }

    public static void titulo(String msg) {
        int len = msg.length() + 4;
        String linha = "═".repeat(len);
        System.out.println();
        System.out.println(BOLD + BLUE + "╔" + linha + "╗");
        System.out.println("║  " + msg + "  ║");
        System.out.println("╚" + linha + "╝" + RESET);
    }

    public static void separador() {
        System.out.println(BLUE + "  " + "─".repeat(44) + RESET);
    }

    public static void linhaDivisoria() {
        System.out.println(BLUE + "╔" + "═".repeat(46) + "╗" + RESET);
    }
}
