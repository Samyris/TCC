package restaurante.model;

public enum StatusPedido {
    AGUARDANDO_CONFIRMACAO("⏳ Aguardando Confirmação"),
    CONFIRMADO("✅ Confirmado"),
    ENVIADO_COZINHA("👨‍🍳 Enviado à Cozinha"),
    EM_PREPARO("🔥 Em Preparo"),
    PRONTO("🍽️  Pronto para Entrega"),
    ENTREGUE("🚀 Entregue"),
    CANCELADO("❌ Cancelado"),
    PAGO("💰 Pago");

    private final String descricao;

    StatusPedido(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() { return descricao; }

    @Override
    public String toString() { return descricao; }
}
