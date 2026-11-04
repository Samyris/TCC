import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Defina a capacidade inicial do estacionamento: ");
        int cap = sc.nextInt();
        Estacionamento meuEstacionamento = new Estacionamento(cap);

        int opcao = 0;
        while (opcao != 5) {
            System.out.println("\n--- GESTÃO DE ESTACIONAMENTO ---");
            System.out.println("1. Estacionar Veículo");
            System.out.println("2. Remover Veículo (Sair)");
            System.out.println("3. Verificar Vagas Disponíveis");
            System.out.println("4. Alterar Capacidade Total");
            System.out.println("5. Sair do Sistema");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine(); // Limpar buffer

            switch (opcao) {
                case 1:
                    System.out.print("Digite o modelo: ");
                    String mod = sc.nextLine();
                    System.out.print("Digite a placa: ");
                    String placa = sc.nextLine();
                    meuEstacionamento.estacionar(new Veiculo(placa, mod));
                    break;
                case 2:
                    System.out.print("Digite a placa do veículo a sair: ");
                    String pSair = sc.nextLine();
                    meuEstacionamento.removerVeiculo(pSair);
                    break;
                case 3:
                    System.out.println("Vagas disponíveis: " + meuEstacionamento.getVagasDisponiveis());
                    break;
                case 4:
                    System.out.print("Digite a nova capacidade: ");
                    int novaCap = sc.nextInt();
                    meuEstacionamento.setCapacidadeTotal(novaCap);
                    break;
                case 5:
                    System.out.println("Encerrando sistema...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        }
        sc.close();
    }
}