package com.financas;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Set;

public class Receita extends Transacao {

    private static final Set<Categoria> CATEGORIAS_VALIDAS = Set.of(
            Categoria.SALARIO,
            Categoria.FREELANCE,
            Categoria.INVESTIMENTOS,
            Categoria.ALUGUEL_RECEBIDO,
            Categoria.BONUS,
            Categoria.OUTROS_RECEITA
    );

    public Receita(String descricao, BigDecimal valor, LocalDate data, Categoria categoria) {
        super(descricao, valor, data, categoria);
        validar(categoria);
    }

    public static Set<Categoria> categoriasValidas() {
        return CATEGORIAS_VALIDAS;
    }

    private static void validar(Categoria c) {
        if (!CATEGORIAS_VALIDAS.contains(c))
            throw new IllegalArgumentException("Categoria invalida para Receita: " + c.getDescricao());
    }

    @Override
    public void setCategoria(Categoria c) {
        validar(c);
        super.setCategoria(c);
    }
}
