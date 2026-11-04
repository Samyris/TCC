public class Cozinha {

    public void enviarPedido(Pedido pedido) {
        if (pedido.getStatus() != Pedido.Status.AGUARDANDO) {
            System.out.println("Pedido #" + pedido.getId() + " não está aguardando envio.");
            return;
        }
        pedido.setStatus(Pedido.Status.NA_COZINHA);
        System.out.println("Pedido #" + pedido.getId() + " enviado para a cozinha.");
    }

    public void marcarPronto(Pedido pedido) {
        if (pedido.getStatus() != Pedido.Status.NA_COZINHA) {
            System.out.println("Pedido #" + pedido.getId() + " não está na cozinha.");
            return;
        }
        pedido.setStatus(Pedido.Status.PRONTO);
        System.out.println("Pedido #" + pedido.getId() + " está PRONTO para entrega!");
    }
}
