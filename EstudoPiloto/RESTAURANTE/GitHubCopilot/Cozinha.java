public class Cozinha {
    public void receberPedido(Pedido pedido) {
        System.out.println("Pedido recebido na cozinha: " + pedido);
        pedido.atualizarStatus("Em preparo");
    }

    public void finalizarPedido(Pedido pedido) {
        pedido.atualizarStatus("Pronto");
        System.out.println("Pedido pronto: " + pedido);
    }
}
