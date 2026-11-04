public enum Categoria {
    // Receitas
    SALARIO("Salário"),
    FREELANCE("Freelance"),
    INVESTIMENTO("Investimento"),
    BONUS("Bônus"),
    ALUGUEL_RECEBIDO("Aluguel Recebido"),
    OUTROS_RECEITA("Outros (Receita)"),

    // Despesas
    ALIMENTACAO("Alimentação"),
    TRANSPORTE("Transporte"),
    MORADIA("Moradia"),
    SAUDE("Saúde"),
    EDUCACAO("Educação"),
    LAZER("Lazer"),
    VESTUARIO("Vestuário"),
    CONTAS("Contas/Utilidades"),
    OUTROS_DESPESA("Outros (Despesa)");

    private final String descricao;

    Categoria(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }

    @Override
    public String toString() {
        return descricao;
    }
}
