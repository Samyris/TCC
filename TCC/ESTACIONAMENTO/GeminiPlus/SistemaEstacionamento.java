import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class SistemaEstacionamento {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Estacionamento estacionamento = new Estacionamento();
        int opcao;

        do {
            System.out.println("\n===== MENU DO ESTACIONAMENTO =====");
            System.out.println("1. Cadastrar/Alterar quantidade de vagas");
            System.out.println("2. Estacionar veículo");
            System.out.println("3. Remover veículo");
            System.out.println("4. Verificar vagas disponíveis");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");
            
            // Tratamento simples para evitar erro caso o usuário digite letras
            while (!scanner.hasNextInt()) {
                System.out.print("Entrada inválida. Digite um número: ");
                scanner.next();
            }
            opcao = scanner.nextInt();
            scanner.nextLine(); // Consumir a quebra de linha após o número

            switch (opcao) {
                case 1:
                    System.out.print("Digite a quantidade total de vagas do estacionamento: ");
                    int vagas = scanner.nextInt();
                    estacionamento.definirCapacidade(vagas);
                    break;
                case 2:
                    System.out.print("Digite a placa do veículo: ");
                    String placa = scanner.nextLine().toUpperCase();
                    System.out.print("Digite o modelo do veículo: ");
                    String modelo = scanner.nextLine();
                    estacionamento.estacionar(new Veiculo(placa, modelo));
                    break;
                case 3:
                    System.out.print("Digite a placa do veículo a ser removido: ");
                    String placaRemover = scanner.nextLine().toUpperCase();
                    estacionamento.removerVeiculo(placaRemover);
                    break;
                case 4:
                    estacionamento.relatorioVagas();
                    break;
                case 0:
                    System.out.println("Encerrando o sistema de estacionamento...");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        } while (opcao != 0);

        scanner.close();
    }
}