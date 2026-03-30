import java.util.HashMap;
import java.util.Map;

public class Estacionamento {
    private int capacidadeTotal;
    private Map<String, Veiculo> vagasOcupadas;

    public Estacionamento() {
        this.vagasOcupadas = new HashMap<>();
    }

    // Cadastrar a quantidade de vagas
    public void configurarCapacidade(int capacidade) {
        this.capacidadeTotal = capacidade;
        System.out.println("Sistema configurado com " + capacidade + " vagas.");
    }

    // Verificar vagas disponíveis
    public int getVagasDisponiveis() {
        return capacidadeTotal - vagasOcupadas.size();
    }

    // Estacionar veículo
    public boolean estacionar(Veiculo v) {
        if (getVagasDisponiveis() > 0) {
            vagasOcupadas.put(v.getPlaca(), v);
            System.out.println("Veículo " + v.getPlaca() + " estacionado com sucesso!");
            return true;
        } else {
            System.out.println("Erro: Não há vagas disponíveis.");
            return false;
        }
    }

    // Remover veículo
    public void removerVeiculo(String placa) {
        if (vagasOcupadas.containsKey(placa)) {
            vagasOcupadas.remove(placa);
            System.out.println("Veículo de placa " + placa + " retirado.");
        } else {
            System.out.println("Erro: Veículo não encontrado.");
        }
    }
}