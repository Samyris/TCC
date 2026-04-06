import java.text.SimpleDateFormat;
import java.util.Date;

public class PagamentoService {
    
    public double calcularTotal(Pedido pedido) {
        return pedido.getTotal();
    }
    
    public String gerarRecibo(Pedido pedido, String formaPagamento) {
        StringBuilder recibo = new StringBuilder();
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        
        recibo.append("\n" + "=".repeat(50) + "\n");
        recibo.append("           RESTAURANTE DELÍCIA\n");
        recibo.append("           RECIBO DE PAGAMENTO\n");
        recibo.append("=".repeat(50) + "\n");
        recibo.append(String.format("Pedido #: %d\n", pedido.getId()));
        recibo.append(String.format("Data: %s\n", sdf.format(new Date())));
        recibo.append("-".repeat(50) + "\n");
        recibo.append("ITENS:\n");
        
        for (var item : pedido.getItens()) {
            recibo.append(String.format("  %d x %s = R$ %.2f\n", 
                item.getQuantidade(), 
                item.getAlimento().getNome(), 
                item.getSubtotal()));
        }
        
        recibo.append("-".repeat(50) + "\n");
        recibo.append(String.format("TOTAL: R$ %.2f\n", pedido.getTotal()));
        recibo.append(String.format("Forma de Pagamento: %s\n", formaPagamento));
        
        if (pedido.getObservacoes() != null && !pedido.getObservacoes().isEmpty()) {
            recibo.append("Observações: ").append(pedido.getObservacoes()).append("\n");
        }
        
        recibo.append("=".repeat(50) + "\n");
        recibo.append("     Obrigado pela preferência!\n");
        recibo.append("=".repeat(50) + "\n");
        
        return recibo.toString();
    }
    
    public boolean processarPagamento(Pedido pedido, String formaPagamento) {
        System.out.println("\n💳 Processando pagamento...");
        System.out.println("Forma de pagamento: " + formaPagamento);
        System.out.println("Valor: R$ " + String.format("%.2f", pedido.getTotal()));
        
        // Simula processamento de pagamento
        try {
            Thread.sleep(1500);
            pedido.setStatus(StatusPedido.ENTREGUE);
            System.out.println("✅ Pagamento aprovado!");
            return true;
        } catch (InterruptedException e) {
            System.out.println("❌ Erro no processamento do pagamento!");
            return false;
        }
    }
}