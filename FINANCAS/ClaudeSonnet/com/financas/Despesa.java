package com.financas;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Set;

public class Despesa extends Transacao {

    private static final Set<Categoria> CATEGORIAS_VALIDAS = Set.of(
            Categoria.ALIMENTACAO,
            Categoria.MORADIA,
            Categoria.TRANSPORTE,
            Categoria.SAUDE,
            Categoria.EDUCACAO,
            Categoria.LAZER,
            Categoria.VESTUARIO,
            Categoria.CONTAS,
            Categoria.SUPERMERCADO,
            Categoria.OUTROS_DESPESA
    );

    public Despesa(String descricao, BigDecimal valor, LocalDate data, Categoria categoria) {
        super(descricao, valor, data, categoria);
        validar(categoria);
    }

    public static Set<Categoria> categoriasValidas() {
        return CATEGORIAS_VALIDAS;
    }

    private static void validar(Categoria c) {
        if (!CATEGORIAS_VALIDAS.contains(c))
            throw new IllegalArgumentException("Categoria invalida para Despesa: " + c.getDescricao());
    }

    @Override
    public void setCategoria(Categoria c) {
        validar(c);
        super.setCategoria(c);
    }
}
