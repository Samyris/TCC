import java.util.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class SistemaEstoque {
    private static Map<Integer, Armazem> armazens = new HashMap<>();
    private static Map<Integer, Produto> produtos = new HashMap<>();
    private static int armazemIdCounter = 1;
    private static int produtoIdCounter = 1;
    private static Scanner scanner = new Scanner(System.in);
    private static DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    public static void main(String[] args) {
        boolean rodando = true;
        while (rodando) {
            exibirMenu();
            int opcao = lerInteiro("Escolha uma opção: ");
            System.out.println("--------------------------------------------------");
            
            try {
                switch (opcao) {
                    case 1 -> criarArmazem();
                    case 2 -> visualizarArmazens();
                    case 3 -> atualizarArmazem();
                    case 4 -> excluirArmazem();
                    case 5 -> registrarProduto();
                    case 6 -> visualizarProdutos();
                    case 7 -> atualizarProduto();
                    case 8 -> excluirProduto();
                    case 9 -> registrarEntrada();
                    case 10 -> registrarSaida();
                    case 11 -> transferirProduto();
                    case 0 -> rodando = false;
                    default -> System.out.println("Opção inválida.");
                }
            } catch (Exception e) {
                System.out.println("Erro durante a operação: " + e.getMessage());
            }
            System.out.println("--------------------------------------------------");
        }
        System.out.println("Sistema encerrado.");
    }

    private static void exibirMenu() {
        System.out.println("\n=== SISTEMA DE CONTROLE DE ESTOQUE MULTI-ARMAZÉM ===");
        System.out.println("--- Gestão de Armazéns ---");
        System.out.println("1. Criar Armazém");
        System.out.println("2. Visualizar Armazéns");
        System.out.println("3. Atualizar Armazém");
        System.out.println("4. Excluir Armazém");
        System.out.println("--- Gestão de Produtos ---");
        System.out.println("5. Registrar Produto");
        System.out.println("6. Visualizar Produtos e Estoque Global");
        System.out.println("7. Atualizar Produto");
        System.out.println("8. Excluir Produto");
        System.out.println("--- Movimentação de Estoque ---");
        System.out.println("9. Entrada de Produtos");
        System.out.println("10. Saída de Produtos");
        System.out.println("11. Transferência entre Armazéns");
        System.out.println("0. Sair");
    }

    // --- MÉTODOS DE ARMAZÉM ---

    private static void criarArmazem() {
        String nome = lerString("Nome do Armazém: ");
        String local = lerString("Localização do Armazém: ");
        Armazem a = new Armazem(armazemIdCounter++, nome, local);
        armazens.put(a.getId(), a);
        System.out.println("Armazém criado com sucesso! ID: " + a.getId());
    }

    private static void visualizarArmazens() {
        if (armazens.isEmpty()) {
            System.out.println("Nenhum armazém cadastrado.");
            return;
        }
        for (Armazem a : armazens.values()) {
            System.out.println(a);
            System.out.println("  Estoque atual:");
            if (a.getEstoque().isEmpty()) {
                System.out.println("    Vazio.");
            } else {
                a.getEstoque().forEach((prodId, qtd) -> {
                    Produto p = produtos.get(prodId);
                    if (p != null && qtd > 0) {
                        System.out.println("    - " + p.getNome() + ": " + qtd + " unidades");
                    }
                });
            }
        }
    }

    private static void atualizarArmazem() {
        int id = lerInteiro("ID do Armazém a atualizar: ");
        Armazem a = armazens.get(id);
        if (a != null) {
            a.setNome(lerString("Novo nome (atual: " + a.getNome() + "): "));
            a.setLocalizacao(lerString("Nova localização (atual: " + a.getLocalizacao() + "): "));
            System.out.println("Armazém atualizado.");
        } else {
            System.out.println("Armazém não encontrado.");
        }
    }

    private static void excluirArmazem() {
        int id = lerInteiro("ID do Armazém a excluir: ");
        if (armazens.remove(id) != null) {
            System.out.println("Armazém excluído com sucesso.");
        } else {
            System.out.println("Armazém não encontrado.");
        }
    }

    // --- MÉTODOS DE PRODUTO ---

    private static void registrarProduto() {
        String nome = lerString("Nome do Produto: ");
        String desc = lerString("Descrição: ");
        double preco = lerDouble("Preço: R$");
        Produto p = new Produto(produtoIdCounter++, nome, desc, preco);
        produtos.put(p.getId(), p);
        System.out.println("Produto registrado com sucesso! ID: " + p.getId());
        System.out.println("Dica: Use a opção 'Entrada de Produtos' para adicionar estoque deste item a um armazém.");
    }

    private static void visualizarProdutos() {
        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto cadastrado.");
            return;
        }
        for (Produto p : produtos.values()) {
            int estoqueTotal = calcularEstoqueGlobal(p.getId());
            System.out.println(p.toString() + " | Estoque Global: " + estoqueTotal);
        }
    }

    private static int calcularEstoqueGlobal(int produtoId) {
        return armazens.values().stream()
                .mapToInt(a -> a.getQuantidadeProduto(produtoId))
                .sum();
    }

    private static void atualizarProduto() {
        int id = lerInteiro("ID do Produto a atualizar: ");
        Produto p = produtos.get(id);
        if (p != null) {
            p.setNome(lerString("Novo nome (atual: " + p.getNome() + "): "));
            p.setDescricao(lerString("Nova descrição (atual: " + p.getDescricao() + "): "));
            p.setPreco(lerDouble("Novo preço (atual: " + p.getPreco() + "): R$"));
            System.out.println("Produto atualizado.");
        } else {
            System.out.println("Produto não encontrado.");
        }
    }

    private static void excluirProduto() {
        int id = lerInteiro("ID do Produto a excluir: ");
        if (produtos.remove(id) != null) {
            // Remove o produto do inventário de todos os armazéns
            for (Armazem a : armazens.values()) {
                a.getEstoque().remove(id);
            }
            System.out.println("Produto excluído com sucesso do catálogo e de todos os armazéns.");
        } else {
            System.out.println("Produto não encontrado.");
        }
    }

    // --- MÉTODOS DE MOVIMENTAÇÃO ---

    private static void registrarEntrada() {
        int armazemId = lerInteiro("ID do Armazém: ");
        int produtoId = lerInteiro("ID do Produto: ");
        int qtd = lerInteiro("Quantidade de Entrada: ");

        if (!armazens.containsKey(armazemId)) { System.out.println("Armazém inválido."); return; }
        if (!produtos.containsKey(produtoId)) { System.out.println("Produto inválido."); return; }
        if (qtd <= 0) { System.out.println("Quantidade deve ser maior que zero."); return; }

        armazens.get(armazemId).adicionarEstoque(produtoId, qtd);
        System.out.println("[" + dtf.format(LocalDateTime.now()) + "] Entrada registrada com sucesso!");
    }

    private static void registrarSaida() {
        int armazemId = lerInteiro("ID do Armazém: ");
        int produtoId = lerInteiro("ID do Produto: ");
        int qtd = lerInteiro("Quantidade de Saída: ");

        Armazem armazem = armazens.get(armazemId);
        if (armazem == null) { System.out.println("Armazém inválido."); return; }
        if (!produtos.containsKey(produtoId)) { System.out.println("Produto inválido."); return; }
        if (qtd <= 0) { System.out.println("Quantidade deve ser maior que zero."); return; }

        if (armazem.removerEstoque(produtoId, qtd)) {
            System.out.println("[" + dtf.format(LocalDateTime.now()) + "] Saída registrada com sucesso!");
        } else {
            System.out.println("Estoque insuficiente neste armazém! Saldo atual: " + armazem.getQuantidadeProduto(produtoId));
        }
    }

    private static void transferirProduto() {
        int idOrigem = lerInteiro("ID do Armazém de Origem: ");
        int idDestino = lerInteiro("ID do Armazém de Destino: ");
        int produtoId = lerInteiro("ID do Produto a transferir: ");
        int qtd = lerInteiro("Quantidade a transferir: ");

        Armazem origem = armazens.get(idOrigem);
        Armazem destino = armazens.get(idDestino);

        if (origem == null || destino == null) { System.out.println("Armazém de origem ou destino inválido."); return; }
        if (!produtos.containsKey(produtoId)) { System.out.println("Produto inválido."); return; }
        if (qtd <= 0) { System.out.println("Quantidade deve ser maior que zero."); return; }

        if (origem.removerEstoque(produtoId, qtd)) {
            destino.adicionarEstoque(produtoId, qtd);
            System.out.println("[" + dtf.format(LocalDateTime.now()) + "] Transferência de " + qtd + " unidades concluída com sucesso!");
        } else {
            System.out.println("Estoque insuficiente no armazém de origem para realizar a transferência.");
        }
    }

    // --- FUNÇÕES UTILITÁRIAS (Input) ---

    private static String lerString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static int lerInteiro(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int valor = Integer.parseInt(scanner.nextLine().trim());
                return valor;
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Digite um número inteiro.");
            }
        }
    }

    private static double lerDouble(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                double valor = Double.parseDouble(scanner.nextLine().trim().replace(",", "."));
                return valor;
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Digite um número válido.");
            }
        }
    }
}