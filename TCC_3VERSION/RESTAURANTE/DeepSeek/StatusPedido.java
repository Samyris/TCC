// StatusPedido.java
public enum StatusPedido {
    PENDENTE("Pendente"),
    RECEBIDO_COZINHA("Recebido na Cozinha"),
    EM_PREPARO("Em Preparo"),
    PRONTO("Pronto"),
    ENTREGUE("Entregue"),
    CANCELADO("Cancelado");
    
    private String descricao;
    
    StatusPedido(String descricao) {
        this.descricao = descricao;
    }
    
    public String getDescricao() {
        return descricao;
    }
}