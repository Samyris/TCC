import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    private static final GerenciadorFinancas gerenciador = new GerenciadorFinancas();
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao;
        do {
            System.out.println("\n===== FINANÇAS PESSOAIS =====");
            System.out.println("1. Registrar Receita");
            System.out.println("2. Registrar Despesa");
            System.out.println("3. Atualizar Transação");
            System.out.println("4. Excluir Transação");
            System.out.println("5. Ver Saldo Atual");
            System.out.println("6. Ver Receitas por Categoria");
            System.out.println("7. Ver Despesas por Categoria");
            System.out.println("8. Gerar Relatório Financeiro");
            System.out.println("0. Sair");
            System.out.print("Opção: ");
            opcao = lerInt();

            switch (opcao) {
                case 1 -> registrar(true);
                case 2 -> registrar(false);
                case 3 -> atualizar();
                case 4 -> excluir();
                case 5 -> System.out.printf("Saldo atual: R$ %.2f%n", gerenciador.getSaldo());
                case 6 -> exibirPorCategoria(true);
                case 7 -> exibirPorCategoria(false);
                case 8 -> gerenciador.gerarRelatorio();
                case 0 -> System.out.println("Saindo...");
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    private static void registrar(boolean ehReceita) {
        System.out.print("Valor: R$ ");
        double valor = lerDouble();
        System.out.print("Data (AAAA-MM-DD): ");
        LocalDate data = lerData();
        Categoria categoria = escolherCategoria(ehReceita);
        System.out.print("Descrição: ");
        String descricao = sc.nextLine();

        Transacao t = gerenciador.adicionar(valor, data, categoria, descricao, ehReceita);
        System.out.println((ehReceita ? "Receita" : "Despesa") + " registrada: " + t);
    }

    private static void atualizar() {
        System.out.print("ID da transação a atualizar: ");
        int id = lerInt();
        gerenciador.buscarPorId(id).ifPresentOrElse(t -> {
            System.out.print("Novo valor (atual: " + t.getValor() + "): R$ ");
            double valor = lerDouble();
            System.out.print("Nova data (atual: " + t.getData() + ") (AAAA-MM-DD): ");
            LocalDate data = lerData();
            Categoria categoria = escolherCategoria(t.isReceita());
            System.out.print("Nova descrição: ");
            String descricao = sc.nextLine();
            gerenciador.atualizar(id, valor, data, categoria, descricao);
            System.out.println("Transação atualizada com sucesso.");
        }, () -> System.out.println("Transação não encontrada."));
    }

    private static void excluir() {
        System.out.print("ID da transação a excluir: ");
        int id = lerInt();
        System.out.println(gerenciador.excluir(id) ? "Excluída com sucesso." : "Transação não encontrada.");
    }

    private static void exibirPorCategoria(boolean ehReceita) {
        System.out.println((ehReceita ? "Receitas" : "Despesas") + " por categoria:");
        gerenciador.totalPorCategoria(ehReceita)
                .forEach((c, v) -> System.out.printf("  %s: R$ %.2f%n", c, v));
    }

    private static Categoria escolherCategoria(boolean ehReceita) {
        Categoria[] categorias = Categoria.values();
        System.out.println("Categorias disponíveis:");
        for (int i = 0; i < categorias.length; i++) {
            System.out.printf("  %d. %s%n", i + 1, categorias[i]);
        }
        System.out.print("Escolha (número): ");
        int idx = lerInt() - 1;
        if (idx < 0 || idx >= categorias.length) {
            System.out.println("Inválido, usando OUTROS.");
            return ehReceita ? Categoria.OUTROS_RECEITA : Categoria.OUTROS_DESPESA;
        }
        return categorias[idx];
    }

    private static int lerInt() {
        while (true) {
            try {
                int v = Integer.parseInt(sc.nextLine().trim());
                return v;
            } catch (NumberFormatException e) {
                System.out.print("Valor inválido, tente novamente: ");
            }
        }
    }

    private static double lerDouble() {
        while (true) {
            try {
                double v = Double.parseDouble(sc.nextLine().trim().replace(",", "."));
                return v;
            } catch (NumberFormatException e) {
                System.out.print("Valor inválido, tente novamente: R$ ");
            }
        }
    }

    private static LocalDate lerData() {
        while (true) {
            try {
                return LocalDate.parse(sc.nextLine().trim());
            } catch (DateTimeParseException e) {
                System.out.print("Data inválida (AAAA-MM-DD), tente novamente: ");
            }
        }
    }
}
