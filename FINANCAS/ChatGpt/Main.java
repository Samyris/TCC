import java.time.LocalDate;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        FinancasService service = new FinancasService(new TransacaoRepository());

        int opcao;

        do {
            System.out.println("\n1 - Adicionar Receita");
            System.out.println("2 - Adicionar Despesa");
            System.out.println("3 - Atualizar");
            System.out.println("4 - Remover");
            System.out.println("5 - Ver Saldo");
            System.out.println("6 - Despesas por Categoria");
            System.out.println("7 - Receitas por Categoria");
            System.out.println("8 - Relatório");
            System.out.println("0 - Sair");

            opcao = sc.nextInt();

            switch (opcao) {

                case 1 -> {
                    System.out.print("Valor: ");
                    double valor = sc.nextDouble();
                    service.adicionarReceita(valor, LocalDate.now(), Categoria.OUTROS);
                }

                case 2 -> {
                    System.out.print("Valor: ");
                    double valor = sc.nextDouble();
                    service.adicionarDespesa(valor, LocalDate.now(), Categoria.OUTROS);
                }

                case 3 -> {
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    System.out.print("Novo valor: ");
                    double valor = sc.nextDouble();
                    service.atualizar(id, valor, LocalDate.now(), Categoria.OUTROS);
                }

                case 4 -> {
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    service.remover(id);
                }

                case 5 -> System.out.println("Saldo: " + service.calcularSaldo());

                case 6 -> service.despesasPorCategoria()
                        .forEach((cat, val) -> System.out.println(cat + ": " + val));

                case 7 -> service.receitasPorCategoria()
                        .forEach((cat, val) -> System.out.println(cat + ": " + val));

                case 8 -> Relatorio.gerar(service.listarTodas(), service.calcularSaldo());
            }

        } while (opcao != 0);

        sc.close();
    }
}