public enum StatusPedido {
    AGUARDANDO_CONFIRMACAO("Aguardando Confirmação"),
    ENVIADO_PARA_COZINHA("Enviado para Cozinha"),
    EM_PREPARO("Em Preparo"),
    PRONTO("Pronto"),
    ENTREGUE("Entregue"),
    CANCELADO("Cancelado");

    private final String descricao;

    StatusPedido(String descricao) {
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
