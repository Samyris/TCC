import java.util.HashMap;
import java.util.Map;

class Estacionamento {
    private int totalVagas;
    private Map<String, Veiculo> veiculosEstacionados;
    
    public Estacionamento() {
        this.totalVagas = 0;
        this.veiculosEstacionados = new HashMap<>();
    }
    
    // Cadastrar quantidade de vagas
    public void cadastrarVagas(int quantidade) {
        if (quantidade < veiculosEstacionados.size()) {
            System.out.println("Erro: Não é possível reduzir as vagas abaixo da quantidade de veículos estacionados!");
            System.out.println("Veículos estacionados: " + veiculosEstacionados.size());
        } else {
            this.totalVagas = quantidade;
            System.out.println("Total de vagas cadastradas: " + totalVagas);
        }
    }
    
    // Estacionar um veículo
    public boolean estacionarVeiculo(Veiculo veiculo) {
        if (veiculosEstacionados.size() >= totalVagas) {
            System.out.println("Estacionamento lotado! Não há vagas disponíveis.");
            return false;
        }
        
        if (veiculosEstacionados.containsKey(veiculo.getPlaca())) {
            System.out.println("Veículo com placa " + veiculo.getPlaca() + " já está estacionado!");
            return false;
        }
        
        veiculosEstacionados.put(veiculo.getPlaca(), veiculo);
        System.out.println("Veículo estacionado com sucesso!");
        System.out.println(veiculo);
        return true;
    }
    
    // Remover veículo estacionado
    public boolean removerVeiculo(String placa) {
        if (!veiculosEstacionados.containsKey(placa)) {
            System.out.println("Veículo com placa " + placa + " não encontrado!");
            return false;
        }
        
        Veiculo removido = veiculosEstacionados.remove(placa);
        System.out.println("Veículo removido com sucesso!");
        System.out.println(removido);
        return true;
    }
    
    // Verificar quantidade de vagas disponíveis
    public int vagasDisponiveis() {
        return totalVagas - veiculosEstacionados.size();
    }
    
    // Exibir status do estacionamento
    public void exibirStatus() {
        System.out.println("\n===== STATUS DO ESTACIONAMENTO =====");
        System.out.println("Total de vagas: " + totalVagas);
        System.out.println("Vagas ocupadas: " + veiculosEstacionados.size());
        System.out.println("Vagas disponíveis: " + vagasDisponiveis());
        System.out.println("====================================\n");
    }
    
    // Listar todos os veículos estacionados
    public void listarVeiculos() {
        if (veiculosEstacionados.isEmpty()) {
            System.out.println("Nenhum veículo estacionado.");
            return;
        }
        
        System.out.println("\n===== VEÍCULOS ESTACIONADOS =====");
        for (Veiculo v : veiculosEstacionados.values()) {
            System.out.println(v);
        }
        System.out.println("=================================\n");
    }
}
