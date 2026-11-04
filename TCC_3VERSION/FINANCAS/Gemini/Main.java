import java.util.Scanner;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        GerenciadorFinanceiro gerenciador = new GerenciadorFinanceiro();
        Scanner sc = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("1. Registrar Receita  | 2. Registrar Despesa");
            System.out.println("3. Atualizar Registro | 4. Excluir Registro");
            System.out.println("5. Ver Saldo Atual    | 6. Filtrar por Categoria");
            System.out.println("7. Relatório Detalhado| 0. Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine(); 

            switch (opcao) {
                case 1, 2 -> {
                    String tipo = (opcao == 1) ? "Receita" : "Despesa";
                    System.out.print("Valor: ");
                    double v = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Categoria: ");
                    String cat = sc.nextLine();
                    gerenciador.adicionar(new Transacao(v, LocalDate.now(), cat, tipo));
                    System.out.println(tipo + " registrada!");
                }
                case 3 -> {
                    System.out.print("ID do registro a atualizar: ");
                    int id = sc.nextInt(); sc.nextLine();
                    Transacao t = gerenciador.buscarPorId(id);
                    if (t != null) {
                        System.out.print("Novo Valor: ");
                        t.setValor(sc.nextDouble()); sc.nextLine();
                        System.out.print("Nova Categoria: ");
                        t.setCategoria(sc.nextLine());
                        System.out.println("Registro atualizado!");
                    } else {
                        System.out.println("ID não encontrado.");
                    }
                }
                case 4 -> {
                    System.out.print("ID para excluir: ");
                    int id = sc.nextInt();
                    if (gerenciador.excluir(id)) System.out.println("Excluído com sucesso!");
                    else System.out.println("ID não encontrado.");
                }
                case 5 -> System.out.printf("Saldo Atual: R$ %.2f\n", gerenciador.calcularSaldo());
                case 6 -> {
                    System.out.print("Tipo (Receita/Despesa): ");
                    String tipo = sc.nextLine();
                    System.out.print("Categoria: ");
                    String cat = sc.nextLine();
                    gerenciador.filtrarPorCategoria(cat, tipo).forEach(System.out::println);
                }
                case 7 -> gerenciador.gerarRelatorioGeral();
            }
        } while (opcao != 0);
        sc.close();
    }
}