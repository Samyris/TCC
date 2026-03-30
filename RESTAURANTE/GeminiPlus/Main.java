public class Main {
    public static void main(String[] args) {
        Restaurante gourmet = new Restaurante();

        // 1. Cadastra itens
        gourmet.cadastrarAlimento("Hambúrguer", 35.00);
        gourmet.cadastrarAlimento("Batata Frita", 15.50);
        gourmet.cadastrarAlimento("Refrigerante", 7.00);

        // 2. Cliente faz pedido
        int meuPedido = gourmet.abrirPedido();
        gourmet.adicionarAoPedido(meuPedido, "Hambúrguer");
        gourmet.adicionarAoPedido(meuPedido, "Refrigerante");

        // 3. Integração com Cozinha
        gourmet.enviarParaCozinha(meuPedido);
        gourmet.notificarPronto(meuPedido);

        // 4. Pagamento
        gourmet.gerarRecibo(meuPedido);
    }
}