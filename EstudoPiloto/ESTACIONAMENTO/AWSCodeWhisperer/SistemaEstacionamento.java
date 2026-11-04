import java.util.Scanner;

public class SistemaEstacionamento {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Estacionamento estacionamento = new Estacionamento();

        while (true) {
            System.out.println("\n=== Sistema de Gerenciamento de Estacionamento ===");
            System.out.println("1. Cadastrar quantidade de vagas");
            System.out.println("2. Estacionar veículo");
            System.out.println("3. Remover veículo");
            System.out.println("4. Verificar vagas disponíveis");
            System.out.println("5. Exibir status");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");

            int opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Digite a quantidade de vagas: ");
                    int vagas = scanner.nextInt();
                    estacionamento.cadastrarVagas(vagas);
                    break;
                case 2:
                    System.out.print("Digite a placa do veículo: ");
                    String placa = scanner.nextLine();
                    System.out.print("Digite o modelo do veículo: ");
                    String modelo = scanner.nextLine();
                    estacionamento.estacionarVeiculo(new Veiculo(placa, modelo));
                    break;
                case 3:
                    System.out.print("Digite a placa do veículo a remover: ");
                    String placaRemover = scanner.nextLine();
                    estacionamento.removerVeiculo(placaRemover);
                    break;
                case 4:
                    System.out.println("Vagas disponíveis: " + estacionamento.getVagasDisponiveis());
                    break;
                case 5:
                    estacionamento.exibirStatus();
                    break;
                case 0:
                    System.out.println("Encerrando sistema...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }
}
