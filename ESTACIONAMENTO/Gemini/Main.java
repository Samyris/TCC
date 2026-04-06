import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Defina a capacidade inicial do estacionamento: ");
        int capacidade = scanner.nextInt();
        Estacionamento meuEstacionamento = new Estacionamento(capacidade);

        int opcao = 0;
        do {
            System.out.println("1. Estacionar | 2. Remover | 3. Ver Vagas | 4. Alterar Capacidade | 0. Sair");
            opcao = scanner.nextInt();
            scanner.nextLine(); // Limpar buffer

            switch (opcao) {
                case 1:
                    System.out.print("Placa: ");
                    String placa = scanner.nextLine();
                    System.out.print("Modelo: ");
                    String modelo = scanner.nextLine();
                    meuEstacionamento.estacionar(new Veiculo(placa, modelo));
                    break;
                case 2:
                    System.out.print("Informe a placa para sair: ");
                    String pSaida = scanner.nextLine();
                    meuEstacionamento.removerVeiculo(pSaida);
                    break;
                case 3:
                    meuEstacionamento.exibirStatus();
                    break;
                case 4:
                    System.out.print("Nova capacidade total: ");
                    int novaCap = scanner.nextInt();
                    meuEstacionamento.configurarVagas(novaCap);
                    break;
            }
        } while (opcao != 0);

        scanner.close();
    }
}