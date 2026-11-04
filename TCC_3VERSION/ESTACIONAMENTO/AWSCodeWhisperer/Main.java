import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Estacionamento estacionamento = new Estacionamento();

        while (true) {
            System.out.println("\n=== ESTACIONAMENTO ===");
            System.out.println("1. Cadastrar vagas");
            System.out.println("2. Estacionar veículo");
            System.out.println("3. Remover veículo");
            System.out.println("4. Verificar vagas disponíveis");
            System.out.println("0. Sair");
            System.out.print("Opção: ");

            int opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Quantidade de vagas: ");
                    estacionamento.cadastrarVagas(sc.nextInt());
                    sc.nextLine();
                    break;
                case 2:
                    System.out.print("Número da vaga: ");
                    int vaga = sc.nextInt(); sc.nextLine();
                    System.out.print("Placa: ");
                    String placa = sc.nextLine();
                    System.out.print("Modelo: ");
                    String modelo = sc.nextLine();
                    estacionamento.estacionar(vaga, new Veiculo(placa, modelo));
                    break;
                case 3:
                    System.out.print("Número da vaga para remover: ");
                    estacionamento.remover(sc.nextInt());
                    sc.nextLine();
                    break;
                case 4:
                    estacionamento.vagasDisponiveis();
                    break;
                case 0:
                    System.out.println("Encerrando...");
                    sc.close();
                    return;
                default:
                    System.out.println("Opção inválida.");
            }
        }
    }
}
