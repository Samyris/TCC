
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class SistemaEstoque {

    // ===================== CLASSES =====================

    static class Produto {
        int id;
        String nome;
        String descricao;
        double preco;

        public Produto(int id, String nome, String descricao, double preco) {
            this.id = id;
            this.nome = nome;
            this.descricao = descricao;
            this.preco = preco;
        }

        @Override
        public String toString() {
            return "ID: " + id + " | Nome: " + nome + " | Preço: " + preco;
        }
    }

    static class Armazem {
        int id;
        String nome;
        String localizacao;
        Map<Integer, Integer> estoque = new HashMap<>();

        public Armazem(int id, String nome, String localizacao) {
            this.id = id;
            this.nome = nome;
            this.localizacao = localizacao;
        }

        @Override
        public String toString() {
            return "ID: " + id + " | Nome: " + nome + " | Local: " + localizacao;
        }
    }

    static class Movimentacao {
        String tipo;
        int produtoId;
        int quantidade;
        Date data;

        public Movimentacao(String tipo, int produtoId, int quantidade) {
            this.tipo = tipo;
            this.produtoId = produtoId;
            this.quantidade = quantidade;
            this.data = new Date();
        }
    }

    // ===================== DADOS =====================

    static Map<Integer, Produto> produtos = new HashMap<>();
    static Map<Integer, Armazem> armazens = new HashMap<>();
    static List<Movimentacao> historico = new ArrayList<>();

    static int produtoIdCounter = 1;
    static int armazemIdCounter = 1;

    static Scanner scanner = new Scanner(System.in);

    // ===================== MENU =====================

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== SISTEMA DE ESTOQUE ===");
            System.out.println("1 - Gerenciar Armazéns");
            System.out.println("2 - Gerenciar Produtos");
            System.out.println("3 - Movimentações");
            System.out.println("0 - Sair");

            int opcao = scanner.nextInt();

            switch (opcao) {
                case 1 -> menuArmazem();
                case 2 -> menuProduto();
                case 3 -> menuMovimentacao();
                case 0 -> System.exit(0);
            }
        }
    }

    // ===================== ARMAZÉNS =====================

    static void menuArmazem() {
        System.out.println("\n1 - Criar");
        System.out.println("2 - Listar");
        System.out.println("3 - Atualizar");
        System.out.println("4 - Excluir");

        int op = scanner.nextInt();
        scanner.nextLine();

        switch (op) {
            case 1 -> criarArmazem();
            case 2 -> listarArmazens();
            case 3 -> atualizarArmazem();
            case 4 -> excluirArmazem();
        }
    }

    static void criarArmazem() {
        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.print("Localização: ");
        String loc = scanner.nextLine();

        Armazem a = new Armazem(armazemIdCounter++, nome, loc);
        armazens.put(a.id, a);

        System.out.println("Armazém criado!");
    }

    static void listarArmazens() {
        armazens.values().forEach(System.out::println);
    }

    static void atualizarArmazem() {
        System.out.print("ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Armazem a = armazens.get(id);
        if (a != null) {
            System.out.print("Novo nome: ");
            a.nome = scanner.nextLine();

            System.out.print("Nova localização: ");
            a.localizacao = scanner.nextLine();

            System.out.println("Atualizado!");
        }
    }

    static void excluirArmazem() {
        System.out.print("ID: ");
        int id = scanner.nextInt();
        armazens.remove(id);
        System.out.println("Removido!");
    }

    // ===================== PRODUTOS =====================

    static void menuProduto() {
        System.out.println("\n1 - Criar");
        System.out.println("2 - Listar");
        System.out.println("3 - Atualizar");
        System.out.println("4 - Excluir");

        int op = scanner.nextInt();
        scanner.nextLine();

        switch (op) {
            case 1 -> criarProduto();
            case 2 -> listarProdutos();
            case 3 -> atualizarProduto();
            case 4 -> excluirProduto();
        }
    }

    static void criarProduto() {
        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.print("Descrição: ");
        String desc = scanner.nextLine();

        System.out.print("Preço: ");
        double preco = scanner.nextDouble();

        Produto p = new Produto(produtoIdCounter++, nome, desc, preco);
        produtos.put(p.id, p);

        System.out.println("Produto criado!");
    }

    static void listarProdutos() {
        produtos.values().forEach(System.out::println);
    }

    static void atualizarProduto() {
        System.out.print("ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Produto p = produtos.get(id);
        if (p != null) {
            System.out.print("Novo nome: ");
            p.nome = scanner.nextLine();

            System.out.print("Nova descrição: ");
            p.descricao = scanner.nextLine();

            System.out.print("Novo preço: ");
            p.preco = scanner.nextDouble();

            System.out.println("Atualizado!");
        }
    }

    static void excluirProduto() {
        System.out.print("ID: ");
        int id = scanner.nextInt();
        produtos.remove(id);
        System.out.println("Removido!");
    }

    // ===================== MOVIMENTAÇÕES =====================

    static void menuMovimentacao() {
        System.out.println("\n1 - Entrada");
        System.out.println("2 - Saída");
        System.out.println("3 - Transferência");

        int op = scanner.nextInt();

        switch (op) {
            case 1 -> entradaProduto();
            case 2 -> saidaProduto();
            case 3 -> transferenciaProduto();
        }
    }

    static void entradaProduto() {
        System.out.print("ID Armazém: ");
        int armazemId = scanner.nextInt();

        System.out.print("ID Produto: ");
        int produtoId = scanner.nextInt();

        System.out.print("Quantidade: ");
        int qtd = scanner.nextInt();

        Armazem a = armazens.get(armazemId);
        if (a != null) {
            a.estoque.put(produtoId,
                    a.estoque.getOrDefault(produtoId, 0) + qtd);

            historico.add(new Movimentacao("ENTRADA", produtoId, qtd));
            System.out.println("Entrada registrada!");
        }
    }

    static void saidaProduto() {
        System.out.print("ID Armazém: ");
        int armazemId = scanner.nextInt();

        System.out.print("ID Produto: ");
        int produtoId = scanner.nextInt();

        System.out.print("Quantidade: ");
        int qtd = scanner.nextInt();

        Armazem a = armazens.get(armazemId);
        if (a != null && a.estoque.getOrDefault(produtoId, 0) >= qtd) {
            a.estoque.put(produtoId,
                    a.estoque.get(produtoId) - qtd);

            historico.add(new Movimentacao("SAIDA", produtoId, qtd));
            System.out.println("Saída registrada!");
        } else {
            System.out.println("Estoque insuficiente!");
        }
    }

    static void transferenciaProduto() {
        System.out.print("Armazém Origem: ");
        int origemId = scanner.nextInt();

        System.out.print("Armazém Destino: ");
        int destinoId = scanner.nextInt();

        System.out.print("ID Produto: ");
        int produtoId = scanner.nextInt();

        System.out.print("Quantidade: ");
        int qtd = scanner.nextInt();

        Armazem origem = armazens.get(origemId);
        Armazem destino = armazens.get(destinoId);

        if (origem != null && destino != null &&
                origem.estoque.getOrDefault(produtoId, 0) >= qtd) {

            origem.estoque.put(produtoId,
                    origem.estoque.get(produtoId) - qtd);

            destino.estoque.put(produtoId,
                    destino.estoque.getOrDefault(produtoId, 0) + qtd);

            historico.add(new Movimentacao("TRANSFERENCIA", produtoId, qtd));

            System.out.println("Transferência realizada!");
        } else {
            System.out.println("Erro na transferência!");
        }
    }
} 