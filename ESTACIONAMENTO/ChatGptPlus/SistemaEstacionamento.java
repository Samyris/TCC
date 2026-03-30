
import java.util.Scanner;

public class SistemaEstacionamento {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Estacionamento estacionamento = new Estacionamento(5); // valor inicial de vagas

        while (true) {
            System.out.println("\n===== MENU ESTACIONAMENTO COPILOT =====");
            System.out.println("1 - Estacionar veículo");
            System.out.println("2 - Remover veículo");
            System.out.println("3 - Verificar vagas disponíveis");
            System.out.println("4 - Cadastrar quantidade de vagas");
            System.out.println("5 - Listar veículos estacionados");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            int opcao = sc.nextInt();
            sc.nextLine(); // limpar buffer

            switch (opcao) {
                case 1:
                    System.out.print("Digite a placa do veículo: ");
                    String placaEstacionar = sc.nextLine();
                    estacionamento.estacionar(placaEstacionar);
                    break;
                case 2:
                    System.out.print("Digite a placa do veículo: ");
                    String placaRemover = sc.nextLine();
                    estacionamento.remover(placaRemover);
                    break;
                case 3:
                    System.out.println("📊 Vagas disponíveis: " + estacionamento.vagasDisponiveis());
                    break;
                case 4:
                    System.out.print("Digite a nova quantidade de vagas: ");
                    int novasVagas = sc.nextInt();
                    estacionamento.cadastrarVagas(novasVagas);
                    break;
                case 5:
                    estacionamento.listarVeiculos();
                    break;
                case 0:
                    System.out.println("👋 Encerrando o sistema...");
                    sc.close();
                    return;
                default:
                    System.out.println("⚠️ Opção inválida!");
            }
        }
    }
}


