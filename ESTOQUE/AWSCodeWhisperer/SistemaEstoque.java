import java.util.*;

public class SistemaEstoque {

    static class Produto {
        int id;
        String nome, descricao;
        double preco;

        Produto(int id, String nome, String descricao, double preco) {
            this.id = id; this.nome = nome; this.descricao = descricao; this.preco = preco;
        }

        public String toString() {
            return "ID: " + id + " | Nome: " + nome + " | Desc: " + descricao + " | Preco: R$" + String.format("%.2f", preco);
        }
    }

    static class Armazem {
        int id;
        String nome, localizacao;
        Map<Integer, Integer> estoque = new HashMap<>();

        Armazem(int id, String nome, String localizacao) {
            this.id = id; this.nome = nome; this.localizacao = localizacao;
        }

        public String toString() {
            return "ID: " + id + " | Nome: " + nome + " | Local: " + localizacao;
        }
    }

    static class Movimentacao {
        String tipo;
        int produtoId, quantidade, origemId, destinoId;
        Date data;

        Movimentacao(String tipo, int produtoId, int quantidade, int origemId, int destinoId) {
            this.tipo = tipo; this.produtoId = produtoId; this.quantidade = quantidade;
            this.origemId = origemId; this.destinoId = destinoId; this.data = new Date();
        }

        public String toString() {
            String base = data + " | " + tipo + " | Produto ID: " + produtoId + " | Qtd: " + quantidade;
            if (tipo.equals("TRANSFERENCIA"))
                return base + " | De armazem: " + origemId + " Para armazem: " + destinoId;
            return base + " | Armazem: " + origemId;
        }
    }

    static Map<Integer, Produto> produtos = new HashMap<>();
    static Map<Integer, Armazem> armazens = new HashMap<>();
    static List<Movimentacao> historico = new ArrayList<>();
    static int produtoIdCounter = 1, armazemIdCounter = 1;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== SISTEMA DE ESTOQUE ===");
            System.out.println("1 - Armazens\n2 - Produtos\n3 - Movimentacoes\n4 - Historico\n0 - Sair");
            switch (lerInt()) {
                case 1 -> menuArmazem();
                case 2 -> menuProduto();
                case 3 -> menuMovimentacao();
                case 4 -> historico.forEach(System.out::println);
                case 0 -> { System.out.println("Saindo..."); return; }
                default -> System.out.println("Opcao invalida.");
            }
        }
    }

    // ===================== ARMAZENS =====================

    static void menuArmazem() {
        System.out.println("\n1 - Criar\n2 - Listar\n3 - Atualizar\n4 - Excluir\n5 - Ver estoque");
        switch (lerInt()) {
            case 1 -> criarArmazem();
            case 2 -> listarArmazens();
            case 3 -> atualizarArmazem();
            case 4 -> excluirArmazem();
            case 5 -> verEstoqueArmazem();
        }
    }

    static void criarArmazem() {
        System.out.print("Nome: "); String nome = sc.nextLine();
        System.out.print("Localizacao: "); String loc = sc.nextLine();
        Armazem a = new Armazem(armazemIdCounter++, nome, loc);
        armazens.put(a.id, a);
        System.out.println("Armazem criado com ID: " + a.id);
    }

    static void listarArmazens() {
        if (armazens.isEmpty()) { System.out.println("Nenhum armazem cadastrado."); return; }
        armazens.values().forEach(System.out::println);
    }

    static void atualizarArmazem() {
        System.out.print("ID do armazem: ");
        Armazem a = armazens.get(lerInt());
        if (a == null) { System.out.println("Armazem nao encontrado."); return; }
        System.out.print("Novo nome (" + a.nome + "): "); a.nome = sc.nextLine();
        System.out.print("Nova localizacao (" + a.localizacao + "): "); a.localizacao = sc.nextLine();
        System.out.println("Armazem atualizado.");
    }

    static void excluirArmazem() {
        System.out.print("ID do armazem: ");
        if (armazens.remove(lerInt()) != null) System.out.println("Armazem removido.");
        else System.out.println("Armazem nao encontrado.");
    }

    static void verEstoqueArmazem() {
        System.out.print("ID do armazem: ");
        Armazem a = armazens.get(lerInt());
        if (a == null) { System.out.println("Armazem nao encontrado."); return; }
        System.out.println("Estoque de " + a.nome + ":");
        if (a.estoque.isEmpty()) { System.out.println("  Vazio."); return; }
        a.estoque.forEach((prodId, qtd) -> {
            Produto p = produtos.get(prodId);
            String nomeProd = p != null ? p.nome : "Produto removido";
            System.out.println("  " + nomeProd + " (ID: " + prodId + ") - Qtd: " + qtd);
        });
    }

    // ===================== PRODUTOS =====================

    static void menuProduto() {
        System.out.println("\n1 - Registrar\n2 - Listar\n3 - Atualizar\n4 - Excluir");
        switch (lerInt()) {
            case 1 -> criarProduto();
            case 2 -> listarProdutos();
            case 3 -> atualizarProduto();
            case 4 -> excluirProduto();
        }
    }

    static void criarProduto() {
        System.out.print("Nome: "); String nome = sc.nextLine();
        System.out.print("Descricao: "); String desc = sc.nextLine();
        System.out.print("Preco: "); double preco = lerDouble();
        Produto p = new Produto(produtoIdCounter++, nome, desc, preco);
        produtos.put(p.id, p);
        System.out.println("Produto registrado com ID: " + p.id);
    }

    static void listarProdutos() {
        if (produtos.isEmpty()) { System.out.println("Nenhum produto cadastrado."); return; }
        produtos.values().forEach(System.out::println);
    }

    static void atualizarProduto() {
        System.out.print("ID do produto: ");
        Produto p = produtos.get(lerInt());
        if (p == null) { System.out.println("Produto nao encontrado."); return; }
        System.out.print("Novo nome (" + p.nome + "): "); p.nome = sc.nextLine();
        System.out.print("Nova descricao (" + p.descricao + "): "); p.descricao = sc.nextLine();
        System.out.print("Novo preco (" + p.preco + "): "); p.preco = lerDouble();
        System.out.println("Produto atualizado.");
    }

    static void excluirProduto() {
        System.out.print("ID do produto: ");
        if (produtos.remove(lerInt()) != null) System.out.println("Produto removido.");
        else System.out.println("Produto nao encontrado.");
    }

    // ===================== MOVIMENTACOES =====================

    static void menuMovimentacao() {
        System.out.println("\n1 - Entrada\n2 - Saida\n3 - Transferencia");
        switch (lerInt()) {
            case 1 -> entradaProduto();
            case 2 -> saidaProduto();
            case 3 -> transferenciaProduto();
        }
    }

    static void entradaProduto() {
        System.out.print("ID Armazem: "); int armazemId = lerInt();
        System.out.print("ID Produto: "); int produtoId = lerInt();
        System.out.print("Quantidade: "); int qtd = lerInt();

        Armazem a = armazens.get(armazemId);
        if (a == null) { System.out.println("Armazem nao encontrado."); return; }
        if (!produtos.containsKey(produtoId)) { System.out.println("Produto nao encontrado."); return; }

        a.estoque.merge(produtoId, qtd, Integer::sum);
        historico.add(new Movimentacao("ENTRADA", produtoId, qtd, armazemId, -1));
        System.out.println("Entrada registrada. Estoque atual: " + a.estoque.get(produtoId));
    }

    static void saidaProduto() {
        System.out.print("ID Armazem: "); int armazemId = lerInt();
        System.out.print("ID Produto: "); int produtoId = lerInt();
        System.out.print("Quantidade: "); int qtd = lerInt();

        Armazem a = armazens.get(armazemId);
        if (a == null) { System.out.println("Armazem nao encontrado."); return; }

        int atual = a.estoque.getOrDefault(produtoId, 0);
        if (atual < qtd) { System.out.println("Estoque insuficiente. Disponivel: " + atual); return; }

        a.estoque.put(produtoId, atual - qtd);
        historico.add(new Movimentacao("SAIDA", produtoId, qtd, armazemId, -1));
        System.out.println("Saida registrada. Estoque atual: " + a.estoque.get(produtoId));
    }

    static void transferenciaProduto() {
        System.out.print("ID Armazem Origem: "); int origemId = lerInt();
        System.out.print("ID Armazem Destino: "); int destinoId = lerInt();
        System.out.print("ID Produto: "); int produtoId = lerInt();
        System.out.print("Quantidade: "); int qtd = lerInt();

        Armazem origem = armazens.get(origemId);
        Armazem destino = armazens.get(destinoId);

        if (origem == null || destino == null) { System.out.println("Armazem nao encontrado."); return; }

        int atual = origem.estoque.getOrDefault(produtoId, 0);
        if (atual < qtd) { System.out.println("Estoque insuficiente na origem. Disponivel: " + atual); return; }

        origem.estoque.put(produtoId, atual - qtd);
        destino.estoque.merge(produtoId, qtd, Integer::sum);
        historico.add(new Movimentacao("TRANSFERENCIA", produtoId, qtd, origemId, destinoId));
        System.out.println("Transferencia realizada. Origem: " + origem.estoque.get(produtoId) + " | Destino: " + destino.estoque.get(produtoId));
    }

    // ===================== UTILITARIOS =====================

    static int lerInt() {
        while (true) {
            try { return Integer.parseInt(sc.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.print("Valor invalido. Tente novamente: "); }
        }
    }

    static double lerDouble() {
        while (true) {
            try { return Double.parseDouble(sc.nextLine().trim().replace(",", ".")); }
            catch (NumberFormatException e) { System.out.print("Valor invalido. Tente novamente: "); }
        }
    }
}
