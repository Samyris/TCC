public class Main {
    public static void main(String[] args) {
        SistemaRestaurante sistema = new SistemaRestaurante();

        // 1. Cadastrar Alimentos
        sistema.cadastrarProduto("Hambúrguer", 25.00);
        sistema.cadastrarProduto("Batata Frita", 15.00);
        sistema.cadastrarProduto("Refrigerante", 7.00);

        // 2. Criar Pedido
        Pedido p1 = sistema.abrirPedido();
        p1.adicionarItem(sistema.getProdutoMenu("Hambúrguer"), 2);
        p1.adicionarItem(sistema.getProdutoMenu("Refrigerante"), 1);

        System.out.println("Pedido criado. Status: " + p1.getStatus());

        // 3. Integração Cozinha
        sistema.enviarParaCozinha(p1.getId());
        sistema.notificarPronto(p1.getId());

        // 4. Pagamento e Recibo
        sistema.gerarRecibo(p1.getId());
        
        System.out.println("Status Final: " + p1.getStatus());
    }
}