public class MainRestaurante {
    public static void main(String[] args) {
        PedidoService service = new PedidoService();
        Cozinha cozinha = new Cozinha();

        var a1 = new Alimento(1, "Pizza", 40.0);
        Alimento a2 = new Alimento(2, "Suco", 8.0);

        Pedido pedido = service.criarPedido(1);
        pedido.adicionarItem(a1);
        pedido.adicionarItem(a2);

        System.out.println("=== Pedido Criado ===");
        System.out.println(pedido);

        cozinha.receberPedido(pedido);
        cozinha.finalizarPedido(pedido);

        Pagamento pagamento = new Pagamento(pedido, "Cartão de Crédito");
        pagamento.processarPagamento();

        System.out.println("=== Lista de Pedidos ===");
        service.listarPedidos();
    }
}
