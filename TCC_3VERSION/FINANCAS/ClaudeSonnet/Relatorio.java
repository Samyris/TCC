import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public class Relatorio {
    private final GerenciadorFinancas gf;

    public Relatorio(GerenciadorFinancas gf) {
        this.gf = gf;
    }

    public void exibirSaldoAtual() {
        Utils.cabecalho("SALDO ATUAL");
        double totalR = gf.getTotalReceitas();
        double totalD = gf.getTotalDespesas();
        double saldo  = gf.getSaldoAtual();

        System.out.printf("  %-25s %s%n", "Total de Receitas:",
            Utils.GREEN + Utils.formatarMoeda(totalR) + Utils.RESET);
        System.out.printf("  %-25s %s%n", "Total de Despesas:",
            Utils.RED + Utils.formatarMoeda(totalD) + Utils.RESET);
        Utils.linha('─', 60);
        System.out.printf("  %-25s %s%n", Utils.BOLD + "SALDO ATUAL:" + Utils.RESET,
            Utils.BOLD + Utils.colorirValor(saldo) + Utils.RESET);

        if (saldo < 0) {
            Utils.aviso("Atenção: suas despesas superam suas receitas!");
        } else if (saldo == 0) {
            Utils.aviso("Seu saldo está zerado.");
        } else {
            Utils.sucesso("Suas finanças estão positivas!");
        }
    }

    public void exibirDespesasPorCategoria() {
        Utils.cabecalho("DESPESAS POR CATEGORIA");
        Map<Categoria, Double> map = gf.getTotaisDespesasPorCategoria();
        if (map.isEmpty()) {
            Utils.info("Nenhuma despesa registrada.");
            return;
        }
        double total = gf.getTotalDespesas();
        System.out.printf("  %-22s %14s  %s%n", Utils.BOLD + "Categoria" + Utils.RESET,
            Utils.BOLD + "Total" + Utils.RESET, Utils.BOLD + "%" + Utils.RESET);
        Utils.linha('─', 60);
        map.entrySet().stream()
            .sorted((a, b) -> Double.compare(b.getValue(), a.getValue()))
            .forEach(e -> {
                double pct = (e.getValue() / total) * 100;
                System.out.printf("  %-22s %s  %5.1f%%%n",
                    e.getKey().getDescricao(),
                    Utils.RED + String.format("%14s", Utils.formatarMoeda(e.getValue())) + Utils.RESET,
                    pct);
                // barra de progresso
                int barras = (int)(pct / 2.5);
                System.out.print("  " + Utils.RED + "█".repeat(barras) + Utils.RESET);
                System.out.println();
            });
        Utils.linha('─', 60);
        System.out.printf("  %-22s %s%n", Utils.BOLD + "TOTAL:" + Utils.RESET,
            Utils.BOLD + Utils.RED + String.format("%14s", Utils.formatarMoeda(total)) + Utils.RESET);
    }

    public void exibirReceitasPorCategoria() {
        Utils.cabecalho("RECEITAS POR CATEGORIA");
        Map<Categoria, Double> map = gf.getTotaisReceitasPorCategoria();
        if (map.isEmpty()) {
            Utils.info("Nenhuma receita registrada.");
            return;
        }
        double total = gf.getTotalReceitas();
        System.out.printf("  %-22s %14s  %s%n", Utils.BOLD + "Categoria" + Utils.RESET,
            Utils.BOLD + "Total" + Utils.RESET, Utils.BOLD + "%" + Utils.RESET);
        Utils.linha('─', 60);
        map.entrySet().stream()
            .sorted((a, b) -> Double.compare(b.getValue(), a.getValue()))
            .forEach(e -> {
                double pct = (e.getValue() / total) * 100;
                System.out.printf("  %-22s %s  %5.1f%%%n",
                    e.getKey().getDescricao(),
                    Utils.GREEN + String.format("%14s", Utils.formatarMoeda(e.getValue())) + Utils.RESET,
                    pct);
                int barras = (int)(pct / 2.5);
                System.out.print("  " + Utils.GREEN + "█".repeat(barras) + Utils.RESET);
                System.out.println();
            });
        Utils.linha('─', 60);
        System.out.printf("  %-22s %s%n", Utils.BOLD + "TOTAL:" + Utils.RESET,
            Utils.BOLD + Utils.GREEN + String.format("%14s", Utils.formatarMoeda(total)) + Utils.RESET);
    }

    public void exibirRelatorioCompleto(LocalDate inicio, LocalDate fim) {
        Utils.cabecalho("RELATÓRIO FINANCEIRO DETALHADO");
        System.out.printf("  Período: %s a %s%n",
            inicio.format(Transacao.FORMATTER),
            fim.format(Transacao.FORMATTER));
        Utils.linha('─', 60);

        List<Receita> recs = gf.getReceitasPorPeriodo(inicio, fim);
        List<Despesa> deps = gf.getDespesasPorPeriodo(inicio, fim);

        // Receitas
        System.out.println();
        System.out.println(Utils.BOLD + Utils.GREEN + "  ▶ RECEITAS (" + recs.size() + ")" + Utils.RESET);
        Utils.linha('─', 60);
        if (recs.isEmpty()) {
            System.out.println("  Nenhuma receita no período.");
        } else {
            recs.forEach(r -> System.out.println("  " + r.toResumo()));
        }
        double totalR = recs.stream().mapToDouble(Transacao::getValor).sum();
        System.out.printf("%n  %-35s %s%n", "Subtotal Receitas:",
            Utils.GREEN + Utils.formatarMoeda(totalR) + Utils.RESET);

        // Despesas
        System.out.println();
        System.out.println(Utils.BOLD + Utils.RED + "  ▶ DESPESAS (" + deps.size() + ")" + Utils.RESET);
        Utils.linha('─', 60);
        if (deps.isEmpty()) {
            System.out.println("  Nenhuma despesa no período.");
        } else {
            deps.forEach(d -> System.out.println("  " + d.toResumo()));
        }
        double totalD = deps.stream().mapToDouble(Transacao::getValor).sum();
        System.out.printf("%n  %-35s %s%n", "Subtotal Despesas:",
            Utils.RED + Utils.formatarMoeda(totalD) + Utils.RESET);

        // Resumo
        System.out.println();
        Utils.linha('═', 60);
        System.out.println(Utils.BOLD + "  RESUMO DO PERÍODO" + Utils.RESET);
        Utils.linha('─', 60);
        System.out.printf("  %-30s %s%n", "Total de Receitas:",
            Utils.GREEN + Utils.formatarMoeda(totalR) + Utils.RESET);
        System.out.printf("  %-30s %s%n", "Total de Despesas:",
            Utils.RED + Utils.formatarMoeda(totalD) + Utils.RESET);
        double saldo = totalR - totalD;
        System.out.printf("  %-30s %s%n", Utils.BOLD + "Saldo do Período:" + Utils.RESET,
            Utils.BOLD + Utils.colorirValor(saldo) + Utils.RESET);

        // Maiores despesas
        if (!deps.isEmpty()) {
            System.out.println();
            System.out.println(Utils.BOLD + "  TOP 3 MAIORES DESPESAS:" + Utils.RESET);
            deps.stream()
                .sorted((a, b) -> Double.compare(b.getValor(), a.getValor()))
                .limit(3)
                .forEach(d -> System.out.printf("    • %-18s %s  %s%n",
                    d.getCategoria().getDescricao(),
                    Utils.RED + Utils.formatarMoeda(d.getValor()) + Utils.RESET,
                    d.getDescricao()));
        }

        // Taxa de poupança
        if (totalR > 0) {
            double taxa = ((totalR - totalD) / totalR) * 100;
            System.out.println();
            System.out.printf("  %-30s %s%.1f%%%s%n", "Taxa de Poupança:",
                taxa >= 0 ? Utils.GREEN : Utils.RED, taxa, Utils.RESET);
        }
    }

    public void exibirTodasReceitas() {
        Utils.cabecalho("TODAS AS RECEITAS");
        List<Receita> lista = gf.getReceitasOrdenadas();
        if (lista.isEmpty()) {
            Utils.info("Nenhuma receita registrada.");
            return;
        }
        System.out.printf("  %-8s %-22s %12s  %-12s  %s%n",
            Utils.BOLD+"ID"+Utils.RESET,
            Utils.BOLD+"Categoria"+Utils.RESET,
            Utils.BOLD+"Valor"+Utils.RESET,
            Utils.BOLD+"Data"+Utils.RESET,
            Utils.BOLD+"Descrição"+Utils.RESET);
        Utils.linha('─', 80);
        lista.forEach(r -> System.out.printf("  %-8s %-22s %s  %-12s  %s%n",
            r.getId(),
            r.getCategoria().getDescricao(),
            Utils.GREEN + String.format("%12s", Utils.formatarMoeda(r.getValor())) + Utils.RESET,
            r.getData().format(Transacao.FORMATTER),
            r.getDescricao()));
        Utils.linha('─', 80);
        System.out.printf("  %-32s %s%n",
            Utils.BOLD + "TOTAL (" + lista.size() + " registros):" + Utils.RESET,
            Utils.BOLD + Utils.GREEN + String.format("%12s", Utils.formatarMoeda(gf.getTotalReceitas())) + Utils.RESET);
    }

    public void exibirTodasDespesas() {
        Utils.cabecalho("TODAS AS DESPESAS");
        List<Despesa> lista = gf.getDespesasOrdenadas();
        if (lista.isEmpty()) {
            Utils.info("Nenhuma despesa registrada.");
            return;
        }
        System.out.printf("  %-8s %-22s %12s  %-12s  %s%n",
            Utils.BOLD+"ID"+Utils.RESET,
            Utils.BOLD+"Categoria"+Utils.RESET,
            Utils.BOLD+"Valor"+Utils.RESET,
            Utils.BOLD+"Data"+Utils.RESET,
            Utils.BOLD+"Descrição"+Utils.RESET);
        Utils.linha('─', 80);
        lista.forEach(d -> System.out.printf("  %-8s %-22s %s  %-12s  %s%n",
            d.getId(),
            d.getCategoria().getDescricao(),
            Utils.RED + String.format("%12s", Utils.formatarMoeda(d.getValor())) + Utils.RESET,
            d.getData().format(Transacao.FORMATTER),
            d.getDescricao()));
        Utils.linha('─', 80);
        System.out.printf("  %-32s %s%n",
            Utils.BOLD + "TOTAL (" + lista.size() + " registros):" + Utils.RESET,
            Utils.BOLD + Utils.RED + String.format("%12s", Utils.formatarMoeda(gf.getTotalDespesas())) + Utils.RESET);
    }
}
