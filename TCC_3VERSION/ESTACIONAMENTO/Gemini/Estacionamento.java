import java.util.HashMap;
import java.util.Map;

public class Estacionamento {
    private int capacidadeTotal;
    private Map<String, Veiculo> vagas;

    public Estacionamento(int capacidadeTotal) {
        this.capacidadeTotal = capacidadeTotal;
        this.vagas = new HashMap<>();
    }

    // Alterar a capacidade do estacionamento
    public void setCapacidadeTotal(int novaCapacidade) {
        if (novaCapacidade < vagas.size()) {
            System.out.println("Erro: A nova capacidade é menor que o número de carros estacionados!");
        } else {
            this.capacidadeTotal = novaCapacidade;
            System.out.println("Capacidade atualizada para: " + novaCapacidade + " vagas.");
        }
    }

    public boolean estacionar(Veiculo veiculo) {
        if (vagas.size() < capacidadeTotal) {
            vagas.put(veiculo.getPlaca(), veiculo);
            System.out.println("Veículo " + veiculo.getPlaca() + " estacionado com sucesso!");
            return true;
        } else {
            System.out.println("Estacionamento lotado!");
            return false;
        }
    }

    public void removerVeiculo(String placa) {
        if (vagas.containsKey(placa)) {
            Veiculo removido = vagas.remove(placa);
            System.out.println("Veículo " + removido.getPlaca() + " retirado. Liberando vaga...");
        } else {
            System.out.println("Veículo com placa " + placa + " não encontrado.");
        }
    }

    public int getVagasDisponiveis() {
        return capacidadeTotal - vagas.size();
    }

    public void listarVeiculos() {
        if (vagas.isEmpty()) {
            System.out.println("O estacionamento está vazio.");
        } else {
            vagas.values().forEach(System.out::println);
        }
    }
}