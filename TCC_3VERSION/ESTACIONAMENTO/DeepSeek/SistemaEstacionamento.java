import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.UUID;

// Classe que representa um veículo
class Veiculo {
    private String placa;
    private String modelo;
    private String cor;
    private LocalDateTime horaEntrada;
    private String ticketId;
    
    public Veiculo(String placa, String modelo, String cor) {
        this.placa = placa;
        this.modelo = modelo;
        this.cor = cor;
        this.horaEntrada = LocalDateTime.now();
        this.ticketId = gerarTicketId();
    }
    
    private String gerarTicketId() {
        return UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
    
    public String getPlaca() {
        return placa;
    }
    
    public String getModelo() {
        return modelo;
    }
    
    public String getCor() {
        return cor;
    }
    
    public LocalDateTime getHoraEntrada() {
        return horaEntrada;
    }
    
    public String getTicketId() {
        return ticketId;
    }
    
    public double calcularValor() {
        long minutosEstacionado = java.time.Duration.between(horaEntrada, LocalDateTime.now()).toMinutes();
        double valor = 0;
        
        if (minutosEstacionado <= 30) {
            valor = 5.0;
        } else if (minutosEstacionado <= 60) {
            valor = 8.0;
        } else {
            int horas = (int) Math.ceil(minutosEstacionado / 60.0);
            valor = horas * 5.0;
        }
        
        return valor;
    }
    
    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        return String.format("Ticket: %s | Placa: %s | Modelo: %s | Cor: %s | Entrada: %s",
                ticketId, placa, modelo, cor, horaEntrada.format(formatter));
    }
}

// Classe que gerencia o estacionamento
class Estacionamento {
    private int capacidadeTotal;
    private int vagasOcupadas;
    private Map<String, Veiculo> veiculosEstacionados;
    private Map<String, Double> historicoPagamentos;
    
    public Estacionamento() {
        this.capacidadeTotal = 0;
        this.vagasOcupadas = 0;
        this.veiculosEstacionados = new HashMap<>();
        this.historicoPagamentos = new HashMap<>();
    }
    
    public boolean cadastrarVagas(int quantidade) {
        if (quantidade <= 0) {
            System.out.println("Erro: A quantidade de vagas deve ser maior que zero!");
            return false;
        }
        
        if (vagasOcupadas > quantidade) {
            System.out.println("Erro: Não é possível reduzir a capacidade pois há " + 
                             vagasOcupadas + " veículos estacionados!");
            return false;
        }
        
        this.capacidadeTotal = quantidade;
        System.out.println("Capacidade do estacionamento atualizada para " + quantidade + " vagas!");
        return true;
    }
    
    public boolean estacionarVeiculo(Veiculo veiculo) {
        if (capacidadeTotal == 0) {
            System.out.println("Erro: Cadastre a quantidade de vagas primeiro!");
            return false;
        }
        
        if (vagasOcupadas >= capacidadeTotal) {
            System.out.println("Erro: Estacionamento lotado! Sem vagas disponíveis.");
            return false;
        }
        
        if (veiculosEstacionados.containsKey(veiculo.getPlaca())) {
            System.out.println("Erro: Veículo com placa " + veiculo.getPlaca() + " já está estacionado!");
            return false;
        }
        
        veiculosEstacionados.put(veiculo.getPlaca(), veiculo);
        vagasOcupadas++;
        System.out.println("\n=== VEÍCULO ESTACIONADO COM SUCESSO ===");
        System.out.println(veiculo);
        System.out.println("Vagas restantes: " + getVagasDisponiveis());
        return true;
    }
    
    public boolean removerVeiculo(String placa) {
        Veiculo veiculo = veiculosEstacionados.remove(placa);
        
        if (veiculo == null) {
            System.out.println("Erro: Veículo com placa " + placa + " não encontrado!");
            return false;
        }
        
        double valorPagar = veiculo.calcularValor();
        vagasOcupadas--;
        
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        System.out.println("\n=== NOTA FISCAL ===");
        System.out.println("Ticket: " + veiculo.getTicketId());
        System.out.println("Placa: " + veiculo.getPlaca());
        System.out.println("Modelo: " + veiculo.getModelo());
        System.out.println("Cor: " + veiculo.getCor());
        System.out.println("Horário de entrada: " + veiculo.getHoraEntrada().format(formatter));
        System.out.println("Horário de saída: " + LocalDateTime.now().format(formatter));
        System.out.printf("Valor a pagar: R$ %.2f\n", valorPagar);
        
        historicoPagamentos.put(veiculo.getTicketId(), valorPagar);
        
        System.out.println("\nVagas disponíveis agora: " + getVagasDisponiveis());
        return true;
    }
    
    public int getVagasDisponiveis() {
        return capacidadeTotal - vagasOcupadas;
    }
    
    public void exibirStatus() {
        System.out.println("\n=== STATUS DO ESTACIONAMENTO ===");
        System.out.println("Capacidade total: " + capacidadeTotal + " vagas");
        System.out.println("Vagas ocupadas: " + vagasOcupadas);
        System.out.println("Vagas disponíveis: " + getVagasDisponiveis());
    }
    
    public void listarVeiculosEstacionados() {
        if (veiculosEstacionados.isEmpty()) {
            System.out.println("Nenhum veículo estacionado no momento.");
            return;
        }
        
        System.out.println("\n=== VEÍCULOS ESTACIONADOS ===");
        for (Veiculo veiculo : veiculosEstacionados.values()) {
            System.out.println(veiculo);
        }
    }
    
    public void exibirHistorico() {
        if (historicoPagamentos.isEmpty()) {
            System.out.println("Nenhum histórico de pagamentos disponível.");
            return;
        }
        
        System.out.println("\n=== HISTÓRICO DE PAGAMENTOS ===");
        for (Map.Entry<String, Double> entry : historicoPagamentos.entrySet()) {
            System.out.printf("Ticket: %s - Valor pago: R$ %.2f\n", entry.getKey(), entry.getValue());
        }
        
        double totalArrecadado = historicoPagamentos.values().stream().mapToDouble(Double::doubleValue).sum();
        System.out.printf("\nTotal arrecadado: R$ %.2f\n", totalArrecadado);
    }
}

// Classe principal com o menu interativo
public class SistemaEstacionamento {
    private static Estacionamento estacionamento = new Estacionamento();
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE GERENCIAMENTO DE ESTACIONAMENTO ===\n");
        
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
                    verificarVagas();
                    break;
                case 5:
                    listarVeiculos();
                    break;
                case 6:
                    exibirHistorico();
                    break;
                case 7:
                    exibirStatusCompleto();
                    break;
                case 0:
                    System.out.println("\nSistema encerrado. Obrigado!");
                    break;
                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }
            
        } while (opcao != 0);
        
        scanner.close();
    }
    
    private static void exibirMenu() {
        System.out.println("\n" + "=".repeat(40));
        System.out.println("MENU PRINCIPAL");
        System.out.println("=".repeat(40));
        System.out.println("1 - Cadastrar quantidade de vagas");
        System.out.println("2 - Estacionar veículo");
        System.out.println("3 - Remover veículo estacionado");
        System.out.println("4 - Verificar vagas disponíveis");
        System.out.println("5 - Listar veículos estacionados");
        System.out.println("6 - Exibir histórico de pagamentos");
        System.out.println("7 - Status completo do estacionamento");
        System.out.println("0 - Sair");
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
        System.out.print("\nDigite a quantidade total de vagas: ");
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
        
        Veiculo veiculo = new Veiculo(placa, modelo, cor);
        estacionamento.estacionarVeiculo(veiculo);
    }
    
    private static void removerVeiculo() {
        System.out.println("\n=== REMOVER VEÍCULO ===");
        System.out.print("Digite a placa do veículo: ");
        String placa = scanner.nextLine().toUpperCase();
        estacionamento.removerVeiculo(placa);
    }
    
    private static void verificarVagas() {
        int vagasDisponiveis = estacionamento.getVagasDisponiveis();
        System.out.println("\n=== VAGAS DISPONÍVEIS ===");
        System.out.println("Vagas disponíveis: " + vagasDisponiveis);
        
        if (vagasDisponiveis == 0) {
            System.out.println("⚠️  Estacionamento lotado!");
        } else if (vagasDisponiveis <= 5) {
            System.out.println("⚠️  Atenção: poucas vagas disponíveis!");
        }
    }
    
    private static void listarVeiculos() {
        estacionamento.listarVeiculosEstacionados();
    }
    
    private static void exibirHistorico() {
        estacionamento.exibirHistorico();
    }
    
    private static void exibirStatusCompleto() {
        estacionamento.exibirStatus();
        System.out.println("\n" + "=".repeat(40));
        System.out.println("Taxas:");
        System.out.println("- Até 30 minutos: R$ 5,00");
        System.out.println("- Até 1 hora: R$ 8,00");
        System.out.println("- Demais horas: R$ 5,00 por hora (fracionado)");
    }
}