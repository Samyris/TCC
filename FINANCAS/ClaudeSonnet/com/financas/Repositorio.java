package com.financas;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class Repositorio {

    private final List<Receita>  receitas  = new ArrayList<>();
    private final List<Despesa>  despesas  = new ArrayList<>();

    // ── Receitas ──────────────────────────────────────────────────────────────

    public void salvar(Receita r)  { receitas.add(r); }
    public List<Receita> receitas() { return Collections.unmodifiableList(receitas); }

    public Optional<Receita> buscarReceita(String id) {
        return receitas.stream().filter(r -> r.getId().equalsIgnoreCase(id)).findFirst();
    }

    public boolean removerReceita(String id) {
        return receitas.removeIf(r -> r.getId().equalsIgnoreCase(id));
    }

    public List<Receita> receitasPorCategoria(Categoria c) {
        return receitas.stream().filter(r -> r.getCategoria() == c).collect(Collectors.toList());
    }

    public Map<Categoria, BigDecimal> receitasAgrupadas() {
        Map<Categoria, BigDecimal> map = new LinkedHashMap<>();
        for (Receita r : receitas)
            map.merge(r.getCategoria(), r.getValor(), BigDecimal::add);
        return map;
    }

    public BigDecimal totalReceitas() {
        return receitas.stream().map(Receita::getValor).reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    // ── Despesas ──────────────────────────────────────────────────────────────

    public void salvar(Despesa d)  { despesas.add(d); }
    public List<Despesa> despesas() { return Collections.unmodifiableList(despesas); }

    public Optional<Despesa> buscarDespesa(String id) {
        return despesas.stream().filter(d -> d.getId().equalsIgnoreCase(id)).findFirst();
    }

    public boolean removerDespesa(String id) {
        return despesas.removeIf(d -> d.getId().equalsIgnoreCase(id));
    }

    public List<Despesa> despesasPorCategoria(Categoria c) {
        return despesas.stream().filter(d -> d.getCategoria() == c).collect(Collectors.toList());
    }

    public Map<Categoria, BigDecimal> despesasAgrupadas() {
        Map<Categoria, BigDecimal> map = new LinkedHashMap<>();
        for (Despesa d : despesas)
            map.merge(d.getCategoria(), d.getValor(), BigDecimal::add);
        return map;
    }

    public BigDecimal totalDespesas() {
        return despesas.stream().map(Despesa::getValor).reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    // ── Saldo ────────────────────────────────────────────────────────────────

    public BigDecimal saldo() {
        return totalReceitas().subtract(totalDespesas());
    }

    // ── Período ──────────────────────────────────────────────────────────────

    public List<Receita> receitasPorPeriodo(LocalDate ini, LocalDate fim) {
        return receitas.stream()
                .filter(r -> !r.getData().isBefore(ini) && !r.getData().isAfter(fim))
                .sorted(Comparator.comparing(Receita::getData))
                .collect(Collectors.toList());
    }

    public List<Despesa> despesasPorPeriodo(LocalDate ini, LocalDate fim) {
        return despesas.stream()
                .filter(d -> !d.getData().isBefore(ini) && !d.getData().isAfter(fim))
                .sorted(Comparator.comparing(Despesa::getData))
                .collect(Collectors.toList());
    }
}
