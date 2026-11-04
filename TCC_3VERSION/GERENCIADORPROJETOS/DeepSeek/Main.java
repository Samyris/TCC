import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GerenciadorService service = new GerenciadorService(scanner);
        int opcao;

        do {
            System.out.println("\n===== GERENCIADOR DE PROJETOS =====");
            System.out.println("1 - Criar quadro");
            System.out.println("2 - Listar quadros");
            System.out.println("3 - Atualizar quadro");
            System.out.println("4 - Excluir quadro");
            System.out.println("5 - Criar lista em quadro");
            System.out.println("6 - Listar listas de um quadro");
            System.out.println("7 - Atualizar lista");
            System.out.println("8 - Excluir lista");
            System.out.println("9 - Criar cartão");
            System.out.println("10 - Listar cartões de uma lista");
            System.out.println("11 - Atualizar cartão");
            System.out.println("12 - Excluir cartão");
            System.out.println("13 - Mover cartão entre listas");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");
            opcao = Integer.parseInt(scanner.nextLine());

            switch (opcao) {
                case 1 -> service.criarQuadro();
                case 2 -> service.listarQuadros();
                case 3 -> service.atualizarQuadro();
                case 4 -> service.excluirQuadro();
                case 5 -> service.criarLista();
                case 6 -> service.listarListas();
                case 7 -> service.atualizarLista();
                case 8 -> service.excluirLista();
                case 9 -> service.criarCartao();
                case 10 -> service.listarCartoes();
                case 11 -> service.atualizarCartao();
                case 12 -> service.excluirCartao();
                case 13 -> service.moverCartao();
                case 0 -> System.out.println("Saindo...");
                default -> System.out.println("Opção inválida!");
            }
            service.salvarDados();
        } while (opcao != 0);

        scanner.close();
    }
}