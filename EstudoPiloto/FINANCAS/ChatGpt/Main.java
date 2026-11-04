import java.time.LocalDate;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        FinanceManager manager = new FinanceManager();
        Scanner scanner = new Scanner(System.in);

        int opcao;

        do {

            System.out.println("\n=== SISTEMA FINANCEIRO ===");
            System.out.println("1 - Registrar Receita");
            System.out.println("2 - Registrar Despesa");
            System.out.println("3 - Atualizar Receita");
            System.out.println("4 - Atualizar Despesa");
            System.out.println("5 - Remover Receita");
            System.out.println("6 - Remover Despesa");
            System.out.println("7 - Ver Saldo");
            System.out.println("8 - Despesas por Categoria");
            System.out.println("9 - Receitas por Categoria");
            System.out.println("10 - Relatório");
            System.out.println("0 - Sair");

            opcao = scanner.nextInt();

            switch (opcao) {

                case 1:

                    System.out.print("Valor: ");
                    double valorR = scanner.nextDouble();

                    manager.adicionarReceita(valorR, LocalDate.now(), Categoria.OUTROS);
                    break;

                case 2:

                    System.out.print("Valor: ");
                    double valorD = scanner.nextDouble();

                    manager.adicionarDespesa(valorD, LocalDate.now(), Categoria.OUTROS);
                    break;

                case 3:

                    manager.listarReceitas();
                    System.out.print("ID da receita: ");
                    int idR = scanner.nextInt();

                    System.out.print("Novo valor: ");
                    double novoValorR = scanner.nextDouble();

                    manager.atualizarReceita(idR, novoValorR, LocalDate.now(), Categoria.OUTROS);
                    break;

                case 4:

                    manager.listarDespesas();
                    System.out.print("ID da despesa: ");
                    int idD = scanner.nextInt();

                    System.out.print("Novo valor: ");
                    double novoValorD = scanner.nextDouble();

                    manager.atualizarDespesa(idD, novoValorD, LocalDate.now(), Categoria.OUTROS);
                    break;

                case 5:

                    manager.listarReceitas();
                    System.out.print("ID: ");
                    manager.removerReceita(scanner.nextInt());
                    break;

                case 6:

                    manager.listarDespesas();
                    System.out.print("ID: ");
                    manager.removerDespesa(scanner.nextInt());
                    break;

                case 7:

                    System.out.println("Saldo Atual: " + manager.calcularSaldo());
                    break;

                case 8:

                    manager.despesasPorCategoria();
                    break;

                case 9:

                    manager.receitasPorCategoria();
                    break;

                case 10:

                    manager.gerarRelatorio();
                    break;
            }

        } while (opcao != 0);

        scanner.close();
    }
}