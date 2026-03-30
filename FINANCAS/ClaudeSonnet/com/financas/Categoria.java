package com.financas;

public enum Categoria {
    // Receitas
    SALARIO("Salario"),
    FREELANCE("Freelance"),
    INVESTIMENTOS("Investimentos"),
    ALUGUEL_RECEBIDO("Aluguel Recebido"),
    BONUS("Bonus"),
    OUTROS_RECEITA("Outros (Receita)"),

    // Despesas
    ALIMENTACAO("Alimentacao"),
    MORADIA("Moradia"),
    TRANSPORTE("Transporte"),
    SAUDE("Saude"),
    EDUCACAO("Educacao"),
    LAZER("Lazer"),
    VESTUARIO("Vestuario"),
    CONTAS("Contas e Servicos"),
    SUPERMERCADO("Supermercado"),
    OUTROS_DESPESA("Outros (Despesa)");

    private final String descricao;

    Categoria(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
