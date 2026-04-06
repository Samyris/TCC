import java.io.FileWriter;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;

public class ReciboService {
    
    public void salvarReciboEmArquivo(Pedido pedido, String formaPagamento) {
        try {
            String nomeArquivo = "recibo_pedido_" + pedido.getId() + ".txt";
            FileWriter fw = new FileWriter(nomeArquivo);
            PrintWriter pw = new PrintWriter(fw);
            
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
            
            pw.println("=".repeat(50));
            pw.println("           RESTAURANTE DELÍCIA");
            pw.println("           RECIBO DE PAGAMENTO");
            pw.println("=".repeat(50));
            pw.println("Pedido #: " + pedido.getId());
            pw.println("Data: " + sdf.format(new java.util.Date()));
            pw.println("-".repeat(50));
            pw.println("ITENS:");
            
            for (var item : pedido.getItens()) {
                pw.printf("  %d x %s = R$ %.2f%n", 
                    item.getQuantidade(), 
                    item.getAlimento().getNome(), 
                    item.getSubtotal());
            }
            
            pw.println("-".repeat(50));
            pw.printf("TOTAL: R$ %.2f%n", pedido.getTotal());
            pw.printf("Forma de Pagamento: %s%n", formaPagamento);
            pw.println("=".repeat(50));
            pw.println("     Obrigado pela preferência!");
            pw.println("=".repeat(50));
            
            pw.close();
            System.out.println("📄 Recibo salvo em: " + nomeArquivo);
            
        } catch (Exception e) {
            System.out.println("Erro ao salvar recibo: " + e.getMessage());
        }
    }
}