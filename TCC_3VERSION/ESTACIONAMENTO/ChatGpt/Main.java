import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Informe a quantidade de vagas: ");
        int capacidade = sc.nextInt();
        sc.nextLine();

        Estacionamento estacionamento = new Estacionamento(capacidade);

        int opcao;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1 - Estacionar veículo");
            System.out.println("2 - Remover veículo");
            System.out.println("3 - Ver vagas disponíveis");
            System.out.println("4 - Listar veículos");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Placa: ");
                    String placa = sc.nextLine();
                    System.out.print("Modelo: ");
                    String modelo = sc.nextLine();

                    Veiculo veiculo = new Veiculo(placa, modelo);
                    estacionamento.estacionar(veiculo);
                    break;

                case 2:
                    System.out.print("Placa do veículo: ");
                    String placaRemover = sc.nextLine();
                    estacionamento.remover(placaRemover);
                    break;

                case 3:
                    System.out.println("Vagas disponíveis: " + estacionamento.vagasDisponiveis());
                    break;

                case 4:
                    estacionamento.listarVeiculos();
                    break;

                case 0:
                    System.out.println("Encerrando...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        sc.close();
    }
}