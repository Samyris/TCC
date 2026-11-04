public class CozinhaService {

    public void receberPedido(Pedido pedido) {
        pedido.setStatus(StatusPedido.ENVIADO_COZINHA);
        System.out.println("Pedido " + pedido.getId() + " enviado para cozinha.");
    }

    public void prepararPedido(Pedido pedido) {
        pedido.setStatus(StatusPedido.EM_PREPARO);
        System.out.println("Pedido " + pedido.getId() + " em preparo.");
    }

    public void finalizarPedido(Pedido pedido) {
        pedido.setStatus(StatusPedido.PRONTO);
        System.out.println("Pedido " + pedido.getId() + " pronto!");
    }
}