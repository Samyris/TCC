import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.UUID;

public class SistemaEstacionamento {
    private static Scanner scanner = new Scanner(System.in);
    private static Estacionamento estacionamento;
    
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE GERENCIAMENTO DE ESTACIONAMENTO ===\n");
        
        // Configuração inicial
        System.out.print("Digite a quantidade total de vagas do estacionamento: ");
        int vagas = lerInteiro();
        
        System.out.print("Digite o valor por hora (R$): ");
        double valorHora = lerDouble();
        
        estacionamento = new Estacionamento(vagas, valorHora);
        
        System.out.println("\nEstacionamento configurado com sucesso!");
        System.out.println("Capacidade: " + vagas + " vagas");
        System.out.printf("Valor por hora: R$ %.2f%n\n", valorHora);
        
        // Menu principal
        while (true) {
            exibirMenu();
            int opcao = lerInteiro();
            
            switch (opcao) {
                case 1:
                    estacionarVeiculo();
                    break;
                case 2:
                    removerVeiculo();
                    break;
                case 3:
                    estacionamento.exibirStatus();
                    break;
                case 4:
                    estacionamento.listarVeiculosEstacionados();
                    break;
                case 5:
                    alterarConfiguracoes();
                    break;
                case 6:
                    estacionamento.exibirRelatorioFinanceiro();
                    break;
                case 0:
                    System.out.println("\nEncerrando o sistema...");
                    scanner.close();
                    System.exit(0);
                    break;
                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }
        }
    }
    
    private static void exibirMenu() {
        System.out.println("\n=== MENU PRINCIPAL ===");
        System.out.println("1 - Estacionar veículo");
        System.out.println("2 - Remover veículo");
        System.out.println("3 - Verificar vagas disponíveis");
        System.out.println("4 - Listar veículos estacionados");
        System.out.println("5 - Alterar configurações");
        System.out.println("6 - Relatório financeiro");
        System.out.println("0 - Sair");
        System.out.print("Escolha uma opção: ");
    }
    
    private static void estacionarVeiculo() {
        System.out.println("\n=== ESTACIONAR VEÍCULO ===");
        
        if (estacionamento.getVagasDisponiveis() <= 0) {
            System.out.println("Não há vagas disponíveis no momento!");
            return;
        }
        
        System.out.print("Digite a placa do veículo: ");
        String placa = scanner.nextLine().toUpperCase();
        
        System.out.print("Digite o modelo do veículo: ");
        String modelo = scanner.nextLine();
        
        System.out.print("Digite a cor do veículo: ");
        String cor = scanner.nextLine();
        
        Veiculo veiculo = new Veiculo(placa, modelo, cor);
        estacionamento.estacionarVeiculo(veiculo);
    }
    
    private static void removerVeiculo() {
        System.out.println("\n=== REMOVER VEÍCULO ===");
        
        if (estacionamento.getVagasOcupadas() == 0) {
            System.out.println("Não há veículos estacionados!");
            return;
        }
        
        System.out.print("Digite a placa ou ID do veículo: ");
        String identificador = scanner.nextLine();
        
        double valorPago = estacionamento.removerVeiculo(identificador);
        
        if (valorPago >= 0) {
            System.out.print("\nDeseja emitir recibo? (S/N): ");
            String opcao = scanner.nextLine().toUpperCase();
            if (opcao.equals("S")) {
                emitirRecibo(identificador, valorPago);
            }
        }
    }
    
    private static void emitirRecibo(String identificador, double valor) {
        System.out.println("\n=== RECIBO DE PAGAMENTO ===");
        System.out.println("Estacionamento: Sistema de Gerenciamento");
        System.out.println("Identificador do veículo: " + identificador);
        System.out.printf("Valor pago: R$ %.2f%n", valor);
        System.out.println("Data: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")));
        System.out.println("=========================");
    }
    
    private static void alterarConfiguracoes() {
        System.out.println("\n=== ALTERAR CONFIGURAÇÕES ===");
        System.out.println("1 - Alterar quantidade de vagas");
        System.out.println("2 - Alterar valor por hora");
        System.out.println("0 - Voltar");
        System.out.print("Escolha uma opção: ");
        
        int opcao = lerInteiro();
        
        switch (opcao) {
            case 1:
                System.out.print("Digite a nova quantidade de vagas: ");
                int novasVagas = lerInteiro();
                estacionamento.setCapacidadeTotal(novasVagas);
                break;
            case 2:
                System.out.print("Digite o novo valor por hora (R$): ");
                double novoValor = lerDouble();
                estacionamento.setValorHora(novoValor);
                break;
            case 0:
                break;
            default:
                System.out.println("Opção inválida!");
        }
    }
    
    private static int lerInteiro() {
        while (true) {
            try {
                int valor = Integer.parseInt(scanner.nextLine());
                if (valor < 0) {
                    System.out.print("Valor não pode ser negativo. Digite novamente: ");
                    continue;
                }
                return valor;
            } catch (NumberFormatException e) {
                System.out.print("Valor inválido! Digite um número inteiro: ");
            }
        }
    }
    
    private static double lerDouble() {
        while (true) {
            try {
                double valor = Double.parseDouble(scanner.nextLine());
                if (valor < 0) {
                    System.out.print("Valor não pode ser negativo. Digite novamente: ");
                    continue;
                }
                return valor;
            } catch (NumberFormatException e) {
                System.out.print("Valor inválido! Digite um número: ");
            }
        }
    }
}