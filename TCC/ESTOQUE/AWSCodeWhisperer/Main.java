import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final SistemaEstoque sistema = new SistemaEstoque();

    public static void main(String[] args) {
        int opcao;
        do {
            System.out.println("""
                    \n===== SISTEMA DE ESTOQUE =====
                    1. Gerenciar Armazéns
                    2. Gerenciar Produtos
                    3. Movimentações
                    4. Visualizar Estoque
                    5. Histórico de Movimentações
                    0. Sair""");
            opcao = lerInt("Opção: ");
            switch (opcao) {
                case 1 -> menuArmazens();
                case 2 -> menuProdutos();
                case 3 -> menuMovimentacoes();
                case 4 -> listarEstoque();
                case 5 -> listarHistorico();
                case 0 -> System.out.println("Encerrando...");
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    // ── Armazéns ──────────────────────────────────────────────────────────────

    private static void menuArmazens() {
        System.out.println("""
                \n--- Armazéns ---
                1. Criar  2. Visualizar  3. Atualizar  4. Excluir""");
        switch (lerInt("Opção: ")) {
            case 1 -> {
                String nome = lerString("Nome: ");
                String local = lerString("Localização: ");
                System.out.println("Criado: " + sistema.criarArmazem(nome, local));
            }
            case 2 -> imprimir(sistema.listarArmazens(), "Nenhum armazém cadastrado.");
            case 3 -> {
                imprimir(sistema.listarArmazens(), "Nenhum armazém.");
                int id = lerInt("ID do armazém: ");
                String nome = lerString("Novo nome: ");
                String local = lerString("Nova localização: ");
                System.out.println(sistema.atualizarArmazem(id, nome, local) ? "Atualizado." : "Não encontrado.");
            }
            case 4 -> {
                imprimir(sistema.listarArmazens(), "Nenhum armazém.");
                int id = lerInt("ID do armazém: ");
                System.out.println(sistema.excluirArmazem(id) ? "Excluído." : "Não encontrado.");
            }
            default -> System.out.println("Opção inválida.");
        }
    }

    // ── Produtos ──────────────────────────────────────────────────────────────

    private static void menuProdutos() {
        System.out.println("""
                \n--- Produtos ---
                1. Registrar  2. Visualizar  3. Atualizar  4. Excluir""");
        switch (lerInt("Opção: ")) {
            case 1 -> {
                String nome = lerString("Nome: ");
                String desc = lerString("Descrição: ");
                double preco = lerDouble("Preço: ");
                System.out.println("Registrado: " + sistema.registrarProduto(nome, desc, preco));
            }
            case 2 -> imprimir(sistema.listarProdutos(), "Nenhum produto cadastrado.");
            case 3 -> {
                imprimir(sistema.listarProdutos(), "Nenhum produto.");
                int id = lerInt("ID do produto: ");
                String nome = lerString("Novo nome: ");
                String desc = lerString("Nova descrição: ");
                double preco = lerDouble("Novo preço: ");
                System.out.println(sistema.atualizarProduto(id, nome, desc, preco) ? "Atualizado." : "Não encontrado.");
            }
            case 4 -> {
                imprimir(sistema.listarProdutos(), "Nenhum produto.");
                int id = lerInt("ID do produto: ");
                System.out.println(sistema.excluirProduto(id) ? "Excluído." : "Não encontrado.");
            }
            default -> System.out.println("Opção inválida.");
        }
    }

    // ── Movimentações ─────────────────────────────────────────────────────────

    private static void menuMovimentacoes() {
        System.out.println("""
                \n--- Movimentações ---
                1. Entrada  2. Saída  3. Transferência""");
        switch (lerInt("Opção: ")) {
            case 1 -> {
                imprimir(sistema.listarArmazens(), "Nenhum armazém.");
                int arm = lerInt("ID do armazém: ");
                imprimir(sistema.listarProdutos(), "Nenhum produto.");
                int prod = lerInt("ID do produto: ");
                int qtd = lerInt("Quantidade: ");
                LocalDate data = lerData("Data (AAAA-MM-DD): ");
                System.out.println(sistema.registrarEntrada(arm, prod, qtd, data));
            }
            case 2 -> {
                imprimir(sistema.listarArmazens(), "Nenhum armazém.");
                int arm = lerInt("ID do armazém: ");
                imprimir(sistema.listarProdutos(), "Nenhum produto.");
                int prod = lerInt("ID do produto: ");
                int qtd = lerInt("Quantidade: ");
                LocalDate data = lerData("Data (AAAA-MM-DD): ");
                System.out.println(sistema.registrarSaida(arm, prod, qtd, data));
            }
            case 3 -> {
                imprimir(sistema.listarArmazens(), "Nenhum armazém.");
                int origem = lerInt("ID armazém origem: ");
                int destino = lerInt("ID armazém destino: ");
                imprimir(sistema.listarProdutos(), "Nenhum produto.");
                int prod = lerInt("ID do produto: ");
                int qtd = lerInt("Quantidade: ");
                LocalDate data = lerData("Data (AAAA-MM-DD): ");
                System.out.println(sistema.transferirProduto(origem, destino, prod, qtd, data));
            }
            default -> System.out.println("Opção inválida.");
        }
    }

    // ── Visualizações ─────────────────────────────────────────────────────────

    private static void listarEstoque() {
        imprimir(sistema.listarEstoques(), "Nenhum estoque registrado.");
    }

    private static void listarHistorico() {
        imprimir(sistema.listarMovimentacoes(), "Nenhuma movimentação registrada.");
    }

    // ── Utilitários ───────────────────────────────────────────────────────────

    private static <T> void imprimir(List<T> lista, String msgVazia) {
        if (lista.isEmpty()) { System.out.println(msgVazia); return; }
        lista.forEach(System.out::println);
    }

    private static int lerInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try { return Integer.parseInt(sc.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("Número inválido."); }
        }
    }

    private static double lerDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try { return Double.parseDouble(sc.nextLine().trim().replace(",", ".")); }
            catch (NumberFormatException e) { System.out.println("Valor inválido."); }
        }
    }

    private static String lerString(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    private static LocalDate lerData(String prompt) {
        while (true) {
            System.out.print(prompt);
            try { return LocalDate.parse(sc.nextLine().trim()); }
            catch (DateTimeParseException e) { System.out.println("Data inválida. Use AAAA-MM-DD."); }
        }
    }
}
