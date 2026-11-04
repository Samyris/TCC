import java.util.ArrayList;
import java.util.Scanner;

public class SistemaEstacionamento {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Informe a quantidade de vagas do estacionamento: ");
        int capacidade = scanner.nextInt();
        scanner.nextLine(); // consumir quebra de linha

        Estacionamento estacionamento = new Estacionamento(capacidade);

        int opcao;
        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1 - Estacionar veículo");
            System.out.println("2 - Remover veículo");
            System.out.println("3 - Verificar vagas disponíveis");
            System.out.println("4 - Listar veículos estacionados");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Digite a placa do veículo: ");
                    String placa = scanner.nextLine();
                    estacionamento.estacionar(new Veiculo(placa));
                    break;
                case 2:
                    System.out.print("Digite a placa do veículo a remover: ");
                    String placaRemover = scanner.nextLine();
                    estacionamento.remover(placaRemover);
                    break;
                case 3:
                    estacionamento.vagasDisponiveis();
                    break;
                case 4:
                    estacionamento.listarVeiculos();
                    break;
                case 0:
                    System.out.println("Encerrando sistema...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);

        scanner.close();
    }
}
