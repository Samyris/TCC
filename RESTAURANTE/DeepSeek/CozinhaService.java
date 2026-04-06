import java.util.Timer;
import java.util.TimerTask;

public class CozinhaService {
    private PedidoRepository pedidoRepository;
    
    public CozinhaService(PedidoRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }
    
    public void enviarParaCozinha(Pedido pedido) {
        if (pedido.getStatus() == StatusPedido.AGUARDANDO_CONFIRMACAO) {
            pedido.setStatus(StatusPedido.EM_PREPARO);
            pedidoRepository.atualizarStatus(pedido.getId(), StatusPedido.EM_PREPARO);
            System.out.println("✅ Pedido #" + pedido.getId() + " enviado para a cozinha!");
            
            // Simula o tempo de preparo
            simularPreparo(pedido);
        } else {
            System.out.println("❌ Pedido #" + pedido.getId() + " não pode ser enviado para cozinha (status: " + pedido.getStatus().getDescricao() + ")");
        }
    }
    
    private void simularPreparo(Pedido pedido) {
        // Calcula tempo baseado na quantidade de itens
        int tempoPreparo = 3000 + (pedido.getItens().size() * 2000); // 3-5 segundos por item
        
        Timer timer = new Timer();
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                comunicarPronto(pedido);
                timer.cancel();
            }
        }, tempoPreparo);
    }
    
    private void comunicarPronto(Pedido pedido) {
        if (pedido.getStatus() == StatusPedido.EM_PREPARO) {
            pedido.setStatus(StatusPedido.PRONTO);
            pedidoRepository.atualizarStatus(pedido.getId(), StatusPedido.PRONTO);
            System.out.println("🍽️ Pedido #" + pedido.getId() + está pronto para entrega!");
        }
    }
    
    public void atualizarStatusManual(int pedidoId, StatusPedido status) {
        Pedido pedido = pedidoRepository.buscarPorId(pedidoId);
        if (pedido != null) {
            StatusPedido statusAnterior = pedido.getStatus();
            pedido.setStatus(status);
            pedidoRepository.atualizarStatus(pedidoId, status);
            System.out.println("📝 Pedido #" + pedidoId + ": " + statusAnterior.getDescricao() + " → " + status.getDescricao());
        } else {
            System.out.println("❌ Pedido #" + pedidoId + " não encontrado!");
        }
    }
}