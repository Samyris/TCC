import java.util.HashMap;
import java.util.Map;

public class Estacionamento {

    private int capacidadeTotal;
    private Map<String, Veiculo> vagas;

    public Estacionamento(int capacidadeTotal) {
        this.capacidadeTotal = capacidadeTotal;
        this.vagas = new HashMap<>();
    }

    public boolean estacionar(Veiculo veiculo) {
        if (vagas.size() >= capacidadeTotal) {
            System.out.println("Estacionamento cheio!");
            return false;
        }

        if (vagas.containsKey(veiculo.getPlaca())) {
            System.out.println("Veículo já está estacionado!");
            return false;
        }

        vagas.put(veiculo.getPlaca(), veiculo);
        System.out.println("Veículo estacionado com sucesso!");
        return true;
    }

    public boolean remover(String placa) {
        if (!vagas.containsKey(placa)) {
            System.out.println("Veículo não encontrado!");
            return false;
        }

        vagas.remove(placa);
        System.out.println("Veículo removido com sucesso!");
        return true;
    }

    public int vagasDisponiveis() {
        return capacidadeTotal - vagas.size();
    }

    public void listarVeiculos() {
        if (vagas.isEmpty()) {
            System.out.println("Nenhum veículo estacionado.");
            return;
        }

        System.out.println("Veículos estacionados:");
        for (Veiculo v : vagas.values()) {
            System.out.println(v);
        }
    }
}