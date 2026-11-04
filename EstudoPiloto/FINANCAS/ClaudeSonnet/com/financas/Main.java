package com.financas;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;

public class Main {

    private static final Scanner sc  = new Scanner(System.in);
    private static final Repositorio db = new Repositorio();
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    // ─────────────────────────────────────────────────────────────────────────
    //  MAIN
    // ─────────────────────────────────────────────────────────────────────────

    public static void main(String[] args) {
        int opcao;
        do {
            exibirMenu();
            opcao = lerInt("Opcao: ", 0, 10);
            System.out.println();
            switch (opcao) {
                case 1  -> registrarReceita();
                case 2  -> registrarDespesa();
                case 3  -> atualizarReceita();
                case 4  -> atualizarDespesa();
                case 5  -> removerReceita();
                case 6  -> removerDespesa();
                case 7  -> verSaldo();
                case 8  -> despesasPorCategoria();
                case 9  -> receitasPorCategoria();
                case 10 -> relatorio();
                case 0  -> System.out.println("Encerrando. Ate logo!");
            }
        } while (opcao != 0);
    }

    private static void exibirMenu() {
        System.out.println();
        System.out.println("=== SISTEMA FINANCEIRO ===");
        System.out.printf("    Saldo: R$ %,.2f%n", db.saldo());
        System.out.println("==========================");
        System.out.println(" 1 - Registrar Receita");
        System.out.println(" 2 - Registrar Despesa");
        System.out.println(" 3 - Atualizar Receita");
        System.out.println(" 4 - Atualizar Despesa");
        System.out.println(" 5 - Remover Receita");
        System.out.println(" 6 - Remover Despesa");
        System.out.println(" 7 - Ver Saldo");
        System.out.println(" 8 - Despesas por Categoria");
        System.out.println(" 9 - Receitas por Categoria");
        System.out.println("10 - Relatorio");
        System.out.println(" 0 - Sair");
        System.out.println("==========================");
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  1 – REGISTRAR RECEITA
    // ─────────────────────────────────────────────────────────────────────────

    private static void registrarReceita() {
        System.out.println("-- Registrar Receita --");
        String      desc  = lerStringObrig("Descricao : ");
        BigDecimal  valor = lerValor("Valor     : ");
        LocalDate   data  = lerData ("Data      ");
        Categoria   cat   = escolherCategoria(Receita.categoriasValidas());

        Receita r = new Receita(desc, valor, data, cat);
        db.salvar(r);
        System.out.println("Receita registrada! ID: " + r.getId());
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  2 – REGISTRAR DESPESA
    // ─────────────────────────────────────────────────────────────────────────

    private static void registrarDespesa() {
        System.out.println("-- Registrar Despesa --");
        String      desc  = lerStringObrig("Descricao : ");
        BigDecimal  valor = lerValor("Valor     : ");
        LocalDate   data  = lerData ("Data      ");
        Categoria   cat   = escolherCategoria(Despesa.categoriasValidas());

        Despesa d = new Despesa(desc, valor, data, cat);
        db.salvar(d);
        System.out.println("Despesa registrada! ID: " + d.getId());
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  3 – ATUALIZAR RECEITA
    // ─────────────────────────────────────────────────────────────────────────

    private static void atualizarReceita() {
        System.out.println("-- Atualizar Receita --");
        listarReceitas();
        if (db.receitas().isEmpty()) return;

        String id = lerStringObrig("ID da receita : ").toUpperCase();
        Optional<Receita> opt = db.buscarReceita(id);
        if (opt.isEmpty()) { System.out.println("Receita nao encontrada."); return; }

        Receita r = opt.get();
        System.out.println("Registro atual: " + r);
        System.out.println("(Enter = manter campo atual)");

        String desc = lerString("Nova descricao : ");
        if (!desc.isBlank()) r.setDescricao(desc);

        String valorStr = lerString("Novo valor     : ");
        if (!valorStr.isBlank()) {
            BigDecimal v = parseBigDecimal(valorStr);
            if (v != null && v.compareTo(BigDecimal.ZERO) > 0) r.setValor(v);
            else System.out.println("Valor invalido, mantido o anterior.");
        }

        String dataStr = lerString("Nova data (dd/MM/yyyy) : ");
        if (!dataStr.isBlank()) {
            LocalDate d = parseData(dataStr);
            if (d != null) r.setData(d);
            else System.out.println("Data invalida, mantida a anterior.");
        }

        String catStr = lerString("Nova categoria? (s/n)  : ");
        if (catStr.equalsIgnoreCase("s")) r.setCategoria(escolherCategoria(Receita.categoriasValidas()));

        System.out.println("Receita atualizada: " + r);
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  4 – ATUALIZAR DESPESA
    // ─────────────────────────────────────────────────────────────────────────

    private static void atualizarDespesa() {
        System.out.println("-- Atualizar Despesa --");
        listarDespesas();
        if (db.despesas().isEmpty()) return;

        String id = lerStringObrig("ID da despesa : ").toUpperCase();
        Optional<Despesa> opt = db.buscarDespesa(id);
        if (opt.isEmpty()) { System.out.println("Despesa nao encontrada."); return; }

        Despesa d = opt.get();
        System.out.println("Registro atual: " + d);
        System.out.println("(Enter = manter campo atual)");

        String desc = lerString("Nova descricao : ");
        if (!desc.isBlank()) d.setDescricao(desc);

        String valorStr = lerString("Novo valor     : ");
        if (!valorStr.isBlank()) {
            BigDecimal v = parseBigDecimal(valorStr);
            if (v != null && v.compareTo(BigDecimal.ZERO) > 0) d.setValor(v);
            else System.out.println("Valor invalido, mantido o anterior.");
        }

        String dataStr = lerString("Nova data (dd/MM/yyyy) : ");
        if (!dataStr.isBlank()) {
            LocalDate dt = parseData(dataStr);
            if (dt != null) d.setData(dt);
            else System.out.println("Data invalida, mantida a anterior.");
        }

        String catStr = lerString("Nova categoria? (s/n)  : ");
        if (catStr.equalsIgnoreCase("s")) d.setCategoria(escolherCategoria(Despesa.categoriasValidas()));

        System.out.println("Despesa atualizada: " + d);
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  5 – REMOVER RECEITA
    // ─────────────────────────────────────────────────────────────────────────

    private static void removerReceita() {
        System.out.println("-- Remover Receita --");
        listarReceitas();
        if (db.receitas().isEmpty()) return;

        String id = lerStringObrig("ID da receita : ").toUpperCase();
        Optional<Receita> opt = db.buscarReceita(id);
        if (opt.isEmpty()) { System.out.println("Receita nao encontrada."); return; }

        System.out.println("Receita: " + opt.get());
        String confirm = lerString("Confirmar remocao? (s/n): ");
        if (confirm.equalsIgnoreCase("s")) {
            db.removerReceita(id);
            System.out.println("Receita removida.");
        } else {
            System.out.println("Operacao cancelada.");
        }
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  6 – REMOVER DESPESA
    // ─────────────────────────────────────────────────────────────────────────

    private static void removerDespesa() {
        System.out.println("-- Remover Despesa --");
        listarDespesas();
        if (db.despesas().isEmpty()) return;

        String id = lerStringObrig("ID da despesa : ").toUpperCase();
        Optional<Despesa> opt = db.buscarDespesa(id);
        if (opt.isEmpty()) { System.out.println("Despesa nao encontrada."); return; }

        System.out.println("Despesa: " + opt.get());
        String confirm = lerString("Confirmar remocao? (s/n): ");
        if (confirm.equalsIgnoreCase("s")) {
            db.removerDespesa(id);
            System.out.println("Despesa removida.");
        } else {
            System.out.println("Operacao cancelada.");
        }
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  7 – VER SALDO
    // ─────────────────────────────────────────────────────────────────────────

    private static void verSaldo() {
        BigDecimal rec  = db.totalReceitas();
        BigDecimal desp = db.totalDespesas();
        BigDecimal saldo = db.saldo();

        System.out.println("-- Saldo --");
        System.out.printf("Total de Receitas : R$ %,.2f%n", rec);
        System.out.printf("Total de Despesas : R$ %,.2f%n", desp);
        System.out.println("------------------");
        System.out.printf("Saldo Atual       : R$ %,.2f%n", saldo);
        System.out.println(saldo.compareTo(BigDecimal.ZERO) >= 0
                ? "Situacao: POSITIVA"
                : "Situacao: NEGATIVA (deficit de R$ " + saldo.abs().setScale(2, RoundingMode.HALF_UP) + ")");
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  8 – DESPESAS POR CATEGORIA
    // ─────────────────────────────────────────────────────────────────────────

    private static void despesasPorCategoria() {
        System.out.println("-- Despesas por Categoria --");

        Map<Categoria, BigDecimal> mapa = db.despesasAgrupadas();
        if (mapa.isEmpty()) { System.out.println("Nenhuma despesa registrada."); return; }

        BigDecimal total = db.totalDespesas();

        mapa.entrySet().stream()
            .sorted(Map.Entry.<Categoria, BigDecimal>comparingByValue().reversed())
            .forEach(e -> {
                double pct = e.getValue()
                        .multiply(BigDecimal.valueOf(100))
                        .divide(total, 2, RoundingMode.HALF_UP)
                        .doubleValue();
                System.out.printf("%-20s : R$ %9.2f  (%.1f%%)%n",
                        e.getKey().getDescricao(), e.getValue(), pct);
            });

        System.out.println("----------------------------");
        System.out.printf("%-20s : R$ %9.2f%n", "TOTAL", total);

        System.out.println();
        System.out.println("Deseja ver os lancamentos de uma categoria? (s/n)");
        if (lerString("").equalsIgnoreCase("s")) {
            Categoria cat = escolherCategoria(Despesa.categoriasValidas());
            List<Despesa> lista = db.despesasPorCategoria(cat);
            if (lista.isEmpty()) System.out.println("Nenhum lancamento nesta categoria.");
            else lista.forEach(d -> System.out.println("  " + d));
        }
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  9 – RECEITAS POR CATEGORIA
    // ─────────────────────────────────────────────────────────────────────────

    private static void receitasPorCategoria() {
        System.out.println("-- Receitas por Categoria --");

        Map<Categoria, BigDecimal> mapa = db.receitasAgrupadas();
        if (mapa.isEmpty()) { System.out.println("Nenhuma receita registrada."); return; }

        BigDecimal total = db.totalReceitas();

        mapa.entrySet().stream()
            .sorted(Map.Entry.<Categoria, BigDecimal>comparingByValue().reversed())
            .forEach(e -> {
                double pct = e.getValue()
                        .multiply(BigDecimal.valueOf(100))
                        .divide(total, 2, RoundingMode.HALF_UP)
                        .doubleValue();
                System.out.printf("%-20s : R$ %9.2f  (%.1f%%)%n",
                        e.getKey().getDescricao(), e.getValue(), pct);
            });

        System.out.println("----------------------------");
        System.out.printf("%-20s : R$ %9.2f%n", "TOTAL", total);

        System.out.println();
        System.out.println("Deseja ver os lancamentos de uma categoria? (s/n)");
        if (lerString("").equalsIgnoreCase("s")) {
            Categoria cat = escolherCategoria(Receita.categoriasValidas());
            List<Receita> lista = db.receitasPorCategoria(cat);
            if (lista.isEmpty()) System.out.println("Nenhum lancamento nesta categoria.");
            else lista.forEach(r -> System.out.println("  " + r));
        }
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  10 – RELATÓRIO
    // ─────────────────────────────────────────────────────────────────────────

    private static void relatorio() {
        System.out.println("-- Relatorio Financeiro --");
        System.out.println("1 - Relatorio completo");
        System.out.println("2 - Relatorio por periodo");
        int op = lerInt("Opcao: ", 1, 2);

        if (op == 1) {
            imprimirRelatorioCompleto();
        } else {
            LocalDate ini = lerData("Data inicio");
            LocalDate fim = lerData("Data fim   ");
            if (ini.isAfter(fim)) { System.out.println("Data inicio maior que data fim."); return; }
            imprimirRelatorioPeriodo(ini, fim);
        }
    }

    private static void imprimirRelatorioCompleto() {
        BigDecimal totalRec  = db.totalReceitas();
        BigDecimal totalDesp = db.totalDespesas();
        BigDecimal saldo     = db.saldo();

        System.out.println();
        System.out.println("========================================");
        System.out.println("        RELATORIO FINANCEIRO COMPLETO   ");
        System.out.printf ("        Gerado em: %s%n", LocalDate.now().format(FMT));
        System.out.println("========================================");
        System.out.printf("Total de Receitas : R$ %,.2f%n", totalRec);
        System.out.printf("Total de Despesas : R$ %,.2f%n", totalDesp);
        System.out.printf("Saldo             : R$ %,.2f%n", saldo);
        System.out.println("----------------------------------------");

        System.out.println();
        System.out.println("RECEITAS (" + db.receitas().size() + " registros)");
        System.out.println("----------------------------------------");
        if (db.receitas().isEmpty()) {
            System.out.println("  Nenhuma receita.");
        } else {
            db.receitas().stream()
                .sorted(Comparator.comparing(Receita::getData))
                .forEach(r -> System.out.println("  " + r));
        }

        System.out.println();
        System.out.println("DESPESAS (" + db.despesas().size() + " registros)");
        System.out.println("----------------------------------------");
        if (db.despesas().isEmpty()) {
            System.out.println("  Nenhuma despesa.");
        } else {
            db.despesas().stream()
                .sorted(Comparator.comparing(Despesa::getData))
                .forEach(d -> System.out.println("  " + d));
        }

        System.out.println();
        System.out.println("RESUMO POR CATEGORIA");
        System.out.println("----------------------------------------");
        System.out.println("Receitas:");
        db.receitasAgrupadas().entrySet().stream()
            .sorted(Map.Entry.<Categoria, BigDecimal>comparingByValue().reversed())
            .forEach(e -> System.out.printf("  %-20s R$ %,.2f%n", e.getKey().getDescricao(), e.getValue()));
        System.out.println("Despesas:");
        db.despesasAgrupadas().entrySet().stream()
            .sorted(Map.Entry.<Categoria, BigDecimal>comparingByValue().reversed())
            .forEach(e -> System.out.printf("  %-20s R$ %,.2f%n", e.getKey().getDescricao(), e.getValue()));

        System.out.println("========================================");
    }

    private static void imprimirRelatorioPeriodo(LocalDate ini, LocalDate fim) {
        List<Receita> recs  = db.receitasPorPeriodo(ini, fim);
        List<Despesa> desps = db.despesasPorPeriodo(ini, fim);

        BigDecimal totalRec  = recs.stream().map(Receita::getValor).reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal totalDesp = desps.stream().map(Despesa::getValor).reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal saldo     = totalRec.subtract(totalDesp);

        System.out.println();
        System.out.println("========================================");
        System.out.println("        RELATORIO POR PERIODO           ");
        System.out.printf ("        %s  a  %s%n", ini.format(FMT), fim.format(FMT));
        System.out.println("========================================");
        System.out.printf("Total de Receitas : R$ %,.2f  (%d registros)%n", totalRec,  recs.size());
        System.out.printf("Total de Despesas : R$ %,.2f  (%d registros)%n", totalDesp, desps.size());
        System.out.printf("Saldo no Periodo  : R$ %,.2f%n", saldo);
        System.out.println("----------------------------------------");

        System.out.println("RECEITAS:");
        if (recs.isEmpty()) System.out.println("  Nenhuma.");
        else recs.forEach(r -> System.out.println("  " + r));

        System.out.println("DESPESAS:");
        if (desps.isEmpty()) System.out.println("  Nenhuma.");
        else desps.forEach(d -> System.out.println("  " + d));

        System.out.println("========================================");
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  HELPERS DE LISTAGEM
    // ─────────────────────────────────────────────────────────────────────────

    private static void listarReceitas() {
        if (db.receitas().isEmpty()) { System.out.println("Nenhuma receita cadastrada."); return; }
        System.out.println("Receitas cadastradas:");
        db.receitas().forEach(r -> System.out.println("  " + r));
    }

    private static void listarDespesas() {
        if (db.despesas().isEmpty()) { System.out.println("Nenhuma despesa cadastrada."); return; }
        System.out.println("Despesas cadastradas:");
        db.despesas().forEach(d -> System.out.println("  " + d));
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  HELPERS DE LEITURA / PARSING
    // ─────────────────────────────────────────────────────────────────────────

    private static String lerString(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    private static String lerStringObrig(String prompt) {
        String v;
        do {
            System.out.print(prompt);
            v = sc.nextLine().trim();
            if (v.isEmpty()) System.out.println("  Campo obrigatorio.");
        } while (v.isEmpty());
        return v;
    }

    private static int lerInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            try {
                int v = Integer.parseInt(sc.nextLine().trim());
                if (v >= min && v <= max) return v;
                System.out.printf("  Escolha entre %d e %d.%n", min, max);
            } catch (NumberFormatException e) {
                System.out.println("  Entrada invalida.");
            }
        }
    }

    private static BigDecimal lerValor(String prompt) {
        while (true) {
            System.out.print(prompt);
            BigDecimal v = parseBigDecimal(sc.nextLine().trim());
            if (v != null && v.compareTo(BigDecimal.ZERO) > 0) return v;
            System.out.println("  Valor invalido. Use: 1500.00 ou 1500,00");
        }
    }

    private static LocalDate lerData(String prompt) {
        while (true) {
            System.out.print(prompt + " (dd/MM/yyyy, Enter=hoje): ");
            String s = sc.nextLine().trim();
            if (s.isEmpty()) return LocalDate.now();
            LocalDate d = parseData(s);
            if (d != null) return d;
            System.out.println("  Data invalida. Use: 15/03/2024");
        }
    }

    private static BigDecimal parseBigDecimal(String s) {
        try { return new BigDecimal(s.replace(",", ".")); }
        catch (NumberFormatException e) { return null; }
    }

    private static LocalDate parseData(String s) {
        try { return LocalDate.parse(s, FMT); }
        catch (DateTimeParseException e) { return null; }
    }

    private static Categoria escolherCategoria(Set<Categoria> validas) {
        List<Categoria> lista = new ArrayList<>(validas);
        lista.sort(Comparator.comparing(Categoria::getDescricao));
        System.out.println("Categorias:");
        for (int i = 0; i < lista.size(); i++)
            System.out.printf("  %2d - %s%n", i + 1, lista.get(i).getDescricao());
        int idx = lerInt("Escolha: ", 1, lista.size());
        return lista.get(idx - 1);
    }
}
