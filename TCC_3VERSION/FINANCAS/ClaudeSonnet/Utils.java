import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Utils {
    private static final Scanner sc = new Scanner(System.in);

    public static final String RESET  = "\u001B[0m";
    public static final String BOLD   = "\u001B[1m";
    public static final String GREEN  = "\u001B[32m";
    public static final String RED    = "\u001B[31m";
    public static final String YELLOW = "\u001B[33m";
    public static final String CYAN   = "\u001B[36m";
    public static final String BLUE   = "\u001B[34m";
    public static final String MAGENTA= "\u001B[35m";
    public static final String WHITE  = "\u001B[37m";

    public static void linha(char c, int n) {
        System.out.println(String.valueOf(c).repeat(n));
    }

    public static void cabecalho(String titulo) {
        System.out.println();
        linha('═', 60);
        System.out.println(BOLD + CYAN + "  " + titulo + RESET);
        linha('═', 60);
    }

    public static void sucesso(String msg) {
        System.out.println(GREEN + "✔ " + msg + RESET);
    }

    public static void erro(String msg) {
        System.out.println(RED + "✘ " + msg + RESET);
    }

    public static void aviso(String msg) {
        System.out.println(YELLOW + "⚠ " + msg + RESET);
    }

    public static void info(String msg) {
        System.out.println(CYAN + "ℹ " + msg + RESET);
    }

    public static String lerString(String prompt) {
        System.out.print(BOLD + prompt + RESET + " ");
        return sc.nextLine().trim();
    }

    public static double lerDouble(String prompt) {
        while (true) {
            System.out.print(BOLD + prompt + RESET + " ");
            String input = sc.nextLine().trim().replace(",", ".");
            try {
                double val = Double.parseDouble(input);
                if (val <= 0) {
                    erro("O valor deve ser maior que zero.");
                    continue;
                }
                return val;
            } catch (NumberFormatException e) {
                erro("Valor inválido. Use números (ex: 1500.00 ou 1500,00).");
            }
        }
    }

    public static int lerInt(String prompt) {
        while (true) {
            System.out.print(BOLD + prompt + RESET + " ");
            String input = sc.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                erro("Digite um número inteiro válido.");
            }
        }
    }

    public static int lerOpcao(String prompt, int min, int max) {
        while (true) {
            int op = lerInt(prompt);
            if (op >= min && op <= max) return op;
            erro("Opção inválida. Escolha entre " + min + " e " + max + ".");
        }
    }

    public static LocalDate lerData(String prompt) {
        while (true) {
            System.out.print(BOLD + prompt + RESET + " ");
            String input = sc.nextLine().trim();
            if (input.isBlank()) return LocalDate.now();
            try {
                return LocalDate.parse(input, Transacao.FORMATTER);
            } catch (DateTimeParseException e) {
                erro("Data inválida. Use o formato dd/MM/yyyy.");
            }
        }
    }

    public static Categoria selecionarCategoria(boolean soReceitas) {
        Categoria[] todas = Categoria.values();
        System.out.println();
        if (soReceitas) {
            System.out.println(BOLD + "  Categorias de Receita:" + RESET);
            Categoria[] cats = {Categoria.SALARIO, Categoria.FREELANCE, Categoria.INVESTIMENTO,
                                Categoria.BONUS, Categoria.ALUGUEL_RECEBIDO, Categoria.OUTROS_RECEITA};
            for (int i = 0; i < cats.length; i++) {
                System.out.printf("  %2d. %s%n", i + 1, cats[i].getDescricao());
            }
            int op = lerOpcao("  Escolha a categoria:", 1, cats.length);
            return cats[op - 1];
        } else {
            System.out.println(BOLD + "  Categorias de Despesa:" + RESET);
            Categoria[] cats = {Categoria.ALIMENTACAO, Categoria.TRANSPORTE, Categoria.MORADIA,
                                Categoria.SAUDE, Categoria.EDUCACAO, Categoria.LAZER,
                                Categoria.VESTUARIO, Categoria.CONTAS, Categoria.OUTROS_DESPESA};
            for (int i = 0; i < cats.length; i++) {
                System.out.printf("  %2d. %s%n", i + 1, cats[i].getDescricao());
            }
            int op = lerOpcao("  Escolha a categoria:", 1, cats.length);
            return cats[op - 1];
        }
    }

    public static void pausar() {
        System.out.println();
        System.out.print(YELLOW + "  Pressione ENTER para continuar..." + RESET);
        sc.nextLine();
    }

    public static String formatarMoeda(double valor) {
        return String.format("R$ %,.2f", valor);
    }

    public static String colorirValor(double valor) {
        if (valor >= 0) return GREEN + formatarMoeda(valor) + RESET;
        return RED + formatarMoeda(valor) + RESET;
    }
}
