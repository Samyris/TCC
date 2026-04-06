import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Pedido {
    private static int contador = 0;
    private int id;
    private List<ItemPedido> itens;
    private StatusPedido status;
    private Date dataCriacao;
    private Date dataPronto;
    private double total;
    private String observacoes;
    
    public Pedido() {
        this.id = ++contador;
        this.itens = new ArrayList<>();
        this.status = StatusPedido.AGUARDANDO_CONFIRMACAO;
        this.dataCriacao = new Date();
        this.total = 0;
    }
    
    public void adicionarItem(Alimento alimento, int quantidade) {
        ItemPedido item = new ItemPedido(alimento, quantidade);
        itens.add(item);
        calcularTotal();
    }
    
    public void removerItem(int index) {
        if (index >= 0 && index < itens.size()) {
            itens.remove(index);
            calcularTotal();
        }
    }
    
    private void calcularTotal() {
        total = 0;
        for (ItemPedido item : itens) {
            total += item.getSubtotal();
        }
    }
    
    // Getters e Setters
    public int getId() { return id; }
    public List<ItemPedido> getItens() { return itens; }
    public StatusPedido getStatus() { return status; }
    public void setStatus(StatusPedido status) { 
        this.status = status;
        if (status == StatusPedido.PRONTO) {
            this.dataPronto = new Date();
        }
    }
    public Date getDataCriacao() { return dataCriacao; }
    public double getTotal() { return total; }
    public String getObservacoes() { return observacoes; }
    public void setObservacoes(String observacoes) { this.observacoes = observacoes; }
    public Date getDataPronto() { return dataPronto; }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("Pedido #%d - %s - Total: R$ %.2f\n", id, status.getDescricao(), total));
        sb.append("Itens:\n");
        for (ItemPedido item : itens) {
            sb.append(item.toString()).append("\n");
        }
        if (observacoes != null && !observacoes.isEmpty()) {
            sb.append("Observações: ").append(observacoes).append("\n");
        }
        return sb.toString();
    }
}