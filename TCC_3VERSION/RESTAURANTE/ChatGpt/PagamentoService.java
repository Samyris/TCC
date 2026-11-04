public class PagamentoService {

    public void gerarRecibo(Pedido pedido) {
        System.out.println("\n===== RECIBO =====");
        System.out.println("Pedido: " + pedido.getId());

        pedido.getItens().forEach(item -> {
            System.out.println(item.getProduto().getNome() +
                    " x" + item.getQuantidade() +
                    " = R$ " + item.getSubtotal());
        });

        System.out.println("TOTAL: R$ " + pedido.calcularTotal());
        System.out.println("==================\n");
    }
}