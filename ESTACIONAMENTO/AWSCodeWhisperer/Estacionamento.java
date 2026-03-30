import java.util.HashMap;
import java.util.Map;

public class Estacionamento {
    private int totalVagas;
    private Map<String, Veiculo> veiculos;

    public Estacionamento() {
        this.veiculos = new HashMap<>();
        this.totalVagas = 0;
    }

    public void cadastrarVagas(int quantidade) {
        this.totalVagas = quantidade;
        System.out.println("Total de vagas cadastradas: " + totalVagas);
    }

    public boolean estacionarVeiculo(Veiculo veiculo) {
        if (veiculos.size() >= totalVagas) {
            System.out.println("Estacionamento lotado!");
            return false;
        }
        if (veiculos.containsKey(veiculo.getPlaca())) {
            System.out.println("Veículo já estacionado!");
            return false;
        }
        veiculos.put(veiculo.getPlaca(), veiculo);
        System.out.println("Veículo estacionado: " + veiculo);
        return true;
    }

    public boolean removerVeiculo(String placa) {
        if (veiculos.remove(placa) != null) {
            System.out.println("Veículo removido: " + placa);
            return true;
        }
        System.out.println("Veículo não encontrado!");
        return false;
    }

    public int getVagasDisponiveis() {
        return totalVagas - veiculos.size();
    }

    public void exibirStatus() {
        System.out.println("\n--- Status do Estacionamento ---");
        System.out.println("Total de vagas: " + totalVagas);
        System.out.println("Vagas ocupadas: " + veiculos.size());
        System.out.println("Vagas disponíveis: " + getVagasDisponiveis());
    }
}
