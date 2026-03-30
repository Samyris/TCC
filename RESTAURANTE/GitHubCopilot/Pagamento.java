public class Pagamento {
    private Pedido pedido;
    private double valor;
    private String formaPagamento;

    public Pagamento(Pedido pedido, String formaPagamento) {
        this.pedido = pedido;
        this.valor = pedido.calcularTotal();
        this.formaPagamento = formaPagamento;
    }

    public void processarPagamento() {
        System.out.println("Pagamento de R$" + valor + " realizado via " + formaPagamento);
    }
}
