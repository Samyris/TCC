// PagamentoService.java
import java.util.*;

public class PagamentoService {
    private static int contadorRecibos = 0;
    private List<Recibo> recibos;
    
    public PagamentoService() {
        this.recibos = new ArrayList<>();
    }
    
    public Recibo processarPagamento(Pedido pedido, String metodoPagamento, boolean incluirTaxa) {
        double taxaServico = incluirTaxa ? 0.10 : 0;
        double total = pedido.calcularTotalComTaxa(taxaServico);
        
        Recibo recibo = new Recibo(++contadorRecibos, pedido.getNumero(), 
                                   pedido.getTotal(), taxaServico, total, metodoPagamento);
        recibos.add(recibo);
        
        System.out.println("Pagamento processado com sucesso!");
        recibo.imprimirRecibo();
        
        return recibo;
    }
    
    public void exibirRecibos() {
        if (recibos.isEmpty()) {
            System.out.println("Nenhum recibo gerado.");
            return;
        }
        
        System.out.println("\n=== HISTÓRICO DE RECIBOS ===");
        for (Recibo recibo : recibos) {
            recibo.imprimirRecibo();
        }
    }
}