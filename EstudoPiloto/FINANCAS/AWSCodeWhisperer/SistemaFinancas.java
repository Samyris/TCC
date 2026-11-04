import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class SistemaFinancas {
    private static final Scanner sc = new Scanner(System.in);
    private static final GerenciadorFinanceiro gerenciador = new GerenciadorFinanceiro();
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static void main(String[] args) {
        int opcao;
        do {
            exibirMenu();
            opcao = lerInt("Opção: ");
            switch (opcao) {
                case 1  -> registrarReceita();
                case 2  -> registrarDespesa();
                case 3  -> atualizarReceita();
                case 4  -> atualizarDespesa();
                case 5  -> excluirReceita();
                case 6  -> excluirDespesa();
                case 7  -> exibirSaldo();
                case 8  -> listarReceitas();
                case 9  -> listarDespesas();
                case 10 -> exibirReceitasPorCategoria();
                case 11 -> exibirDespesasPorCategoria();
                case 12 -> gerenciador.gerarRelatorio();
                case 0  -> System.out.println("Encerrando o sistema. Até logo!");
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    private static void exibirMenu() {
        System.out.println("""
                \n===== SISTEMA DE FINANÇAS PESSOAIS =====
                 1. Registrar Receita
                 2. Registrar Despesa
                 3. Atualizar Receita
                 4. Atualizar Despesa
                 5. Excluir Receita
                 6. Excluir Despesa
                 7. Ver Saldo Atual
                 8. Listar Receitas
                 9. Listar Despesas
                10. Receitas por Categoria
                11. Despesas por Categoria
                12. Gerar Relatório Financeiro
                 0. Sair
                ==========================================""");
    }

    private static void registrarReceita() {
        System.out.println("\n-- Registrar Receita --");
        double valor      = lerDouble("Valor (R$): ");
        LocalDate data    = lerData("Data (dd/MM/yyyy): ");
        String categoria  = lerTexto("Categoria: ");
        String descricao  = lerTexto("Descrição: ");
        gerenciador.adicionarReceita(valor, data, categoria, descricao);
    }

    private static void registrarDespesa() {
        System.out.println("\n-- Registrar Despesa --");
        double valor      = lerDouble("Valor (R$): ");
        LocalDate data    = lerData("Data (dd/MM/yyyy): ");
        String categoria  = lerTexto("Categoria: ");
        String descricao  = lerTexto("Descrição: ");
        gerenciador.adicionarDespesa(valor, data, categoria, descricao);
    }

    private static void atualizarReceita() {
        listarReceitas();
        int id            = lerInt("ID da receita a atualizar: ");
        double valor      = lerDouble("Novo valor (R$): ");
        LocalDate data    = lerData("Nova data (dd/MM/yyyy): ");
        String categoria  = lerTexto("Nova categoria: ");
        String descricao  = lerTexto("Nova descrição: ");
        gerenciador.atualizarReceita(id, valor, data, categoria, descricao);
    }

    private static void atualizarDespesa() {
        listarDespesas();
        int id            = lerInt("ID da despesa a atualizar: ");
        double valor      = lerDouble("Novo valor (R$): ");
        LocalDate data    = lerData("Nova data (dd/MM/yyyy): ");
        String categoria  = lerTexto("Nova categoria: ");
        String descricao  = lerTexto("Nova descrição: ");
        gerenciador.atualizarDespesa(id, valor, data, categoria, descricao);
    }

    private static void excluirReceita() {
        listarReceitas();
        gerenciador.excluirReceita(lerInt("ID da receita a excluir: "));
    }

    private static void excluirDespesa() {
        listarDespesas();
        gerenciador.excluirDespesa(lerInt("ID da despesa a excluir: "));
    }

    private static void exibirSaldo() {
        System.out.printf("%nSaldo atual: R$ %.2f%n", gerenciador.calcularSaldo());
    }

    private static void listarReceitas() {
        System.out.println("\n-- Receitas Registradas --");
        var lista = gerenciador.listarReceitas();
        if (lista.isEmpty()) System.out.println("Nenhuma receita registrada.");
        else lista.forEach(System.out::println);
    }

    private static void listarDespesas() {
        System.out.println("\n-- Despesas Registradas --");
        var lista = gerenciador.listarDespesas();
        if (lista.isEmpty()) System.out.println("Nenhuma despesa registrada.");
        else lista.forEach(System.out::println);
    }

    private static void exibirReceitasPorCategoria() {
        System.out.println("\n-- Receitas por Categoria --");
        var mapa = gerenciador.receitasPorCategoria();
        if (mapa.isEmpty()) System.out.println("Nenhuma receita registrada.");
        else mapa.forEach((cat, val) -> System.out.printf("  %-20s R$ %.2f%n", cat, val));
    }

    private static void exibirDespesasPorCategoria() {
        System.out.println("\n-- Despesas por Categoria --");
        var mapa = gerenciador.despesasPorCategoria();
        if (mapa.isEmpty()) System.out.println("Nenhuma despesa registrada.");
        else mapa.forEach((cat, val) -> System.out.printf("  %-20s R$ %.2f%n", cat, val));
    }

    // ── Helpers de leitura ────────────────────────────────────────────────────

    private static int lerInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try { return Integer.parseInt(sc.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("Valor inválido. Tente novamente."); }
        }
    }

    private static double lerDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try { return Double.parseDouble(sc.nextLine().trim().replace(",", ".")); }
            catch (NumberFormatException e) { System.out.println("Valor inválido. Tente novamente."); }
        }
    }

    private static LocalDate lerData(String prompt) {
        while (true) {
            System.out.print(prompt);
            try { return LocalDate.parse(sc.nextLine().trim(), FMT); }
            catch (DateTimeParseException e) { System.out.println("Data inválida. Use o formato dd/MM/yyyy."); }
        }
    }

    private static String lerTexto(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }
}
