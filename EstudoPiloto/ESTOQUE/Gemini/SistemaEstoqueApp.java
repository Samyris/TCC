import java.util.Scanner;

public class SistemaEstoqueApp {
    public static void main(String[] args) {
        GerenciadorEstoque sistema = new GerenciadorEstoque();
        Scanner sc = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n--- SISTEMA DE ESTOQUE MULTI-ARMAZÉM ---");
            System.out.println("1. Novo Armazém | 2. Listar Armazéns | 3. Novo Produto");
            System.out.println("4. Entrada Estoque | 5. Transferência | 6. Relatório Geral | 0. Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine(); // Limpar buffer

            switch (opcao) {
                case 1:
                    System.out.print("Nome: "); String nomeA = sc.nextLine();
                    System.out.print("Local: "); String local = sc.nextLine();
                    sistema.criarArmazem(nomeA, local);
                    break;
                case 2:
                    sistema.listarArmazens();
                    break;
                case 3:
                    System.out.print("Nome Produto: "); String nomeP = sc.nextLine();
                    System.out.print("Preço: "); double preco = sc.nextDouble();
                    sistema.registrarProduto(nomeP, "", preco);
                    break;
                case 4:
                    System.out.print("ID Armazém: "); int idA = sc.nextInt();
                    System.out.print("ID Produto: "); int idP = sc.nextInt();
                    System.out.print("Quantidade: "); int qtd = sc.nextInt();
                    sistema.entrada(idA, idP, qtd);
                    break;
                case 5:
                    System.out.print("ID Origem: "); int ori = sc.nextInt();
                    System.out.print("ID Destino: "); int dest = sc.nextInt();
                    System.out.print("ID Produto: "); int prod = sc.nextInt();
                    System.out.print("Quantidade: "); int q = sc.nextInt();
                    sistema.transferencia(ori, dest, prod, q);
                    break;
                case 6:
                    sistema.listarArmazens();
                    sistema.listarProdutos();
                    break;
            }
        } while (opcao != 0);
    }
}