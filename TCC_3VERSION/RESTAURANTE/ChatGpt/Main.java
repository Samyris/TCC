
public class Main {
    public static void main(String[] args) {

        ProdutoService produtoService = new ProdutoService();
        PedidoService pedidoService = new PedidoService();
        CozinhaService cozinhaService = new CozinhaService();
        PagamentoService pagamentoService = new PagamentoService();

        // Cadastro de produtos
        produtoService.cadastrarProduto(new Produto(1, "Hamburguer", 20));
        produtoService.cadastrarProduto(new Produto(2, "Pizza", 35));
        produtoService.cadastrarProduto(new Produto(3, "Refrigerante", 8));

        // Criar pedido
        Pedido pedido = new Pedido(1);

        pedido.adicionarItem(new ItemPedido(produtoService.buscarPorId(1), 2));
        pedido.adicionarItem(new ItemPedido(produtoService.buscarPorId(3), 1));

        pedidoService.criarPedido(pedido);

        // Enviar para cozinha
        cozinhaService.receberPedido(pedido);
        cozinhaService.prepararPedido(pedido);
        cozinhaService.finalizarPedido(pedido);

        // Pagamento
        pagamentoService.gerarRecibo(pedido);

        // Atualizar status final
        pedidoService.atualizarStatus(1, StatusPedido.FINALIZADO);

        // Listar pedidos
        for (Pedido p : pedidoService.listarPedidos()) {
            System.out.println("Pedido " + p.getId() + " - Status: " + p.getStatus());
        }
    }
}