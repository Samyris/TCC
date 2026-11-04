// Recibo.java
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Recibo implements Serializable {
    private static final long serialVersionUID = 1L;
    private int numeroRecibo;
    private int numeroPedido;
    private double subtotal;
    private double taxaServico;
    private double total;
    private Date dataPagamento;
    private String metodoPagamento;
    
    public Recibo(int numeroRecibo, int numeroPedido, double subtotal, 
                  double taxaServico, double total, String metodoPagamento) {
        this.numeroRecibo = numeroRecibo;
        this.numeroPedido = numeroPedido;
        this.subtotal = subtotal;
        this.taxaServico = taxaServico;
        this.total = total;
        this.dataPagamento = new Date();
        this.metodoPagamento = metodoPagamento;
    }
    
    public void imprimirRecibo() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        System.out.println("\n" + "=".repeat(50));
        System.out.println("           RECIBO DE PAGAMENTO");
        System.out.println("=".repeat(50));
        System.out.printf("Recibo #: %d\n", numeroRecibo);
        System.out.printf("Pedido #: %d\n", numeroPedido);
        System.out.printf("Data: %s\n", sdf.format(dataPagamento));
        System.out.println("-".repeat(50));
        System.out.printf("Subtotal: R$ %.2f\n", subtotal);
        System.out.printf("Taxa de Serviço (10%%): R$ %.2f\n", taxaServico);
        System.out.printf("Total: R$ %.2f\n", total);
        System.out.printf("Método de Pagamento: %s\n", metodoPagamento);
        System.out.println("=".repeat(50));
        System.out.println("Obrigado pela preferência!");
        System.out.println("=".repeat(50) + "\n");
    }
}

