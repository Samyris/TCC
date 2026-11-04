import java.util.*;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static List<Armazem> armazens = new ArrayList<>();
    static List<Produto> produtos = new ArrayList<>();
    static List<Movimentacao> movimentacoes = new ArrayList<>();
    static int nextArmazemId = 1;
    static int nextProdutoId = 1;
    static int nextMovId = 1;

    // ─── Cores ANSI ──────────────────────────────────────────────────────────
    static final String RESET  = "\u001B[0m";
    static final String BOLD   = "\u001B[1m";
    static final String CYAN   = "\u001B[36m";
    static final String GREEN  = "\u001B[32m";
    static final String YELLOW = "\u001B[33m";
    static final String RED    = "\u001B[31m";
    static final String BLUE   = "\u001B[34m";
    static final String MAGENTA= "\u001B[35m";

    public static void main(String[] args) {
        carregarDadosExemplo();
        banner();
        int op;
        do {
            menuPrincipal();
            op = lerInt("Opcao");
            switch (op) {
                case 1  -> menuArmazens();
                case 2  -> menuProdutos();
                case 3  -> menuMovimentacoes();
                case 4  -> listarMovimentacoes();
                case 0  -> System.out.println(GREEN + "\nSistema encerrado. Ate logo!\n" + RESET);
                default -> erro("Opcao invalida.");
            }
        } while (op != 0);
    }

    // ═══════════════════════════════════════════════════════════════════════════
    //  MENUS
    // ═══════════════════════════════════════════════════════════════════════════

    static void menuPrincipal() {
        System.out.println(CYAN + BOLD);
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║     SISTEMA DE CONTROLE DE ESTOQUE   ║");
        System.out.println("╠══════════════════════════════════════╣");
        System.out.println("║  1. Gerenciar Armazens               ║");
        System.out.println("║  2. Gerenciar Produtos               ║");
        System.out.println("║  3. Movimentacoes de Estoque         ║");
        System.out.println("║  4. Historico de Movimentacoes       ║");
        System.out.println("║  0. Sair                             ║");
        System.out.println("╚══════════════════════════════════════╝" + RESET);
    }

    static void menuArmazens() {
        int op;
        do {
            System.out.println(BLUE + BOLD);
            System.out.println("┌─────────────────────────────┐");
            System.out.println("│       GESTAO DE ARMAZENS    │");
            System.out.println("├─────────────────────────────┤");
            System.out.println("│  1. Criar Armazem           │");
            System.out.println("│  2. Visualizar Armazens     │");
            System.out.println("│  3. Atualizar Armazem       │");
            System.out.println("│  4. Excluir Armazem         │");
            System.out.println("│  5. Ver Estoque do Armazem  │");
            System.out.println("│  0. Voltar                  │");
            System.out.println("└─────────────────────────────┘" + RESET);
            op = lerInt("Opcao");
            switch (op) {
                case 1 -> criarArmazem();
                case 2 -> listarArmazens();
                case 3 -> atualizarArmazem();
                case 4 -> excluirArmazem();
                case 5 -> verEstoqueArmazem();
                case 0 -> {}
                default -> erro("Opcao invalida.");
            }
        } while (op != 0);
    }

    static void menuProdutos() {
        int op;
        do {
            System.out.println(MAGENTA + BOLD);
            System.out.println("┌─────────────────────────────┐");
            System.out.println("│       GESTAO DE PRODUTOS    │");
            System.out.println("├─────────────────────────────┤");
            System.out.println("│  1. Registrar Produto       │");
            System.out.println("│  2. Listar Produtos         │");
            System.out.println("│  3. Atualizar Produto       │");
            System.out.println("│  4. Excluir Produto         │");
            System.out.println("│  0. Voltar                  │");
            System.out.println("└─────────────────────────────┘" + RESET);
            op = lerInt("Opcao");
            switch (op) {
                case 1 -> registrarProduto();
                case 2 -> listarProdutos();
                case 3 -> atualizarProduto();
                case 4 -> excluirProduto();
                case 0 -> {}
                default -> erro("Opcao invalida.");
            }
        } while (op != 0);
    }

    static void menuMovimentacoes() {
        int op;
        do {
            System.out.println(GREEN + BOLD);
            System.out.println("┌─────────────────────────────┐");
            System.out.println("│       MOVIMENTACOES         │");
            System.out.println("├─────────────────────────────┤");
            System.out.println("│  1. Entrada de Produto      │");
            System.out.println("│  2. Saida de Produto        │");
            System.out.println("│  3. Transferencia           │");
            System.out.println("│  0. Voltar                  │");
            System.out.println("└─────────────────────────────┘" + RESET);
            op = lerInt("Opcao");
            switch (op) {
                case 1 -> entradaProduto();
                case 2 -> saidaProduto();
                case 3 -> transferenciaProduto();
                case 0 -> {}
                default -> erro("Opcao invalida.");
            }
        } while (op != 0);
    }

    // ═══════════════════════════════════════════════════════════════════════════
    //  ARMAZENS
    // ═══════════════════════════════════════════════════════════════════════════

    static void criarArmazem() {
        titulo("CRIAR ARMAZEM");
        String nome = lerString("Nome do armazem");
        String local = lerString("Localizacao");
        Armazem a = new Armazem(nextArmazemId++, nome, local);
        armazens.add(a);
        sucesso("Armazem '" + nome + "' criado com ID " + a.getId() + ".");
    }

    static void listarArmazens() {
        titulo("ARMAZENS CADASTRADOS");
        if (armazens.isEmpty()) { info("Nenhum armazem cadastrado."); return; }
        for (Armazem a : armazens) System.out.println(a);
    }

    static void atualizarArmazem() {
        titulo("ATUALIZAR ARMAZEM");
        listarArmazens();
        if (armazens.isEmpty()) return;
        int id = lerInt("ID do armazem a atualizar");
        Armazem a = buscarArmazem(id);
        if (a == null) { erro("Armazem nao encontrado."); return; }
        System.out.println("Atual: " + a);
        String nome = lerString("Novo nome (enter para manter '" + a.getNome() + "')");
        String local = lerString("Nova localizacao (enter para manter '" + a.getLocalizacao() + "')");
        if (!nome.isBlank()) a.setNome(nome);
        if (!local.isBlank()) a.setLocalizacao(local);
        sucesso("Armazem atualizado com sucesso.");
    }

    static void excluirArmazem() {
        titulo("EXCLUIR ARMAZEM");
        listarArmazens();
        if (armazens.isEmpty()) return;
        int id = lerInt("ID do armazem a excluir");
        Armazem a = buscarArmazem(id);
        if (a == null) { erro("Armazem nao encontrado."); return; }
        if (!a.getItens().isEmpty()) {
            System.out.println(YELLOW + "ATENCAO: Este armazem possui " + a.getItens().size() + " tipo(s) de produto em estoque." + RESET);
        }
        String conf = lerString("Confirmar exclusao de '" + a.getNome() + "'? (s/n)");
        if (conf.equalsIgnoreCase("s")) {
            armazens.remove(a);
            sucesso("Armazem removido.");
        } else info("Operacao cancelada.");
    }

    static void verEstoqueArmazem() {
        titulo("ESTOQUE DO ARMAZEM");
        listarArmazens();
        if (armazens.isEmpty()) return;
        int id = lerInt("ID do armazem");
        Armazem a = buscarArmazem(id);
        if (a == null) { erro("Armazem nao encontrado."); return; }
        System.out.println(BOLD + "\nEstoque de: " + a.getNome() + " (" + a.getLocalizacao() + ")" + RESET);
        if (a.getItens().isEmpty()) { info("Nenhum produto em estoque."); return; }
        double total = 0;
        for (EstoqueItem item : a.getItens()) {
            System.out.println(item);
            total += item.getQuantidade() * item.getProduto().getPreco();
        }
        System.out.println(CYAN + "  ─────────────────────────────────────────────────────────────────────");
        System.out.printf("  Valor total em estoque: R$ %.2f%n" + RESET, total);
    }

    // ═══════════════════════════════════════════════════════════════════════════
    //  PRODUTOS
    // ═══════════════════════════════════════════════════════════════════════════

    static void registrarProduto() {
        titulo("REGISTRAR PRODUTO");
        String nome = lerString("Nome do produto");
        String desc = lerString("Descricao");
        double preco = lerDouble("Preco (R$)");
        Produto p = new Produto(nextProdutoId++, nome, desc, preco);
        produtos.add(p);
        sucesso("Produto '" + nome + "' registrado com ID " + p.getId() + ".");
    }

    static void listarProdutos() {
        titulo("PRODUTOS CADASTRADOS");
        if (produtos.isEmpty()) { info("Nenhum produto cadastrado."); return; }
        for (Produto p : produtos) System.out.println(p);
    }

    static void atualizarProduto() {
        titulo("ATUALIZAR PRODUTO");
        listarProdutos();
        if (produtos.isEmpty()) return;
        int id = lerInt("ID do produto a atualizar");
        Produto p = buscarProduto(id);
        if (p == null) { erro("Produto nao encontrado."); return; }
        System.out.println("Atual: " + p);
        String nome = lerString("Novo nome (enter para manter '" + p.getNome() + "')");
        String desc = lerString("Nova descricao (enter para manter)");
        String precoStr = lerString("Novo preco (enter para manter R$" + p.getPreco() + ")");
        if (!nome.isBlank()) p.setNome(nome);
        if (!desc.isBlank()) p.setDescricao(desc);
        if (!precoStr.isBlank()) {
            try { p.setPreco(Double.parseDouble(precoStr.replace(",", "."))); }
            catch (NumberFormatException e) { erro("Preco invalido, mantido o anterior."); }
        }
        sucesso("Produto atualizado com sucesso.");
    }

    static void excluirProduto() {
        titulo("EXCLUIR PRODUTO");
        listarProdutos();
        if (produtos.isEmpty()) return;
        int id = lerInt("ID do produto a excluir");
        Produto p = buscarProduto(id);
        if (p == null) { erro("Produto nao encontrado."); return; }
        // Verifica se produto está em algum armazém
        boolean emEstoque = armazens.stream().anyMatch(a -> a.buscarItem(id) != null);
        if (emEstoque) {
            System.out.println(YELLOW + "ATENCAO: Este produto existe em estoque em um ou mais armazens." + RESET);
        }
        String conf = lerString("Confirmar exclusao de '" + p.getNome() + "'? (s/n)");
        if (conf.equalsIgnoreCase("s")) {
            // Remove dos armazéns
            for (Armazem a : armazens) a.getItens().removeIf(i -> i.getProduto().getId() == id);
            produtos.remove(p);
            sucesso("Produto removido.");
        } else info("Operacao cancelada.");
    }

    // ═══════════════════════════════════════════════════════════════════════════
    //  MOVIMENTACOES
    // ═══════════════════════════════════════════════════════════════════════════

    static void entradaProduto() {
        titulo("ENTRADA DE PRODUTO");
        listarProdutos();
        if (produtos.isEmpty()) return;
        int prodId = lerInt("ID do produto");
        Produto p = buscarProduto(prodId);
        if (p == null) { erro("Produto nao encontrado."); return; }

        listarArmazens();
        if (armazens.isEmpty()) return;
        int armId = lerInt("ID do armazem de destino");
        Armazem a = buscarArmazem(armId);
        if (a == null) { erro("Armazem nao encontrado."); return; }

        int qtd = lerIntPositivo("Quantidade a entrar");
        a.adicionarOuAtualizarItem(p, qtd);
        movimentacoes.add(new Movimentacao(nextMovId++, Movimentacao.Tipo.ENTRADA, p, qtd, a));
        sucesso(qtd + " unidade(s) de '" + p.getNome() + "' registrada(s) em '" + a.getNome() + "'.");
    }

    static void saidaProduto() {
        titulo("SAIDA DE PRODUTO");
        listarArmazens();
        if (armazens.isEmpty()) return;
        int armId = lerInt("ID do armazem de origem");
        Armazem a = buscarArmazem(armId);
        if (a == null) { erro("Armazem nao encontrado."); return; }

        if (a.getItens().isEmpty()) { info("Nenhum produto neste armazem."); return; }
        System.out.println(BOLD + "Estoque atual de " + a.getNome() + ":" + RESET);
        for (EstoqueItem i : a.getItens()) System.out.println(i);

        int prodId = lerInt("ID do produto");
        Produto p = buscarProduto(prodId);
        if (p == null) { erro("Produto nao encontrado."); return; }

        EstoqueItem item = a.buscarItem(prodId);
        if (item == null) { erro("Produto nao encontrado neste armazem."); return; }

        int qtd = lerIntPositivo("Quantidade a sair (disponivel: " + item.getQuantidade() + ")");
        if (!a.removerQuantidade(prodId, qtd)) {
            erro("Quantidade insuficiente em estoque.");
            return;
        }
        movimentacoes.add(new Movimentacao(nextMovId++, Movimentacao.Tipo.SAIDA, p, qtd, a));
        sucesso(qtd + " unidade(s) de '" + p.getNome() + "' retirada(s) de '" + a.getNome() + "'.");
    }

    static void transferenciaProduto() {
        titulo("TRANSFERENCIA ENTRE ARMAZENS");
        listarArmazens();
        if (armazens.size() < 2) { erro("Sao necessarios pelo menos 2 armazens."); return; }

        int origemId = lerInt("ID do armazem de ORIGEM");
        Armazem origem = buscarArmazem(origemId);
        if (origem == null) { erro("Armazem de origem nao encontrado."); return; }

        int destinoId = lerInt("ID do armazem de DESTINO");
        if (origemId == destinoId) { erro("Origem e destino nao podem ser iguais."); return; }
        Armazem destino = buscarArmazem(destinoId);
        if (destino == null) { erro("Armazem de destino nao encontrado."); return; }

        if (origem.getItens().isEmpty()) { info("Nenhum produto na origem."); return; }
        System.out.println(BOLD + "Estoque de " + origem.getNome() + ":" + RESET);
        for (EstoqueItem i : origem.getItens()) System.out.println(i);

        int prodId = lerInt("ID do produto a transferir");
        Produto p = buscarProduto(prodId);
        if (p == null) { erro("Produto nao encontrado."); return; }

        EstoqueItem item = origem.buscarItem(prodId);
        if (item == null) { erro("Produto nao encontrado na origem."); return; }

        int qtd = lerIntPositivo("Quantidade a transferir (disponivel: " + item.getQuantidade() + ")");
        if (!origem.removerQuantidade(prodId, qtd)) {
            erro("Quantidade insuficiente na origem.");
            return;
        }
        destino.adicionarOuAtualizarItem(p, qtd);
        movimentacoes.add(new Movimentacao(nextMovId++, p, qtd, origem, destino));
        sucesso(qtd + " unidade(s) de '" + p.getNome() + "' transferida(s): " +
                origem.getNome() + " → " + destino.getNome());
    }

    static void listarMovimentacoes() {
        titulo("HISTORICO DE MOVIMENTACOES");
        if (movimentacoes.isEmpty()) { info("Nenhuma movimentacao registrada."); return; }
        System.out.println("Total: " + movimentacoes.size() + " movimentacao(oes)\n");
        for (Movimentacao m : movimentacoes) System.out.println(m);
    }

    // ═══════════════════════════════════════════════════════════════════════════
    //  UTILITARIOS
    // ═══════════════════════════════════════════════════════════════════════════

    static Armazem buscarArmazem(int id) {
        return armazens.stream().filter(a -> a.getId() == id).findFirst().orElse(null);
    }

    static Produto buscarProduto(int id) {
        return produtos.stream().filter(p -> p.getId() == id).findFirst().orElse(null);
    }

    static int lerInt(String label) {
        while (true) {
            System.out.print(YELLOW + "  >> " + label + ": " + RESET);
            try { return Integer.parseInt(sc.nextLine().trim()); }
            catch (NumberFormatException e) { erro("Digite um numero inteiro valido."); }
        }
    }

    static int lerIntPositivo(String label) {
        while (true) {
            int v = lerInt(label);
            if (v > 0) return v;
            erro("O valor deve ser maior que zero.");
        }
    }

    static double lerDouble(String label) {
        while (true) {
            System.out.print(YELLOW + "  >> " + label + ": " + RESET);
            try { return Double.parseDouble(sc.nextLine().trim().replace(",", ".")); }
            catch (NumberFormatException e) { erro("Digite um numero valido (ex: 12.50)."); }
        }
    }

    static String lerString(String label) {
        System.out.print(YELLOW + "  >> " + label + ": " + RESET);
        return sc.nextLine();
    }

    static void titulo(String txt) {
        System.out.println(CYAN + BOLD + "\n══ " + txt + " ══" + RESET);
    }

    static void sucesso(String msg) {
        System.out.println(GREEN + "  ✔ " + msg + RESET);
    }

    static void erro(String msg) {
        System.out.println(RED + "  ✘ ERRO: " + msg + RESET);
    }

    static void info(String msg) {
        System.out.println(YELLOW + "  ℹ " + msg + RESET);
    }

    static void banner() {
        System.out.println(CYAN + BOLD);
        System.out.println("╔══════════════════════════════════════════════════╗");
        System.out.println("║                                                  ║");
        System.out.println("║    ███████╗███████╗████████╗ ██████╗  ██████╗   ║");
        System.out.println("║    ██╔════╝██╔════╝╚══██╔══╝██╔═══██╗██╔════╝  ║");
        System.out.println("║    █████╗  ███████╗   ██║   ██║   ██║██║  ███╗ ║");
        System.out.println("║    ██╔══╝  ╚════██║   ██║   ██║   ██║██║   ██║ ║");
        System.out.println("║    ███████╗███████║   ██║   ╚██████╔╝╚██████╔╝ ║");
        System.out.println("║    ╚══════╝╚══════╝   ╚═╝    ╚═════╝  ╚═════╝  ║");
        System.out.println("║                                                  ║");
        System.out.println("║         SISTEMA DE CONTROLE DE ESTOQUE           ║");
        System.out.println("║              com Multiplos Armazens              ║");
        System.out.println("╚══════════════════════════════════════════════════╝");
        System.out.println(RESET);
    }

    // ═══════════════════════════════════════════════════════════════════════════
    //  DADOS DE EXEMPLO
    // ═══════════════════════════════════════════════════════════════════════════

    static void carregarDadosExemplo() {
        // Armazéns
        Armazem a1 = new Armazem(nextArmazemId++, "Armazem Central", "Sao Paulo - SP");
        Armazem a2 = new Armazem(nextArmazemId++, "Armazem Norte",   "Manaus - AM");
        Armazem a3 = new Armazem(nextArmazemId++, "Armazem Sul",     "Porto Alegre - RS");
        armazens.addAll(List.of(a1, a2, a3));

        // Produtos
        Produto p1 = new Produto(nextProdutoId++, "Notebook Dell",     "15\" 16GB RAM 512SSD",  4500.00);
        Produto p2 = new Produto(nextProdutoId++, "Mouse Logitech",    "Sem fio ergonomico",      189.90);
        Produto p3 = new Produto(nextProdutoId++, "Teclado Mecanico",  "Switch Blue RGB",         349.90);
        Produto p4 = new Produto(nextProdutoId++, "Monitor LG 24\"",   "Full HD IPS 75Hz",        899.00);
        Produto p5 = new Produto(nextProdutoId++, "Headset Gamer",     "7.1 Surround USB",        259.90);
        produtos.addAll(List.of(p1, p2, p3, p4, p5));

        // Estoque inicial
        a1.adicionarOuAtualizarItem(p1, 20);
        a1.adicionarOuAtualizarItem(p2, 50);
        a1.adicionarOuAtualizarItem(p3, 30);
        a2.adicionarOuAtualizarItem(p2, 25);
        a2.adicionarOuAtualizarItem(p4, 15);
        a3.adicionarOuAtualizarItem(p3, 10);
        a3.adicionarOuAtualizarItem(p5, 40);

        // Movimentações iniciais
        movimentacoes.add(new Movimentacao(nextMovId++, Movimentacao.Tipo.ENTRADA, p1, 20, a1));
        movimentacoes.add(new Movimentacao(nextMovId++, Movimentacao.Tipo.ENTRADA, p2, 75, a1));
        movimentacoes.add(new Movimentacao(nextMovId++, p2, 25, a1, a2));
        movimentacoes.add(new Movimentacao(nextMovId++, Movimentacao.Tipo.ENTRADA, p4, 15, a2));
        movimentacoes.add(new Movimentacao(nextMovId++, Movimentacao.Tipo.ENTRADA, p3, 40, a1));
        movimentacoes.add(new Movimentacao(nextMovId++, p3, 10, a1, a3));
        movimentacoes.add(new Movimentacao(nextMovId++, Movimentacao.Tipo.ENTRADA, p5, 40, a3));
    }
}
