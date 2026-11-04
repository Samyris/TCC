import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GerenciadorFinanceiro gerenciador = new GerenciadorFinanceiro();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        boolean executando = true;

        System.out.println("Bem-vindo ao Sistema de Finanças Pessoais!");

        while (executando) {
            System.out.println("\nEscolha uma opção:");
            System.out.println("1. Registrar Receita");
            System.out.println("2. Registrar Despesa");
            System.out.println("3. Atualizar Transação");
            System.out.println("4. Excluir Transação");
            System.out.println("5. Ver Saldo Atual");
            System.out.println("6. Ver Receitas por Categoria");
            System.out.println("7. Ver Despesas por Categoria");
            System.out.println("8. Gerar Relatório Detalhado");
            System.out.println("9. Sair");
            System.out.print("Opção: ");

            int opcao = scanner.nextInt();
            scanner.nextLine(); // Limpar o buffer

            try {
                switch (opcao) {
                    case 1:
                    case 2:
                        String tipo = (opcao == 1) ? "RECEITA" : "DESPESA";
                        System.out.print("Valor (Ex: 1500,00): ");
                        double valor = scanner.nextDouble();
                        scanner.nextLine();
                        System.out.print("Data (DD/MM/AAAA): ");
                        LocalDate data = LocalDate.parse(scanner.nextLine(), formatter);
                        System.out.print("Categoria: ");
                        String categoria = scanner.nextLine();
                        gerenciador.adicionarTransacao(tipo, valor, data, categoria);
                        break;
                    case 3:
                        System.out.print("ID da transação a ser atualizada: ");
                        int idAtualizar = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Novo Valor: ");
                        double novoValor = scanner.nextDouble();
                        scanner.nextLine();
                        System.out.print("Nova Data (DD/MM/AAAA): ");
                        LocalDate novaData = LocalDate.parse(scanner.nextLine(), formatter);
                        System.out.print("Nova Categoria: ");
                        String novaCategoria = scanner.nextLine();
                        gerenciador.atualizarTransacao(idAtualizar, novoValor, novaData, novaCategoria);
                        break;
                    case 4:
                        System.out.print("ID da transação a ser excluída: ");
                        int idExcluir = scanner.nextInt();
                        gerenciador.excluirTransacao(idExcluir);
                        break;
                    case 5:
                        System.out.printf("\nSaldo Atual: R$ %.2f\n", gerenciador.calcularSaldo());
                        break;
                    case 6:
                        gerenciador.exibirPorCategoria("RECEITA");
                        break;
                    case 7:
                        gerenciador.exibirPorCategoria("DESPESA");
                        break;
                    case 8:
                        gerenciador.gerarRelatorioDetalhado();
                        break;
                    case 9:
                        executando = false;
                        System.out.println("Saindo... Até logo!");
                        break;
                    default:
                        System.out.println("Opção inválida. Tente novamente.");
                }
            } catch (DateTimeParseException e) {
                System.out.println("Erro: Formato de data inválido. Use DD/MM/AAAA.");
            } catch (InputMismatchException e) {
                System.out.println("Erro: Entrada inválida. Verifique os números digitados (use vírgula para decimais).");
                scanner.nextLine(); // Limpar o scanner em caso de erro
            }
        }
        scanner.close();
    }
}