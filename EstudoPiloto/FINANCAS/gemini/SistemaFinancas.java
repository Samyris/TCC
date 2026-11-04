import java.math.BigDecimal;
import java.util.Scanner;

public class SistemaFinancas {
    public static void main(String[] args) {
        GerenciadorFinanceiro gerenciador = new GerenciadorFinanceiro();
        Scanner scanner = new Scanner(System.in);
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n--- SISTEMA DE FINANÇAS PESSOAIS ---");
            System.out.println("1. Registrar Receita");
            System.out.println("2. Registrar Despesa");
            System.out.println("3. Ver Saldo Atual");
            System.out.println("4. Relatório por Categoria");
            System.out.println("5. Listar Tudo / Excluir");
            System.out.println("0. Sair");
            System.out.print("Escolha: ");
            opcao = scanner.nextInt();
            scanner.nextLine(); // Limpar buffer

            switch (opcao) {
                case 1, 2 -> {
                    boolean isReceita = (opcao == 1);
                    System.out.print("Descrição: "); String desc = scanner.nextLine();
                    System.out.print("Valor: "); BigDecimal val = scanner.nextBigDecimal();
                    scanner.nextLine();
                    System.out.print("Categoria: "); String cat = scanner.nextLine();
                    gerenciador.adicionar(desc, val, cat, isReceita);
                    System.out.println("Registrado com sucesso!");
                }
                case 3 -> System.out.println("Saldo Atual: R$ " + gerenciador.calcularSaldo());
                case 4 -> {
                    System.out.println("1. Receitas por Categoria | 2. Despesas por Categoria");
                    int sub = scanner.nextInt();
                    gerenciador.listarPorCategoria(sub == 1);
                }
                case 5 -> {
                    gerenciador.getTodas().forEach(System.out::println);
                    System.out.print("Deseja excluir algum ID? (0 para não): ");
                    int idExcluir = scanner.nextInt();
                    if (idExcluir != 0) gerenciador.excluir(idExcluir);
                }
            }
        }
    }
}