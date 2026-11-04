public class Main {
    public static void main(String[] args) {
        GerenciadorEstoque sistema = new GerenciadorEstoque();

        try {
            // 1. Criar Armazéns
            String idArmazemCentral = sistema.criarArmazem("Central SP", "São Paulo, SP");
            String idArmazemFilial = sistema.criarArmazem("Filial Sul", "Curitiba, PR");

            // 2. Visualizar Armazéns
            System.out.println("Armazéns Cadastrados: " + sistema.visualizarArmazens());

            // 3. Atualizar Armazém
            sistema.atualizarArmazem(idArmazemCentral, "Centro de Distribuição SP", "Guarulhos, SP");

            // 4. Registrar Produtos
            String idLaptop = sistema.registrarProduto("Laptop Dell", "Laptop Core i7 16GB", 4500.00);
            String idMouse = sistema.registrarProduto("Mouse Sem Fio", "Mouse Óptico Bluetooth", 150.00);

            // 5. Atualizar Produto
            sistema.atualizarProduto(idMouse, "Mouse Sem Fio Logitech", "Mouse Óptico Bluetooth", 180.00);

            // 6. Entrada de Produtos
            sistema.entradaProduto(idArmazemCentral, idLaptop, 50);
            sistema.entradaProduto(idArmazemCentral, idMouse, 200);
            
            sistema.relatorioEstoque();

            // 7. Saída de Produtos
            sistema.saidaProduto(idArmazemCentral, idLaptop, 5); // Vendeu 5 laptops

            // 8. Transferência de Produtos
            // Transferindo 20 laptops e 50 mouses da Central para a Filial Sul
            sistema.transferirProduto(idArmazemCentral, idArmazemFilial, idLaptop, 20);
            sistema.transferirProduto(idArmazemCentral, idArmazemFilial, idMouse, 50);

            sistema.relatorioEstoque();

            // Testando Regra de Negócio (Estoque Insuficiente)
            System.out.println("Tentando transferir mais do que existe:");
            // sistema.transferirProduto(idArmazemFilial, idArmazemCentral, idLaptop, 100); // Descomente para ver a Exceção

            // 9. Excluir Produto e Armazém
            String idTeclado = sistema.registrarProduto("Teclado", "Mecânico", 300.00);
            sistema.excluirProduto(idTeclado); // Produto excluído
            
            String idArmazemTemporario = sistema.criarArmazem("Temp", "Local");
            sistema.excluirArmazem(idArmazemTemporario); // Armazém excluído

        } catch (EstoqueException | RecursoNaoEncontradoException e) {
            System.err.println("Erro na operação: " + e.getMessage());
        }
    }
}