public class Main {
    public static void main(String[] args) {
        EstoqueManager sistema = new EstoqueManager();

        // 1. Criar Armazéns
        sistema.criarArmazem("Centro de Distribuição SP", "São Paulo - SP");
        sistema.criarArmazem("Filial Curitiba", "Curitiba - PR");

        // 2. Registrar Produtos (Entrada)
        Produto notebook = new Produto("Notebook Dell", "I7 16GB", 4500.0, 10);
        sistema.registrarEntrada("Centro de Distribuição SP", notebook);

        // 3. Visualizar
        System.out.println("--- Status Inicial ---");
        sistema.visualizarArmazens();

        // 4. Transferência
        sistema.transferirProduto("Centro de Distribuição SP", "Filial Curitiba", "Notebook Dell", 3);

        // 5. Resultado Final
        System.out.println("\n--- Após Transferência ---");
        sistema.visualizarArmazens();
        
        Armazem pr = sistema.buscarArmazem("Filial Curitiba");
        System.out.println("Produtos em Curitiba: " + pr.getProdutos());
    }
}