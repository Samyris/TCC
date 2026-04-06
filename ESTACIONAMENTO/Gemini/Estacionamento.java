import java.util.HashMap;
import java.util.Map;

public class Estacionamento {
    private int totalVagas;
    private Map<String, Veiculo> vagasOcupadas;

    public Estacionamento(int totalVagas) {
        this.totalVagas = totalVagas;
        this.vagasOcupadas = new HashMap<>();
    }

    // Cadastrar/Alterar quantidade de vagas
    public void configurarVagas(int novasVagas) {
        if (novasVagas < vagasOcupadas.size()) {
            System.out.println("Erro: O novo limite é menor que a quantidade de carros estacionados!");
        } else {
            this.totalVagas = novasVagas;
            System.out.println("Capacidade atualizada para: " + totalVagas + " vagas.");
        }
    }

    // Estacionar veículo
    public boolean estacionar(Veiculo veiculo) {
        if (vagasOcupadas.size() >= totalVagas) {
            System.out.println("Estacionamento lotado!");
            return false;
        }
        if (vagasOcupadas.containsKey(veiculo.getPlaca())) {
            System.out.println("Este veículo já está estacionado.");
            return false;
        }
        vagasOcupadas.put(veiculo.getPlaca(), veiculo);
        System.out.println("Veículo " + veiculo.getPlaca() + " estacionado com sucesso.");
        return true;
    }

    // Remover veículo
    public boolean removerVeiculo(String placa) {
        if (vagasOcupadas.containsKey(placa)) {
            vagasOcupadas.remove(placa);
            System.out.println("Veículo com placa " + placa + " removido.");
            return true;
        }
        System.out.println("Veículo não encontrado.");
        return false;
    }

    // Verificar vagas disponíveis
    public int getVagasDisponiveis() {
        return totalVagas - vagasOcupadas.size();
    }

    public void exibirStatus() {
        System.out.println("\n--- Status do Estacionamento ---");
        System.out.println("Vagas Totais: " + totalVagas);
        System.out.println("Vagas Ocupadas: " + vagasOcupadas.size());
        System.out.println("Vagas Livres: " + getVagasDisponiveis());
        System.out.println("--------------------------------\n");
    }
}