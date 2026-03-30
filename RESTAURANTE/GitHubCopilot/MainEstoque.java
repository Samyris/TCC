public class MainEstoque {
    public static void main(String[] args) {
        EstoqueService service = new EstoqueService();

        Armazem a1 = new Armazem(1, "Central", "Belo Horizonte");
        Armazem a2 = new Armazem(2, "Filial", "Contagem");

        service.criarArmazem(a1);
        service.criarArmazem(a2);

        Produto p1 = new Produto(1, "Arroz", "Pacote 5kg", 25.0, 100);
        Produto p2 = new Produto(2, "Feijão", "Pacote 1kg", 8.0, 200);

        service.registrarProduto(p1);
        service.registrarProduto(p2);

        System.out.println("=== Armazéns ===");
        service.listarArmazens();

        System.out.println("=== Produtos ===");
        service.listarProdutos();
    }
}
