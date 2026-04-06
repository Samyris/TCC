import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SistemaEstoque {
    private static List<Armazem> listaArmazens = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao;
        do {
            System.out.println("\n--- GESTÃO DE ESTOQUE MULTI-ARMAZÉM ---");
            System.out.println("1. Criar Armazém          2. Listar Armazéns");
            System.out.println("3. Atualizar Armazém      4. Excluir Armazém");
            System.out.println("5. Registrar Produto      6. Atualizar Produto");
            System.out.println("7. Excluir Produto        8. Entrada de Estoque");
            System.out.println("9. Saída de Estoque       10. Transferência");
            System.out.println("0. Sair");
            System.out.print("Escolha: ");
            opcao = scanner.nextInt();
            scanner.nextLine(); // Limpar buffer

            switch (opcao) {
                case 1 -> criarArmazem();
                case 2 -> listarArmazens();
                case 3 -> atualizarArmazem();
                case 4 -> excluirArmazem();
                case 5 -> registrarProduto();
                case 8 -> movimentarEstoque(true);
                case 9 -> movimentarEstoque(false);
                case 10 -> transferenciaEntreArmazens();
            }
        } while (opcao != 0);
    }

    // --- MÉTODOS DE ARMAZÉM ---

    private static void criarArmazem() {
        System.out.print("Nome do Armazém: ");
        String nome = scanner.nextLine();
        System.out.print("Localização: ");
        String loc = scanner.nextLine();
        listaArmazens.add(new Armazem(nome, loc));
        System.out.println("Armazém criado com sucesso!");
    }

    private static void listarArmazens() {
        if (listaArmazens.isEmpty()) System.out.println("Nenhum armazém cadastrado.");
        for (int i = 0; i < listaArmazens.size(); i++) {
            System.out.println(i + " - " + listaArmazens.get(i));
            for (Produto p : listaArmazens.get(i).getProdutos()) {
                System.out.println("   > " + p);
            }
        }
    }

    private static void atualizarArmazem() {
        Armazem a = selecionarArmazem();
        if (a != null) {
            System.out.print("Novo Nome: ");
            a.setNome(scanner.nextLine());
            System.out.print("Nova Localização: ");
            a.setLocalizacao(scanner.nextLine());
        }
    }

    private static void excluirArmazem() {
        System.out.print("Índice do armazém para excluir: ");
        int idx = scanner.nextInt();
        if (idx >= 0 && idx < listaArmazens.size()) {
            listaArmazens.remove(idx);
            System.out.println("Armazém removido.");
        }
    }

    // --- MÉTODOS DE PRODUTO ---

    private static void registrarProduto() {
        Armazem a = selecionarArmazem();
        if (a != null) {
            System.out.print("Nome do Produto: ");
            String nome = scanner.nextLine();
            System.out.print("Descrição: ");
            String desc = scanner.nextLine();
            System.out.print("Preço: ");
            double preco = scanner.nextDouble();
            System.out.print("Quantidade Inicial: ");
            int qtd = scanner.nextInt();
            
            a.getProdutos().add(new Produto(nome, desc, preco, qtd));
            System.out.println("Produto registrado no armazém " + a.getNome());
        }
    }

    private static void movimentarEstoque(boolean isEntrada) {
        Armazem a = selecionarArmazem();
        if (a != null && !a.getProdutos().isEmpty()) {
            Produto p = selecionarProduto(a);
            System.out.print("Quantidade: ");
            int qtd = scanner.nextInt();
            if (isEntrada) {
                p.setQuantidade(p.getQuantidade() + qtd);
            } else {
                if (p.getQuantidade() >= qtd) p.setQuantidade(p.getQuantidade() - qtd);
                else System.out.println("Estoque insuficiente!");
            }
        }
    }

    private static void transferenciaEntreArmazens() {
        System.out.println("--- Origem ---");
        Armazem origem = selecionarArmazem();
        System.out.println("--- Destino ---");
        Armazem destino = selecionarArmazem();

        if (origem != null && destino != null && origem != destino) {
            Produto pOrigem = selecionarProduto(origem);
            System.out.print("Quantidade para transferir: ");
            int qtd = scanner.nextInt();

            if (pOrigem.getQuantidade() >= qtd) {
                pOrigem.setQuantidade(pOrigem.getQuantidade() - qtd);
                
                // Verifica se o produto já existe no destino ou cria novo
                Produto pDestino = buscarProdutoPorNome(destino, pOrigem.getNome());
                if (pDestino != null) {
                    pDestino.setQuantidade(pDestino.getQuantidade() + qtd);
                } else {
                    destino.getProdutos().add(new Produto(pOrigem.getNome(), "Transferido", 0, qtd));
                }
                System.out.println("Transferência concluída!");
            } else {
                System.out.println("Saldo insuficiente na origem.");
            }
        }
    }

    // --- UTILITÁRIOS ---

    private static Armazem selecionarArmazem() {
        listarArmazens();
        if (listaArmazens.isEmpty()) return null;
        System.out.print("Selecione o índice do armazém: ");
        int idx = scanner.nextInt();
        scanner.nextLine();
        return (idx >= 0 && idx < listaArmazens.size()) ? listaArmazens.get(idx) : null;
    }

    private static Produto selecionarProduto(Armazem a) {
        for (int i = 0; i < a.getProdutos().size(); i++) {
            System.out.println(i + " - " + a.getProdutos().get(i));
        }
        System.out.print("Selecione o índice do produto: ");
        int idx = scanner.nextInt();
        scanner.nextLine();
        return a.getProdutos().get(idx);
    }

    private static Produto buscarProdutoPorNome(Armazem a, String nome) {
        return a.getProdutos().stream()
                .filter(p -> p.getNome().equalsIgnoreCase(nome))
                .findFirst().orElse(null);
    }
}