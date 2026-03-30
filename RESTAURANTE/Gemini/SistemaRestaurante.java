
import java.util.Arrays;

public class SistemaRestaurante {
    public static void main(String[] args) {
        RestauranteController sistema = new RestauranteController();

        // 1. Cadastro de Alimentos
        sistema.cadastrarProduto("Hambúrguer Artesanal", 35.00);
        sistema.cadastrarProduto("Batata Frita", 15.00);
        sistema.cadastrarProduto("Refrigerante", 8.00);

        // 2. Exibição e Criação de Pedido
        sistema.exibirCardapio();
        
        // Simulando a escolha dos itens 0 (Burger) e 2 (Refri)
        Pedido p1 = sistema.criarPedido(Arrays.asList(0, 2));

        // 3. Visualização
        sistema.listarPedidos();

        // 4. Integração Cozinha (Simulando o aviso de pronto)
        System.out.println("\n... Tempo passa ...");
        sistema.finalizarPreparo(p1.getId());

        // 5. Pagamento e Recibo
        sistema.processarPagamento(p1.getId());
        
        sistema.listarPedidos();
    }
}