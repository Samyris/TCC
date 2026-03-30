
import java.util.Scanner;

public class Main {
    private static EstacionamentoService estacionamento = new EstacionamentoService();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao;
        
        do {
            exibirMenu();
            opcao = lerOpcao();
            
            switch (opcao) {
                case 1:
                    cadastrarVagas();
                    break;
                case 2:
                    estacionarVeiculo();
                    break;
                case 3:
                    removerVeiculo();
                    break;
                case 4:
                    verificarVagasDisponiveis();
                    break;
                case 5:
                    mostrarStatusCompleto();
                    break;
                case 6:
                    listarVeiculos();
                    break;
                case 0:
                    System.out.println("Encerrando o sistema...");
                    break;
                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }
            
            if (opcao != 0) {
                System.out.println("\nPressione Enter para continuar...");
                scanner.nextLine();
            }
            
        } while (opcao != 0);
        
        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println("\n=== SISTEMA DE ESTACIONAMENTO ===");
        System.out.println("1. Cadastrar número de vagas");
        System.out.println("2. Estacionar veículo");
        System.out.println("3. Remover veículo");
        System.out.println("4. Verificar vagas disponíveis");
        System.out.println("5. Status completo do estacionamento");
        System.out.println("6. Listar veículos estacionados");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");
    }

    private static int lerOpcao() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static void cadastrarVagas() {
        System.out.print("Digite o número total de vagas: ");
        try {
            int quantidade = Integer.parseInt(scanner.nextLine());
            estacionamento.cadastrarVagas(quantidade);
        } catch (NumberFormatException e) {
            System.out.println("Erro: Digite um número válido!");
        }
    }

    private static void estacionarVeiculo() {
        System.out.println("\n=== ESTACIONAR VEÍCULO ===");
        
        System.out.print("Digite a placa do veículo: ");
        String placa = scanner.nextLine().toUpperCase();
        
        System.out.print("Digite o modelo do veículo: ");
        String modelo = scanner.nextLine();
        
        System.out.print("Digite a cor do veículo: ");
        String cor = scanner.nextLine();
        
        estacionamento.estacionarVeiculo(placa, modelo, cor);
    }

    private static void removerVeiculo() {
        System.out.println("\n=== REMOVER VEÍCULO ===");
        
        System.out.print("Digite a placa do veículo a ser removido: ");
        String placa = scanner.nextLine().toUpperCase();
        
        Veiculo veiculoRemovido = estacionamento.removerVeiculo(placa);
        
        if (veiculoRemovido != null) {
            // Aqui você poderia calcular o valor a pagar baseado no tempo
            System.out.println("Veículo removido com sucesso!");
        }
    }

    private static void verificarVagasDisponiveis() {
        int disponiveis = estacionamento.getVagasDisponiveis();
        System.out.println("\n=== VAGAS DISPONÍVEIS ===");
        System.out.println("Vagas disponíveis: " + disponiveis);
    }

    private static void mostrarStatusCompleto() {
        estacionamento.mostrarStatusCompleto();
    }

    private static void listarVeiculos() {
        estacionamento.listarVeiculosEstacionados();
    }
}