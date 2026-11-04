import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static SistemaEstoque sistema = new SistemaEstoque();

    public static void main(String[] args) {
        int opcao;
        do {
            System.out.println("\n===== SISTEMA DE ESTOQUE =====");
            System.out.println("1. Gerenciar Armazéns");
            System.out.println("2. Gerenciar Produtos");
            System.out.println("3. Movimentações");
            System.out.println("4. Ver Estoque por Armazém");
            System.out.println("5. Histórico de Movimentações");
            System.out.println("0. Sair");
            System.out.print("Opção: ");
            opcao = lerInt();
            switch (opcao) {
                case 1 -> menuArmazens();
                case 2 -> menuProdutos();
                case 3 -> menuMovimentacoes();
                case 4 -> menuEstoque();
                case 5 -> listarMovimentacoes();
                case 0 -> System.out.println("Encerrando...");
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    // ===== ARMAZÉNS =====
    static void menuArmazens() {
        System.out.println("\n-- Armazéns --");
        System.out.println("1. Criar  2. Listar  3. Atualizar  4. Excluir");
        System.out.print("Opção: ");
        switch (lerInt()) {
            case 1 -> {
                System.out.print("Nome: "); String nome = sc.nextLine();
                System.out.print("Localização: "); String loc = sc.nextLine();
                System.out.println("Criado: " + sistema.criarArmazem(nome, loc));
            }
            case 2 -> {
                if (sistema.listarArmazens().isEmpty()) System.out.println("Nenhum armazém cadastrado.");
                else sistema.listarArmazens().forEach(System.out::println);
            }
            case 3 -> {
                sistema.listarArmazens().forEach(System.out::println);
                System.out.print("ID do armazém: "); int id = lerInt();
                System.out.print("Novo nome (Enter para manter): "); String nome = sc.nextLine();
                System.out.print("Nova localização (Enter para manter): "); String loc = sc.nextLine();
                System.out.println(sistema.atualizarArmazem(id, nome, loc) ? "Atualizado." : "Armazém não encontrado.");
            }
            case 4 -> {
                sistema.listarArmazens().forEach(System.out::println);
                System.out.print("ID do armazém: "); int id = lerInt();
                System.out.println(sistema.excluirArmazem(id) ? "Excluído." : "Armazém não encontrado.");
            }
            default -> System.out.println("Opção inválida.");
        }
    }

    // ===== PRODUTOS =====
    static void menuProdutos() {
        System.out.println("\n-- Produtos --");
        System.out.println("1. Registrar  2. Listar  3. Atualizar  4. Excluir");
        System.out.print("Opção: ");
        switch (lerInt()) {
            case 1 -> {
                System.out.print("Nome: "); String nome = sc.nextLine();
                System.out.print("Descrição: "); String desc = sc.nextLine();
                System.out.print("Preço: "); double preco = lerDouble();
                System.out.println("Registrado: " + sistema.registrarProduto(nome, desc, preco));
            }
            case 2 -> {
                if (sistema.listarProdutos().isEmpty()) System.out.println("Nenhum produto cadastrado.");
                else sistema.listarProdutos().forEach(System.out::println);
            }
            case 3 -> {
                sistema.listarProdutos().forEach(System.out::println);
                System.out.print("ID do produto: "); int id = lerInt();
                System.out.print("Novo nome (Enter para manter): "); String nome = sc.nextLine();
                System.out.print("Nova descrição (Enter para manter): "); String desc = sc.nextLine();
                System.out.print("Novo preço (0 para manter): "); double preco = lerDouble();
                System.out.println(sistema.atualizarProduto(id, nome, desc, preco) ? "Atualizado." : "Produto não encontrado.");
            }
            case 4 -> {
                sistema.listarProdutos().forEach(System.out::println);
                System.out.print("ID do produto: "); int id = lerInt();
                System.out.println(sistema.excluirProduto(id) ? "Excluído." : "Produto não encontrado.");
            }
            default -> System.out.println("Opção inválida.");
        }
    }

    // ===== MOVIMENTAÇÕES =====
    static void menuMovimentacoes() {
        System.out.println("\n-- Movimentações --");
        System.out.println("1. Entrada  2. Saída  3. Transferência");
        System.out.print("Opção: ");
        int op = lerInt();
        if (op < 1 || op > 3) { System.out.println("Opção inválida."); return; }

        sistema.listarArmazens().forEach(System.out::println);
        sistema.listarProdutos().forEach(System.out::println);

        if (op == 3) {
            System.out.print("ID armazém origem: "); int origem = lerInt();
            System.out.print("ID armazém destino: "); int destino = lerInt();
            System.out.print("ID produto: "); int prod = lerInt();
            System.out.print("Quantidade: "); int qtd = lerInt();
            System.out.println(sistema.transferirProduto(origem, destino, prod, qtd, LocalDate.now()));
        } else {
            System.out.print("ID armazém: "); int arm = lerInt();
            System.out.print("ID produto: "); int prod = lerInt();
            System.out.print("Quantidade: "); int qtd = lerInt();
            System.out.println(op == 1
                ? sistema.registrarEntrada(arm, prod, qtd, LocalDate.now())
                : sistema.registrarSaida(arm, prod, qtd, LocalDate.now()));
        }
    }

    static void menuEstoque() {
        sistema.listarArmazens().forEach(System.out::println);
        System.out.print("ID do armazém: "); int id = lerInt();
        sistema.exibirEstoqueArmazem(id);
    }

    static void listarMovimentacoes() {
        if (sistema.getMovimentacoes().isEmpty()) System.out.println("Nenhuma movimentação registrada.");
        else sistema.getMovimentacoes().forEach(System.out::println);
    }

    // ===== UTILITÁRIOS =====
    static int lerInt() {
        try { int v = Integer.parseInt(sc.nextLine().trim()); return v; }
        catch (NumberFormatException e) { return -1; }
    }

    static double lerDouble() {
        try { return Double.parseDouble(sc.nextLine().trim().replace(",", ".")); }
        catch (NumberFormatException e) { return 0; }
    }
}
