package com.financas;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public abstract class Transacao {

    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private final String id;
    private String descricao;
    private BigDecimal valor;
    private LocalDate data;
    private Categoria categoria;

    public Transacao(String descricao, BigDecimal valor, LocalDate data, Categoria categoria) {
        this.id        = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        this.descricao = descricao;
        this.valor     = valor;
        this.data      = data;
        this.categoria = categoria;
    }

    // ---------- getters ----------
    public String     getId()        { return id; }
    public String     getDescricao() { return descricao; }
    public BigDecimal getValor()     { return valor; }
    public LocalDate  getData()      { return data; }
    public Categoria  getCategoria() { return categoria; }

    // ---------- setters ----------
    public void setDescricao(String d)    { this.descricao = d; }
    public void setValor(BigDecimal v)    { this.valor = v; }
    public void setData(LocalDate d)      { this.data = d; }
    public void setCategoria(Categoria c) { this.categoria = c; }

    @Override
    public String toString() {
        return String.format("ID: %s | %-24s | R$ %10.2f | %s | %s",
                id, descricao, valor,
                data.format(FMT),
                categoria.getDescricao());
    }
}
