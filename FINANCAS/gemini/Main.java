import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

// Main.java
public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static GerenciadorFinanceiro gerenciador = new GerenciadorFinanceiro();
    private static DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static void main(String[] args) {
        int opcao;
        do {
            System.out.println("\n=== SISTEMA DE FINANÇAS PESSOAIS ===");
            System.out.println("1. Registrar Receita");
            System.out.println("2. Registrar Despesa");
            System.out.println("3. Atualizar Transação");
            System.out.println("4. Excluir Transação");
            System.out.println("5. Ver Saldo Atual");
            System.out.println("6. Ver Receitas por Categoria");
            System.out.println("7. Ver Despesas por Categoria");
            System.out.println("8. Gerar Relatório Completo");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");
            
            opcao = scanner.nextInt();
            scanner.nextLine(); // Limpar o buffer

            switch (opcao) {
                case 1: processarCadastro(TipoTransacao.RECEITA); break;
                case 2: processarCadastro(TipoTransacao.DESPESA); break;
                case 3: processarAtualizacao(); break;
                case 4: processarExclusao(); break;
                case 5: 
                    System.out.printf("\nSeu Saldo Atual é: R$ %.2f\n", gerenciador.calcularSaldoAtual()); 
                    break;
                case 6: gerenciador.exibirTransacoesPorCategoria(TipoTransacao.RECEITA); break;
                case 7: gerenciador.exibirTransacoesPorCategoria(TipoTransacao.DESPESA); break;
                case 8: gerenciador.gerarRelatorioGeral(); break;
                case 0: System.out.println("Encerrando o sistema..."); break;
                default: System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
        
        scanner.close();
    }

    private static void processarCadastro(TipoTransacao tipo) {
        System.out.print("Descrição: ");
        String descricao = scanner.nextLine();
        
        System.out.print("Valor (ex: 1500.50): ");
        double valor = scanner.nextDouble();
        scanner.nextLine();
        
        System.out.print("Data (dd/MM/yyyy): ");
        LocalDate data = LocalDate.parse(scanner.nextLine(), formatter);
        
        System.out.print("Categoria: ");
        String categoria = scanner.nextLine();

        gerenciador.adicionarTransacao(descricao, valor, data, categoria, tipo);
    }

    private static void processarAtualizacao() {
        System.out.print("Informe o ID da transação que deseja atualizar: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Nova Descrição: ");
        String descricao = scanner.nextLine();
        
        System.out.print("Novo Valor: ");
        double valor = scanner.nextDouble();
        scanner.nextLine();
        
        System.out.print("Nova Data (dd/MM/yyyy): ");
        LocalDate data = LocalDate.parse(scanner.nextLine(), formatter);
        
        System.out.print("Nova Categoria: ");
        String categoria = scanner.nextLine();

        gerenciador.atualizarTransacao(id, descricao, valor, data, categoria);
    }

    private static void processarExclusao() {
        System.out.print("Informe o ID da transação que deseja excluir: ");
        int id = scanner.nextInt();
        gerenciador.excluirTransacao(id);
    }
}