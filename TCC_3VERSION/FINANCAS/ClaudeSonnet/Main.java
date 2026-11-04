import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    private static final GerenciadorFinancas gf = new GerenciadorFinancas();
    private static final Relatorio relatorio = new Relatorio(gf);
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        carregarDadosExemplo();
        System.out.println();
        System.out.println(Utils.BOLD + Utils.CYAN +
            "╔══════════════════════════════════════════════╗\n" +
            "║        SISTEMA DE FINANÇAS PESSOAIS          ║\n" +
            "║              Versão 1.0                      ║\n" +
            "╚══════════════════════════════════════════════╝" + Utils.RESET);

        int opcao;
        do {
            exibirMenuPrincipal();
            opcao = Utils.lerOpcao("  Sua opção:", 0, 9);
            switch (opcao) {
                case 1 -> menuReceitas();
                case 2 -> menuDespesas();
                case 3 -> { relatorio.exibirSaldoAtual(); Utils.pausar(); }
                case 4 -> { relatorio.exibirDespesasPorCategoria(); Utils.pausar(); }
                case 5 -> { relatorio.exibirReceitasPorCategoria(); Utils.pausar(); }
                case 6 -> menuRelatorios();
                case 7 -> { relatorio.exibirTodasReceitas(); Utils.pausar(); }
                case 8 -> { relatorio.exibirTodasDespesas(); Utils.pausar(); }
                case 9 -> menuAjuda();
                case 0 -> System.out.println(Utils.CYAN + "\n  Até logo! Boas finanças! 💰" + Utils.RESET);
            }
        } while (opcao != 0);
    }

    private static void exibirMenuPrincipal() {
        System.out.println();
        Utils.linha('═', 50);
        System.out.println(Utils.BOLD + Utils.CYAN + "  MENU PRINCIPAL" + Utils.RESET);
        Utils.linha('─', 50);
        System.out.println("  " + Utils.GREEN  + "1." + Utils.RESET + " Gerenciar Receitas");
        System.out.println("  " + Utils.RED    + "2." + Utils.RESET + " Gerenciar Despesas");
        Utils.linha('─', 50);
        System.out.println("  " + Utils.YELLOW + "3." + Utils.RESET + " Ver Saldo Atual");
        System.out.println("  " + Utils.YELLOW + "4." + Utils.RESET + " Despesas por Categoria");
        System.out.println("  " + Utils.YELLOW + "5." + Utils.RESET + " Receitas por Categoria");
        System.out.println("  " + Utils.YELLOW + "6." + Utils.RESET + " Gerar Relatório Financeiro");
        System.out.println("  " + Utils.YELLOW + "7." + Utils.RESET + " Listar Todas as Receitas");
        System.out.println("  " + Utils.YELLOW + "8." + Utils.RESET + " Listar Todas as Despesas");
        Utils.linha('─', 50);
        System.out.println("  " + Utils.CYAN   + "9." + Utils.RESET + " Ajuda / Sobre");
        System.out.println("  " + Utils.MAGENTA + "0." + Utils.RESET + " Sair");
        Utils.linha('═', 50);
    }

    // ─── MENU RECEITAS ────────────────────────────────────────────────────────

    private static void menuReceitas() {
        int op;
        do {
            Utils.cabecalho("GERENCIAR RECEITAS");
            System.out.println("  " + Utils.GREEN + "1." + Utils.RESET + " Registrar Nova Receita");
            System.out.println("  " + Utils.YELLOW + "2." + Utils.RESET + " Atualizar Receita");
            System.out.println("  " + Utils.RED    + "3." + Utils.RESET + " Excluir Receita");
            System.out.println("  " + Utils.CYAN   + "4." + Utils.RESET + " Listar Receitas por Categoria");
            System.out.println("  " + Utils.MAGENTA + "0." + Utils.RESET + " Voltar");
            op = Utils.lerOpcao("  Opção:", 0, 4);
            switch (op) {
                case 1 -> registrarReceita();
                case 2 -> atualizarReceita();
                case 3 -> excluirReceita();
                case 4 -> listarReceitasPorCategoria();
            }
        } while (op != 0);
    }

    private static void registrarReceita() {
        Utils.cabecalho("NOVA RECEITA");
        double valor    = Utils.lerDouble("  Valor (R$):");
        LocalDate data  = Utils.lerData("  Data (dd/MM/yyyy) [ENTER = hoje]:");
        Categoria cat   = Utils.selecionarCategoria(true);
        String desc     = Utils.lerString("  Descrição:");

        Receita r = gf.adicionarReceita(valor, data, cat, desc);
        System.out.println();
        Utils.sucesso("Receita registrada! ID: " + Utils.BOLD + r.getId() + Utils.RESET);
        System.out.println("  " + r.toResumo());
        Utils.pausar();
    }

    private static void atualizarReceita() {
        Utils.cabecalho("ATUALIZAR RECEITA");
        relatorio.exibirTodasReceitas();
        System.out.println();
        String id = Utils.lerString("  ID da receita a atualizar (0 = cancelar):").toUpperCase();
        if (id.equals("0")) return;

        Receita r = gf.buscarReceitaPorId(id);
        if (r == null) { Utils.erro("Receita não encontrada."); Utils.pausar(); return; }

        System.out.println("  Registro atual: " + r.toResumo());
        System.out.println("  (ENTER = manter valor atual)");

        String sValor = Utils.lerString("  Novo valor [" + Utils.formatarMoeda(r.getValor()) + "]:");
        Double novoValor = sValor.isBlank() ? null : Double.parseDouble(sValor.replace(",", "."));

        String sData = Utils.lerString("  Nova data [" + r.getData().format(Transacao.FORMATTER) + "]:");
        LocalDate novaData = sData.isBlank() ? null : LocalDate.parse(sData, Transacao.FORMATTER);

        System.out.println("  Alterar categoria? (S/N)");
        String scat = Utils.lerString("  >");
        Categoria novaCat = scat.equalsIgnoreCase("S") ? Utils.selecionarCategoria(true) : null;

        String novaDesc = Utils.lerString("  Nova descrição [" + r.getDescricao() + "]:");

        if (gf.atualizarReceita(id, novoValor, novaData, novaCat, novaDesc.isBlank() ? null : novaDesc)) {
            Utils.sucesso("Receita atualizada com sucesso!");
        } else {
            Utils.erro("Erro ao atualizar.");
        }
        Utils.pausar();
    }

    private static void excluirReceita() {
        Utils.cabecalho("EXCLUIR RECEITA");
        relatorio.exibirTodasReceitas();
        System.out.println();
        String id = Utils.lerString("  ID da receita a excluir (0 = cancelar):").toUpperCase();
        if (id.equals("0")) return;

        Receita r = gf.buscarReceitaPorId(id);
        if (r == null) { Utils.erro("Receita não encontrada."); Utils.pausar(); return; }

        System.out.println("  Confirmar exclusão de: " + r.toResumo());
        String conf = Utils.lerString("  Tem certeza? (S/N):");
        if (conf.equalsIgnoreCase("S")) {
            gf.excluirReceita(id);
            Utils.sucesso("Receita excluída com sucesso.");
        } else {
            Utils.aviso("Exclusão cancelada.");
        }
        Utils.pausar();
    }

    private static void listarReceitasPorCategoria() {
        Utils.cabecalho("RECEITAS POR CATEGORIA");
        Categoria cat = Utils.selecionarCategoria(true);
        var lista = gf.getReceitasPorCategoria(cat);
        System.out.println();
        System.out.println(Utils.BOLD + "  Categoria: " + cat.getDescricao() + Utils.RESET);
        Utils.linha('─', 60);
        if (lista.isEmpty()) {
            Utils.info("Nenhuma receita nesta categoria.");
        } else {
            lista.forEach(r -> System.out.println("  " + r.toResumo()));
            double total = lista.stream().mapToDouble(Transacao::getValor).sum();
            Utils.linha('─', 60);
            System.out.printf("  Total: %s (%d registros)%n",
                Utils.GREEN + Utils.formatarMoeda(total) + Utils.RESET, lista.size());
        }
        Utils.pausar();
    }

    // ─── MENU DESPESAS ────────────────────────────────────────────────────────

    private static void menuDespesas() {
        int op;
        do {
            Utils.cabecalho("GERENCIAR DESPESAS");
            System.out.println("  " + Utils.GREEN  + "1." + Utils.RESET + " Registrar Nova Despesa");
            System.out.println("  " + Utils.YELLOW + "2." + Utils.RESET + " Atualizar Despesa");
            System.out.println("  " + Utils.RED    + "3." + Utils.RESET + " Excluir Despesa");
            System.out.println("  " + Utils.CYAN   + "4." + Utils.RESET + " Listar Despesas por Categoria");
            System.out.println("  " + Utils.MAGENTA + "0." + Utils.RESET + " Voltar");
            op = Utils.lerOpcao("  Opção:", 0, 4);
            switch (op) {
                case 1 -> registrarDespesa();
                case 2 -> atualizarDespesa();
                case 3 -> excluirDespesa();
                case 4 -> listarDespesasPorCategoria();
            }
        } while (op != 0);
    }

    private static void registrarDespesa() {
        Utils.cabecalho("NOVA DESPESA");
        double valor   = Utils.lerDouble("  Valor (R$):");
        LocalDate data = Utils.lerData("  Data (dd/MM/yyyy) [ENTER = hoje]:");
        Categoria cat  = Utils.selecionarCategoria(false);
        String desc    = Utils.lerString("  Descrição:");

        Despesa d = gf.adicionarDespesa(valor, data, cat, desc);
        System.out.println();
        Utils.sucesso("Despesa registrada! ID: " + Utils.BOLD + d.getId() + Utils.RESET);
        System.out.println("  " + d.toResumo());
        Utils.pausar();
    }

    private static void atualizarDespesa() {
        Utils.cabecalho("ATUALIZAR DESPESA");
        relatorio.exibirTodasDespesas();
        System.out.println();
        String id = Utils.lerString("  ID da despesa a atualizar (0 = cancelar):").toUpperCase();
        if (id.equals("0")) return;

        Despesa d = gf.buscarDespesaPorId(id);
        if (d == null) { Utils.erro("Despesa não encontrada."); Utils.pausar(); return; }

        System.out.println("  Registro atual: " + d.toResumo());
        System.out.println("  (ENTER = manter valor atual)");

        String sValor = Utils.lerString("  Novo valor [" + Utils.formatarMoeda(d.getValor()) + "]:");
        Double novoValor = sValor.isBlank() ? null : Double.parseDouble(sValor.replace(",", "."));

        String sData = Utils.lerString("  Nova data [" + d.getData().format(Transacao.FORMATTER) + "]:");
        LocalDate novaData = sData.isBlank() ? null : LocalDate.parse(sData, Transacao.FORMATTER);

        System.out.println("  Alterar categoria? (S/N)");
        String scat = Utils.lerString("  >");
        Categoria novaCat = scat.equalsIgnoreCase("S") ? Utils.selecionarCategoria(false) : null;

        String novaDesc = Utils.lerString("  Nova descrição [" + d.getDescricao() + "]:");

        if (gf.atualizarDespesa(id, novoValor, novaData, novaCat, novaDesc.isBlank() ? null : novaDesc)) {
            Utils.sucesso("Despesa atualizada com sucesso!");
        } else {
            Utils.erro("Erro ao atualizar.");
        }
        Utils.pausar();
    }

    private static void excluirDespesa() {
        Utils.cabecalho("EXCLUIR DESPESA");
        relatorio.exibirTodasDespesas();
        System.out.println();
        String id = Utils.lerString("  ID da despesa a excluir (0 = cancelar):").toUpperCase();
        if (id.equals("0")) return;

        Despesa d = gf.buscarDespesaPorId(id);
        if (d == null) { Utils.erro("Despesa não encontrada."); Utils.pausar(); return; }

        System.out.println("  Confirmar exclusão de: " + d.toResumo());
        String conf = Utils.lerString("  Tem certeza? (S/N):");
        if (conf.equalsIgnoreCase("S")) {
            gf.excluirDespesa(id);
            Utils.sucesso("Despesa excluída com sucesso.");
        } else {
            Utils.aviso("Exclusão cancelada.");
        }
        Utils.pausar();
    }

    private static void listarDespesasPorCategoria() {
        Utils.cabecalho("DESPESAS POR CATEGORIA");
        Categoria cat = Utils.selecionarCategoria(false);
        var lista = gf.getDespesasPorCategoria(cat);
        System.out.println();
        System.out.println(Utils.BOLD + "  Categoria: " + cat.getDescricao() + Utils.RESET);
        Utils.linha('─', 60);
        if (lista.isEmpty()) {
            Utils.info("Nenhuma despesa nesta categoria.");
        } else {
            lista.forEach(d -> System.out.println("  " + d.toResumo()));
            double total = lista.stream().mapToDouble(Transacao::getValor).sum();
            Utils.linha('─', 60);
            System.out.printf("  Total: %s (%d registros)%n",
                Utils.RED + Utils.formatarMoeda(total) + Utils.RESET, lista.size());
        }
        Utils.pausar();
    }

    // ─── RELATÓRIOS ───────────────────────────────────────────────────────────

    private static void menuRelatorios() {
        Utils.cabecalho("GERAR RELATÓRIO FINANCEIRO");
        System.out.println("  " + Utils.CYAN + "1." + Utils.RESET + " Mês atual");
        System.out.println("  " + Utils.CYAN + "2." + Utils.RESET + " Período personalizado");
        System.out.println("  " + Utils.CYAN + "3." + Utils.RESET + " Tudo (desde o início)");
        System.out.println("  " + Utils.MAGENTA + "0." + Utils.RESET + " Cancelar");

        int op = Utils.lerOpcao("  Opção:", 0, 3);
        LocalDate inicio, fim;
        switch (op) {
            case 1 -> {
                inicio = LocalDate.now().withDayOfMonth(1);
                fim    = LocalDate.now().withDayOfMonth(LocalDate.now().lengthOfMonth());
                relatorio.exibirRelatorioCompleto(inicio, fim);
                Utils.pausar();
            }
            case 2 -> {
                inicio = Utils.lerData("  Data de início (dd/MM/yyyy):");
                fim    = Utils.lerData("  Data de fim    (dd/MM/yyyy):");
                if (fim.isBefore(inicio)) {
                    Utils.erro("Data fim não pode ser anterior à data início.");
                } else {
                    relatorio.exibirRelatorioCompleto(inicio, fim);
                }
                Utils.pausar();
            }
            case 3 -> {
                inicio = LocalDate.of(2000, 1, 1);
                fim    = LocalDate.of(2099, 12, 31);
                relatorio.exibirRelatorioCompleto(inicio, fim);
                Utils.pausar();
            }
        }
    }

    // ─── AJUDA ────────────────────────────────────────────────────────────────

    private static void menuAjuda() {
        Utils.cabecalho("AJUDA / SOBRE");
        System.out.println("  " + Utils.BOLD + "Sistema de Finanças Pessoais v1.0" + Utils.RESET);
        System.out.println();
        System.out.println("  Este sistema permite que você gerencie suas finanças");
        System.out.println("  de forma simples e organizada.");
        System.out.println();
        System.out.println(Utils.BOLD + "  FUNCIONALIDADES:" + Utils.RESET);
        System.out.println("  • Registre receitas com valor, data, categoria e descrição");
        System.out.println("  • Registre despesas com valor, data, categoria e descrição");
        System.out.println("  • Atualize ou exclua qualquer transação usando seu ID");
        System.out.println("  • Visualize o saldo atual em tempo real");
        System.out.println("  • Filtre transações por categoria");
        System.out.println("  • Gere relatórios por período com análises detalhadas");
        System.out.println();
        System.out.println(Utils.BOLD + "  DICAS:" + Utils.RESET);
        System.out.println("  • Cada transação recebe um ID único de 8 caracteres");
        System.out.println("  • Pressione ENTER sem digitar para usar o valor padrão");
        System.out.println("  • Use vírgula ou ponto para separar centavos (ex: 1500,50)");
        System.out.println();
        System.out.println(Utils.BOLD + "  CATEGORIAS DE RECEITA:" + Utils.RESET);
        System.out.println("  Salário • Freelance • Investimento • Bônus •");
        System.out.println("  Aluguel Recebido • Outros");
        System.out.println();
        System.out.println(Utils.BOLD + "  CATEGORIAS DE DESPESA:" + Utils.RESET);
        System.out.println("  Alimentação • Transporte • Moradia • Saúde •");
        System.out.println("  Educação • Lazer • Vestuário • Contas • Outros");
        Utils.pausar();
    }

    // ─── DADOS DE EXEMPLO ─────────────────────────────────────────────────────

    private static void carregarDadosExemplo() {
        LocalDate hoje = LocalDate.now();
        LocalDate mes  = hoje.withDayOfMonth(1);

        // Receitas
        gf.adicionarReceita(5500.00, mes,               Categoria.SALARIO,          "Salário mensal");
        gf.adicionarReceita(800.00,  mes.plusDays(5),   Categoria.FREELANCE,        "Projeto web - cliente A");
        gf.adicionarReceita(320.50,  mes.plusDays(10),  Categoria.INVESTIMENTO,     "Dividendos FII");
        gf.adicionarReceita(200.00,  mes.plusDays(12),  Categoria.OUTROS_RECEITA,   "Venda de itens");

        // Despesas
        gf.adicionarDespesa(1800.00, mes,               Categoria.MORADIA,          "Aluguel");
        gf.adicionarDespesa(650.00,  mes.plusDays(2),   Categoria.ALIMENTACAO,      "Supermercado mensal");
        gf.adicionarDespesa(220.00,  mes.plusDays(3),   Categoria.TRANSPORTE,       "Gasolina + estacionamento");
        gf.adicionarDespesa(180.00,  mes.plusDays(4),   Categoria.CONTAS,           "Internet + energia");
        gf.adicionarDespesa(95.90,   mes.plusDays(6),   Categoria.SAUDE,            "Farmácia");
        gf.adicionarDespesa(350.00,  mes.plusDays(8),   Categoria.LAZER,            "Cinema + restaurante");
        gf.adicionarDespesa(280.00,  mes.plusDays(11),  Categoria.EDUCACAO,         "Curso online");
        gf.adicionarDespesa(145.00,  mes.plusDays(14),  Categoria.VESTUARIO,        "Roupas");

        Utils.sucesso("Dados de exemplo carregados com sucesso!");
    }

}
