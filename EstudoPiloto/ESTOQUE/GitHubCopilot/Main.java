public class Main {
    public static void main(String[] args) {
        SistemaEstoque sistema = new SistemaEstoque();

        sistema.criarArmazem(1, "Armazém Central", "Contagem");
        sistema.criarArmazem(2, "Armazém Secundário", "Belo Horizonte");

        sistema.registrarProduto(1, "Notebook", "Dell Inspiron", 3500.00, 10);

        sistema.entradaProduto(1, 1, 5);
        sistema.saidaProduto(1, 1, 2);
        sistema.transferenciaProduto(1, 1, 2, 3);

        sistema.visualizarArmazens();
        sistema.visualizarMovimentacoes();
    }
}
