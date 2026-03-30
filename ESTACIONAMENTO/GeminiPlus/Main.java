import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Defina a capacidade inicial do estacionamento: ");
        int capacidade = scanner.nextInt();
        
        Estacionamento meuEstacionamento = new Estacionamento(capacidade);
        int opcao = 0;

        while (opcao != 5) {
            System.out.println("\n1. Estacionar Veículo\n2. Remover Veículo\n3. Ver Vagas Disponíveis\n4. Alterar Capacidade\n5. Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine(); // Limpar buffer

            switch (opcao) {
                case 1:
                    System.out.print("Digite a placa do veículo: ");
                    meuEstacionamento.estacionar(scanner.nextLine());
                    break;
                case 2:
                    System.out.print("Digite a placa para remover: ");
                    meuEstacionamento.remover(scanner.nextLine());
                    break;
                case 3:
                    meuEstacionamento.exibirStatus();
                    break;
                case 4:
                    System.out.print("Nova capacidade total: ");
                    meuEstacionamento.configurarVagas(scanner.nextInt());
                    break;
                case 5:
                    System.out.println("Encerrando sistema...");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        }
        scanner.close();
    }
}