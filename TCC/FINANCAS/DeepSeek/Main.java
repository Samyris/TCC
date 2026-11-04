import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        GerenciadorFinanceiro gerenciador = new GerenciadorFinanceiro();
        Scanner scanner = new Scanner(System.in);
        
        while (true) {
            exibirMenu();
            System.out.print("\nEscolha uma opção: ");
            int opcao = lerInt(scanner);
            
            switch (opcao) {
                case 1:
                    gerenciador.registrarReceita();
                    break;
                case 2:
                    gerenciador.registrarDespesa();
                    break;
                case 3:
                    gerenciador.atualizarReceita();
                    break;
                case 4:
                    gerenciador.atualizarDespesa();
                    break;
                case 5:
                    gerenciador.excluirReceita();
                    break;
                case 6:
                    gerenciador.excluirDespesa();
                    break;
                case 7:
                    gerenciador.visualizarSaldo();
                    break;
                case 8:
                    gerenciador.visualizarDespesasPorCategoria();
                    break;
                case 9:
                    gerenciador.visualizarReceitasPorCategoria();
                    break;
                case 10:
                    gerenciador.gerarRelatorioFinanceiro();
                    break;
                case 0:
                    System.out.println("\n👋 Obrigado por usar o sistema de finanças pessoais!");
                    System.out.println("Até logo!");
                    scanner.close();
                    System.exit(0);
                    break;
                default:
                    System.out.println("❌ Opção inválida! Tente novamente.");
            }
            
            System.out.println("\nPressione Enter para continuar...");
            scanner.nextLine();
        }
    }
    
    private static void exibirMenu() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("   SISTEMA DE FINANÇAS PESSOAIS");
        System.out.println("=".repeat(50));
        System.out.println("1. 📥 Registrar Receita");
        System.out.println("2. 📤 Registrar Despesa");
        System.out.println("3. ✏️  Atualizar Receita");
        System.out.println("4. ✏️  Atualizar Despesa");
        System.out.println("5. ❌ Excluir Receita");
        System.out.println("6. ❌ Excluir Despesa");
        System.out.println("7. 💰 Visualizar Saldo");
        System.out.println("8. 📊 Visualizar Despesas por Categoria");
        System.out.println("9. 📈 Visualizar Receitas por Categoria");
        System.out.println("10. 📄 Gerar Relatório Financeiro");
        System.out.println("0. 🚪 Sair");
        System.out.println("=".repeat(50));
    }
    
    private static int lerInt(Scanner scanner) {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("❌ Opção inválida! Digite um número: ");
            }
        }
    }
}