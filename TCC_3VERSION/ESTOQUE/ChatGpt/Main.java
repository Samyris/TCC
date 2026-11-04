import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ProdutoRepository produtoRepo = new ProdutoRepository();
        ArmazemRepository armazemRepo = new ArmazemRepository();
        EstoqueService service = new EstoqueService(produtoRepo, armazemRepo);

        int opcao;

        do {
            System.out.println("\n=== SISTEMA DE ESTOQUE ===");
            System.out.println("1 - Criar Armazém");
            System.out.println("2 - Listar Armazéns");
            System.out.println("3 - Criar Produto");
            System.out.println("4 - Listar Produtos");
            System.out.println("5 - Entrada");
            System.out.println("6 - Saída");
            System.out.println("7 - Transferência");
            System.out.println("0 - Sair");

            opcao = sc.nextInt();

            switch (opcao) {

                case 1:
                    sc.nextLine();
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();
                    System.out.print("Localização: ");
                    String loc = sc.nextLine();
                    armazemRepo.salvar(nome, loc);
                    break;

                case 2:
                    armazemRepo.listar().forEach(System.out::println);
                    break;

                case 3:
                    sc.nextLine();
                    System.out.print("Nome: ");
                    String pn = sc.nextLine();
                    System.out.print("Descrição: ");
                    String desc = sc.nextLine();
                    System.out.print("Preço: ");
                    double preco = sc.nextDouble();
                    produtoRepo.salvar(pn, desc, preco);
                    break;

                case 4:
                    produtoRepo.listar().forEach(System.out::println);
                    break;

                case 5:
                    System.out.print("Armazém ID: ");
                    int aId = sc.nextInt();
                    System.out.print("Produto ID: ");
                    int pId = sc.nextInt();
                    System.out.print("Qtd: ");
                    int qtd = sc.nextInt();
                    service.entrada(aId, pId, qtd);
                    break;

                case 6:
                    System.out.print("Armazém ID: ");
                    aId = sc.nextInt();
                    System.out.print("Produto ID: ");
                    pId = sc.nextInt();
                    System.out.print("Qtd: ");
                    qtd = sc.nextInt();
                    service.saida(aId, pId, qtd);
                    break;

                case 7:
                    System.out.print("Origem: ");
                    int origem = sc.nextInt();
                    System.out.print("Destino: ");
                    int destino = sc.nextInt();
                    System.out.print("Produto: ");
                    int prod = sc.nextInt();
                    System.out.print("Qtd: ");
                    int qt = sc.nextInt();
                    service.transferir(origem, destino, prod, qt);
                    break;
            }

        } while (opcao != 0);

        sc.close();
    }
}