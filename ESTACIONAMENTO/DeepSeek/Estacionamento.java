import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.UUID;

class Estacionamento {
    private Map<String, Veiculo> vagas;
    private int capacidadeTotal;
    private double valorHora;
    private Map<String, Double> historicoPagamentos;
    
    public Estacionamento(int capacidadeTotal, double valorHora) {
        this.capacidadeTotal = capacidadeTotal;
        this.valorHora = valorHora;
        this.vagas = new HashMap<>();
        this.historicoPagamentos = new HashMap<>();
    }
    
    public int getVagasDisponiveis() {
        return capacidadeTotal - vagas.size();
    }
    
    public int getVagasOcupadas() {
        return vagas.size();
    }
    
    public int getCapacidadeTotal() {
        return capacidadeTotal;
    }
    
    public void setCapacidadeTotal(int novaCapacidade) {
        if (novaCapacidade < vagas.size()) {
            System.out.println("Erro: Não é possível reduzir a capacidade para menos que o número de veículos estacionados!");
            return;
        }
        this.capacidadeTotal = novaCapacidade;
        System.out.println("Capacidade do estacionamento alterada para " + novaCapacidade + " vagas.");
    }
    
    public void setValorHora(double novoValor) {
        this.valorHora = novoValor;
        System.out.println("Valor por hora alterado para R$ " + String.format("%.2f", novoValor));
    }
    
    public double getValorHora() {
        return valorHora;
    }
    
    public boolean estacionarVeiculo(Veiculo veiculo) {
        if (getVagasDisponiveis() <= 0) {
            System.out.println("Estacionamento lotado! Não há vagas disponíveis.");
            return false;
        }
        
        if (vagas.containsKey(veiculo.getPlaca())) {
            System.out.println("Veículo com placa " + veiculo.getPlaca() + " já está estacionado!");
            return false;
        }
        
        vagas.put(veiculo.getPlaca(), veiculo);
        System.out.println("Veículo estacionado com sucesso!");
        System.out.println("ID do estacionamento: " + veiculo.getIdEstacionamento());
        System.out.println("Horário de entrada: " + veiculo.getHoraEntrada().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")));
        return true;
    }
    
    public double removerVeiculo(String identificador) {
        Veiculo veiculo = null;
        String placaRemovida = null;
        
        // Verifica se o identificador é uma placa ou ID
        for (Map.Entry<String, Veiculo> entry : vagas.entrySet()) {
            if (entry.getKey().equals(identificador) || entry.getValue().getIdEstacionamento().equals(identificador)) {
                veiculo = entry.getValue();
                placaRemovida = entry.getKey();
                break;
            }
        }
        
        if (veiculo == null) {
            System.out.println("Veículo não encontrado!");
            return -1;
        }
        
        long minutosEstacionado = veiculo.calcularTempoEstacionado();
        double valorPagar = veiculo.calcularValor(valorHora);
        
        System.out.println("\n=== Dados do Estacionamento ===");
        System.out.println(veiculo);
        System.out.printf("Tempo estacionado: %d minutos (%.2f horas)%n", minutosEstacionado, minutosEstacionado / 60.0);
        System.out.printf("Valor a pagar: R$ %.2f%n", valorPagar);
        
        vagas.remove(placaRemovida);
        historicoPagamentos.put(veiculo.getPlaca() + " - " + veiculo.getHoraEntrada().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")), valorPagar);
        
        System.out.println("\nVeículo removido com sucesso!");
        System.out.printf("Vagas disponíveis: %d%n", getVagasDisponiveis());
        
        return valorPagar;
    }
    
    public void listarVeiculosEstacionados() {
        if (vagas.isEmpty()) {
            System.out.println("Nenhum veículo estacionado no momento.");
            return;
        }
        
        System.out.println("\n=== Veículos Estacionados ===");
        System.out.println("Total: " + vagas.size() + " veículo(s)");
        System.out.println("Vagas disponíveis: " + getVagasDisponiveis());
        System.out.println("Vagas ocupadas: " + getVagasOcupadas());
        System.out.println("----------------------------------------");
        
        for (Veiculo veiculo : vagas.values()) {
            System.out.println(veiculo);
            System.out.printf("Tempo estacionado: %d minutos%n", veiculo.calcularTempoEstacionado());
            System.out.println("----------------------------------------");
        }
    }
    
    public void exibirRelatorioFinanceiro() {
        if (historicoPagamentos.isEmpty()) {
            System.out.println("Nenhum pagamento registrado ainda.");
            return;
        }
        
        double totalArrecadado = 0;
        System.out.println("\n=== Histórico de Pagamentos ===");
        for (Map.Entry<String, Double> entry : historicoPagamentos.entrySet()) {
            System.out.printf("%s - R$ %.2f%n", entry.getKey(), entry.getValue());
            totalArrecadado += entry.getValue();
        }
        System.out.println("----------------------------------------");
        System.out.printf("Total arrecadado: R$ %.2f%n", totalArrecadado);
    }
    
    public void exibirStatus() {
        System.out.println("\n=== Status do Estacionamento ===");
        System.out.println("Capacidade total: " + capacidadeTotal + " vagas");
        System.out.println("Vagas ocupadas: " + getVagasOcupadas());
        System.out.println("Vagas disponíveis: " + getVagasDisponiveis());
        System.out.printf("Valor por hora: R$ %.2f%n", valorHora);
        System.out.println("Ocupação: " + String.format("%.1f", (getVagasOcupadas() * 100.0 / capacidadeTotal)) + "%");
    }
}