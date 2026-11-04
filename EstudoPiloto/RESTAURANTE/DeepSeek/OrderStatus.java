public enum OrderStatus {
    PENDING("Pendente"),
    RECEIVED_BY_KITCHEN("Recebido pela Cozinha"),
    PREPARING("Em Preparação"),
    READY("Pronto"),
    DELIVERED("Entregue"),
    CANCELLED("Cancelado");
    
    private final String description;
    
    OrderStatus(String description) {
        this.description = description;
    }
    
    public String getDescription() {
        return description;
    }
    
    @Override
    public String toString() {
        return description;
    }
}