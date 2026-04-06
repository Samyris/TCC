package restaurante.util;

import java.util.Scanner;

public class ConsoleUI {
    public static final String RESET   = "\033[0m";
    public static final String BOLD    = "\033[1m";
    public static final String RED     = "\033[31m";
    public static final String GREEN   = "\033[32m";
    public static final String YELLOW  = "\033[33m";
    public static final String BLUE    = "\033[34m";
    public static final String CYAN    = "\033[36m";
    public static final String WHITE   = "\033[37m";
    public static final String BG_BLUE = "\033[44m";
    public static final String BG_GREEN= "\033[42m";
    public static final String BG_RED  = "\033[41m";
    public static final String MAGENTA = "\033[35m";

    private static final Scanner scanner = new Scanner(System.in);

    public static void limparTela() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    public static void linha(char c, int tamanho) {
        System.out.println(String.valueOf(c).repeat(tamanho));
    }

    public static void linhaSimples() { linha('─', 80); }
    public static void linhaDupla()   { linha('═', 80); }

    public static void titulo(String texto) {
        System.out.println();
        linhaDupla();
        System.out.println(BOLD + CYAN + "  " + texto + RESET);
        linhaDupla();
    }

    public static void subtitulo(String texto) {
        System.out.println();
        System.out.println(BOLD + YELLOW + "  ▶ " + texto + RESET);
        linhaSimples();
    }

    public static void sucesso(String msg) {
        System.out.println(GREEN + "  ✔ " + msg + RESET);
    }

    public static void erro(String msg) {
        System.out.println(RED + "  ✘ Erro: " + msg + RESET);
    }

    public static void aviso(String msg) {
        System.out.println(YELLOW + "  ⚠ " + msg + RESET);
    }

    public static void info(String msg) {
        System.out.println(CYAN + "  ℹ " + msg + RESET);
    }

    public static void cozinha(String msg) {
        System.out.println(MAGENTA + "  🍳 COZINHA: " + msg + RESET);
    }

    public static String lerString(String prompt) {
        System.out.print(BOLD + "  → " + prompt + ": " + RESET);
        return scanner.nextLine().trim();
    }

    public static String lerStringOpcional(String prompt) {
        System.out.print("  → " + prompt + " (Enter para pular): ");
        return scanner.nextLine().trim();
    }

    public static int lerInteiro(String prompt, int min, int max) {
        while (true) {
            try {
                String input = lerString(prompt + " [" + min + "-" + max + "]");
                int valor = Integer.parseInt(input);
                if (valor >= min && valor <= max) return valor;
                erro("Digite um número entre " + min + " e " + max);
            } catch (NumberFormatException e) {
                erro("Digite um número válido");
            }
        }
    }

    public static double lerDouble(String prompt) {
        while (true) {
            try {
                String input = lerString(prompt);
                double valor = Double.parseDouble(input.replace(",", "."));
                if (valor >= 0) return valor;
                erro("Digite um valor positivo");
            } catch (NumberFormatException e) {
                erro("Digite um valor válido (ex: 12.50)");
            }
        }
    }

    public static boolean confirmar(String pergunta) {
        String resp = lerString(pergunta + " (s/n)").toLowerCase();
        return resp.equals("s") || resp.equals("sim");
    }

    public static void pausar() {
        System.out.print("\n  " + YELLOW + "Pressione Enter para continuar..." + RESET);
        scanner.nextLine();
    }

    public static void cabecalhoSistema() {
        limparTela();
        System.out.println(BOLD + CYAN);
        System.out.println("  ╔══════════════════════════════════════════════════════════════════╗");
        System.out.println("  ║         🍴  SISTEMA DE PEDIDOS - RESTAURANTE  🍴                ║");
        System.out.println("  ║              Gestão Completa de Cozinha e Pagamentos             ║");
        System.out.println("  ╚══════════════════════════════════════════════════════════════════╝");
        System.out.println(RESET);
    }

    public static void opcaoMenu(int num, String texto) {
        System.out.printf("  %s[%d]%s %s%n", YELLOW, num, RESET, texto);
    }

    public static void opcaoMenu(String tecla, String texto) {
        System.out.printf("  %s[%s]%s %s%n", YELLOW, tecla, RESET, texto);
    }
}
