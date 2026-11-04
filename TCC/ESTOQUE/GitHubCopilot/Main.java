public class Main {
    public static void main(String[] args) {
        ArmazemService armazemService = new ArmazemService();
        ProdutoService produtoService = new ProdutoService();

        // Criar armazéns
        Armazem a1 = armazemService.criarArmazem("Central", "Contagem");
        Armazem a2 = armazemService.criarArmazem("Secundário", "Belo Horizonte");

        // Registrar produtos
        Produto p1 = produtoService.registrarProduto("Notebook", "Dell Inspiron", 3500.0, 10);
        Produto p2 = produtoService.registrarProduto("Mouse", "Logitech", 150.0, 50);

        // Exibir dados
        System.out.println("Armazéns:");
        armazemService.listarArmazens().forEach(System.out::println);

        System.out.println("\nProdutos:");
        produtoService.listarProdutos().forEach(System.out::println);
    }
}
