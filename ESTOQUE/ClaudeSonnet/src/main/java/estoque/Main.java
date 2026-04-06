package estoque;

import estoque.service.EstoqueService;
import estoque.ui.ArmazemUI;
import estoque.ui.MovimentacaoUI;
import estoque.ui.ProdutoUI;
import estoque.util.Console;
import estoque.util.Leitor;

public class Main {

    public static void main(String[] args) {
        EstoqueService service = new EstoqueService();
        carregarDadosDemo(service);

        ArmazemUI armazemUI = new ArmazemUI(service);
        ProdutoUI produtoUI = new ProdutoUI(service);
        MovimentacaoUI movimentacaoUI = new MovimentacaoUI(service);

        boolean rodando = true;
        while (rodando) {
            Console.banner();
            menuPrincipal();

            int op = Leitor.inteiro("Escolha uma opção:", 0, 3);
            switch (op) {
                case 1 -> armazemUI.menu();
                case 2 -> produtoUI.menu();
                case 3 -> movimentacaoUI.menu();
                case 0 -> {
                    Console.sucesso("Sistema encerrado. Até logo!");
                    rodando = false;
                }
            }
        }
    }

    private static void menuPrincipal() {
        System.out.println(Console.WHITE + "  Bem-vindo ao sistema de controle de estoque." + Console.RESET);
        System.out.println(Console.WHITE + "  Selecione um módulo para começar." + Console.RESET);
        System.out.println();
        Console.linhaDupla(60);
        System.out.println();
        System.out.println(Console.CYAN + "  [1]" + Console.WHITE + "  🏭  Gerenciar Armazéns");
        System.out.println(Console.CYAN + "  [2]" + Console.WHITE + "  📦  Gerenciar Produtos");
        System.out.println(Console.CYAN + "  [3]" + Console.WHITE + "  🔄  Movimentações de Estoque");
        System.out.println();
        System.out.println(Console.RED   + "  [0]" + Console.WHITE + "  🚪  Sair");
        System.out.println();
        Console.linhaDupla(60);
        System.out.println();
    }

    private static void carregarDadosDemo(EstoqueService service) {
        // Armazéns de demonstração
        service.criarArmazem("Armazém Central", "São Paulo - SP");
        service.criarArmazem("Depósito Norte", "Manaus - AM");
        service.criarArmazem("CD Sul", "Porto Alegre - RS");

        // Produtos de demonstração
        service.registrarProduto("Notebook Pro 15", "Notebook 15' Intel i7 16GB RAM", 4599.90);
        service.registrarProduto("Mouse Ergonômico", "Mouse sem fio ergonômico 2.4GHz", 189.90);
        service.registrarProduto("Teclado Mecânico", "Teclado mecânico RGB ABNT2", 349.90);
        service.registrarProduto("Monitor 27\" 4K", "Monitor 4K IPS 144Hz HDR", 2899.90);
        service.registrarProduto("Headset Gamer", "Headset 7.1 virtual surround USB", 459.90);

        // Movimentações iniciais
        service.registrarEntrada(1, 1, 20, "Estoque inicial - fornecedor TechCorp");
        service.registrarEntrada(1, 2, 50, "Estoque inicial");
        service.registrarEntrada(1, 3, 30, "Estoque inicial");
        service.registrarEntrada(2, 4, 15, "Estoque inicial");
        service.registrarEntrada(3, 5, 25, "Estoque inicial");
        service.transferirProduto(1, 2, 2, 10, "Reposição filial Norte");
        service.transferirProduto(1, 3, 3, 8, "Reposição filial Sul");
        service.registrarSaida(1, 1, 3, "Venda pedido #001");
        service.registrarSaida(2, 4, 2, "Venda pedido #002");
    }
}
