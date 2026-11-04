import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Estacionamento estacionamento = new Estacionamento();

        int opcao;

        do {
            System.out.println("\n=== SISTEMA DE ESTACIONAMENTO ===");
            System.out.println("1 - Cadastrar vagas");
            System.out.println("2 - Estacionar veículo");
            System.out.println("3 - Remover veículo");
            System.out.println("4 - Ver vagas disponíveis");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {

                case 1:
                    System.out.print("Informe a quantidade de vagas: ");
                    int vagas = scanner.nextInt();
                    estacionamento.cadastrarVagas(vagas);
                    break;

                case 2:
                    System.out.print("Informe a placa do veículo: ");
                    String placa = scanner.nextLine();
                    estacionamento.estacionarVeiculo(placa);
                    break;

                case 3:
                    System.out.print("Informe a placa do veículo a remover: ");
                    String placaRemover = scanner.nextLine();
                    estacionamento.removerVeiculo(placaRemover);
                    break;

                case 4:
                    estacionamento.vagasDisponiveis();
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