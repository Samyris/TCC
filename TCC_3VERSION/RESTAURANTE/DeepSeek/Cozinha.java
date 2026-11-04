// Cozinha.java
import java.io.Serializable;
import java.util.*;

public class Cozinha implements Serializable {
    private static final long serialVersionUID = 1L;
    private Map<Integer, Pedido> pedidosRecebidos;
    private List<Pedido> pedidosEmPreparo;
    private List<Pedido> pedidosProntos;
    private List<Pedido> historicoPedidos;
    
    public Cozinha() {
        this.pedidosRecebidos = new HashMap<>();
        this.pedidosEmPreparo = new ArrayList<>();
        this.pedidosProntos = new ArrayList<>();
        this.historicoPedidos = new ArrayList<>();
    }
    
    public void receberPedido(Pedido pedido) {
        if (pedido.getStatus() == StatusPedido.PENDENTE) {
            pedidosRecebidos.put(pedido.getNumero(), pedido);
            pedido.setStatus(StatusPedido.RECEBIDO_COZINHA);
            System.out.println("Cozinha: Pedido #" + pedido.getNumero() + " recebido!");
        }
    }
    
    public void iniciarPreparo(int numeroPedido) {
        Pedido pedido = pedidosRecebidos.remove(numeroPedido);
        if (pedido != null) {
            pedidosEmPreparo.add(pedido);
            pedido.setStatus(StatusPedido.EM_PREPARO);
            System.out.println("Cozinha: Iniciando preparo do pedido #" + numeroPedido);
        } else {
            System.out.println("Pedido #" + numeroPedido + " não encontrado na cozinha");
        }
    }
    
    public void pedidoPronto(int numeroPedido) {
        Pedido pedido = null;
        for (Pedido p : pedidosEmPreparo) {
            if (p.getNumero() == numeroPedido) {
                pedido = p;
                break;
            }
        }
        
        if (pedido != null) {
            pedidosEmPreparo.remove(pedido);
            pedidosProntos.add(pedido);
            pedido.setStatus(StatusPedido.PRONTO);
            System.out.println("Cozinha: Pedido #" + numeroPedido + " está PRONTO!");
        } else {
            System.out.println("Pedido #" + numeroPedido + " não está em preparo");
        }
    }
    
    public void entregarPedido(int numeroPedido) {
        Pedido pedido = null;
        for (Pedido p : pedidosProntos) {
            if (p.getNumero() == numeroPedido) {
                pedido = p;
                break;
            }
        }
        
        if (pedido != null) {
            pedidosProntos.remove(pedido);
            historicoPedidos.add(pedido);
            pedido.setStatus(StatusPedido.ENTREGUE);
            System.out.println("Pedido #" + numeroPedido + " entregue ao cliente!");
        }
    }
    
    public void exibirPedidosCozinha() {
        System.out.println("\n=== STATUS DA COZINHA ===");
        System.out.println("\nPedidos Recebidos:");
        for (Pedido p : pedidosRecebidos.values()) {
            System.out.println("  #" + p.getNumero());
        }
        
        System.out.println("\nPedidos em Preparo:");
        for (Pedido p : pedidosEmPreparo) {
            System.out.println("  #" + p.getNumero());
        }
        
        System.out.println("\nPedidos Prontos:");
        for (Pedido p : pedidosProntos) {
            System.out.println("  #" + p.getNumero());
        }
    }
    
    public List<Pedido> getPedidosProntos() {
        return pedidosProntos;
    }
}