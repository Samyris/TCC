
import java.util.Scanner;

public class SistemaEstacionamento {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Estacionamento estacionamento = new Estacionamento();
        
        System.out.println("===== SISTEMA DE GERENCIAMENTO DE ESTACIONAMENTO =====\n");
        
        while (true) {
            System.out.println("Escolha uma opção:");
            System.out.println("1 - Cadastrar quantidade de vagas");
            System.out.println("2 - Estacionar veículo");
            System.out.println("3 - Remover veículo");
            System.out.println("4 - Verificar vagas disponíveis");
            System.out.println("5 - Exibir status do estacionamento");
            System.out.println("6 - Listar veículos estacionados");
            System.out.println("0 - Sair");
            System.out.print("\nOpção: ");
            
            int opcao = scanner.nextInt();
            scanner.nextLine(); // Limpar buffer
            
            System.out.println();
            
            switch (opcao) {
                case 1:
                    System.out.print("Digite a quantidade de vagas: ");
                    int vagas = scanner.nextInt();
                    scanner.nextLine();
                    estacionamento.cadastrarVagas(vagas);
                    break;
                    
                case 2:
                    System.out.print("Digite a placa do veículo: ");
                    String placa = scanner.nextLine();
                    System.out.print("Digite o modelo do veículo: ");
                    String modelo = scanner.nextLine();
                    System.out.print("Digite a cor do veículo: ");
                    String cor = scanner.nextLine();
                    
                    Veiculo veiculo = new Veiculo(placa, modelo, cor);
                    estacionamento.estacionarVeiculo(veiculo);
                    break;
                    
                case 3:
                    System.out.print("Digite a placa do veículo a remover: ");
                    String placaRemover = scanner.nextLine();
                    estacionamento.removerVeiculo(placaRemover);
                    break;
                    
                case 4:
                    int disponiveis = estacionamento.vagasDisponiveis();
                    System.out.println("Vagas disponíveis: " + disponiveis);
                    break;
                    
                case 5:
                    estacionamento.exibirStatus();
                    break;
                    
                case 6:
                    estacionamento.listarVeiculos();
                    break;
                    
                case 0:
                    System.out.println("Encerrando sistema...");
                    scanner.close();
                    return;
                    
                default:
                    System.out.println("Opção inválida!");
            }
            
            System.out.println();
        }
    }
}