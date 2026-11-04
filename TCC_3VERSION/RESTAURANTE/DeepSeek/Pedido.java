// Pedido.java
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Pedido implements Serializable {
    private static final long serialVersionUID = 1L;
    private static int contador = 0;
    private int numero;
    private List<ItemPedido> itens;
    private double total;
    private StatusPedido status;
    private Date dataCriacao;
    private Date dataAtualizacao;
    private String observacoes;
    
    public Pedido() {
        this.numero = ++contador;
        this.itens = new ArrayList<>();
        this.total = 0;
        this.status = StatusPedido.PENDENTE;
        this.dataCriacao = new Date();
        this.dataAtualizacao = new Date();
        this.observacoes = "";
    }
    
    public void adicionarItem(Alimento alimento, int quantidade) {
        itens.add(new ItemPedido(alimento, quantidade));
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
    
    public double calcularTotalComTaxa(double taxaServico) {
        return total * (1 + taxaServico);
    }
    
    // Getters e Setters
    public int getNumero() { return numero; }
    public List<ItemPedido> getItens() { return itens; }
    public double getTotal() { return total; }
    public StatusPedido getStatus() { return status; }
    public void setStatus(StatusPedido status) { 
        this.status = status;
        this.dataAtualizacao = new Date();
    }
    public Date getDataCriacao() { return dataCriacao; }
    public Date getDataAtualizacao() { return dataAtualizacao; }
    public String getObservacoes() { return observacoes; }
    public void setObservacoes(String observacoes) { this.observacoes = observacoes; }
    
    @Override
    public String toString() {
        return String.format("Pedido #%d - %s - Total: R$ %.2f", 
            numero, status.getDescricao(), total);
    }
}