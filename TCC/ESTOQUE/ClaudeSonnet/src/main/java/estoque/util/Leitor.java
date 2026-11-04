package estoque.util;

import java.util.Scanner;

public class Leitor {
    private static final Scanner sc = new Scanner(System.in);

    public static String texto(String prompt) {
        System.out.print(Console.BOLD_CYAN + "  " + prompt + Console.RESET + " ");
        return sc.nextLine().trim();
    }

    public static String textoOpcional(String prompt, String valorAtual) {
        System.out.print(Console.CYAN + "  " + prompt
                + Console.WHITE + " [" + valorAtual + "] (ENTER para manter): "
                + Console.RESET);
        String entrada = sc.nextLine().trim();
        return entrada.isBlank() ? null : entrada;
    }

    public static int inteiro(String prompt) {
        while (true) {
            System.out.print(Console.BOLD_CYAN + "  " + prompt + Console.RESET + " ");
            String linha = sc.nextLine().trim();
            try {
                return Integer.parseInt(linha);
            } catch (NumberFormatException e) {
                Console.erro("Digite um número inteiro válido.");
            }
        }
    }

    public static int inteiro(String prompt, int min, int max) {
        while (true) {
            int v = inteiro(prompt);
            if (v >= min && v <= max) return v;
            Console.erro("Digite um valor entre " + min + " e " + max + ".");
        }
    }

    public static double decimal(String prompt) {
        while (true) {
            System.out.print(Console.BOLD_CYAN + "  " + prompt + Console.RESET + " ");
            String linha = sc.nextLine().trim().replace(',', '.');
            try {
                return Double.parseDouble(linha);
            } catch (NumberFormatException e) {
                Console.erro("Digite um valor decimal válido (ex: 10.50).");
            }
        }
    }

    public static Double decimalOpcional(String prompt, double valorAtual) {
        System.out.print(Console.CYAN + "  " + prompt
                + Console.WHITE + " [" + String.format("%.2f", valorAtual) + "] (ENTER para manter): "
                + Console.RESET);
        String entrada = sc.nextLine().trim().replace(',', '.');
        if (entrada.isBlank()) return null;
        try {
            return Double.parseDouble(entrada);
        } catch (NumberFormatException e) {
            Console.erro("Valor inválido, mantendo o atual.");
            return null;
        }
    }

    public static boolean confirmar(String prompt) {
        while (true) {
            System.out.print(Console.BOLD_YELLOW + "  " + prompt + " (s/n): " + Console.RESET);
            String r = sc.nextLine().trim().toLowerCase();
            if (r.equals("s") || r.equals("sim")) return true;
            if (r.equals("n") || r.equals("nao") || r.equals("não")) return false;
            Console.erro("Digite 's' para sim ou 'n' para não.");
        }
    }
}
