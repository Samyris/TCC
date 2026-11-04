import java.util.HashMap;
import java.util.Map;

public class Estacionamento {
    private int totalVagas;
    private Map<Integer, Veiculo> vagas = new HashMap<>();

    public void configurarVagas(int total) {
        this.totalVagas = total;
        vagas.clear();
        System.out.println("Estacionamento configurado com " + total + " vagas.");
    }

    public void estacionar(int numeroVaga, Veiculo veiculo) {
        if (totalVagas == 0) {
            System.out.println("Configure o número de vagas primeiro.");
            return;
        }
        if (numeroVaga < 1 || numeroVaga > totalVagas) {
            System.out.println("Vaga inválida. Escolha entre 1 e " + totalVagas + ".");
            return;
        }
        if (vagas.containsKey(numeroVaga)) {
            System.out.println("Vaga " + numeroVaga + " já está ocupada por: " + vagas.get(numeroVaga));
            return;
        }
        vagas.put(numeroVaga, veiculo);
        System.out.println("Veículo " + veiculo + " estacionado na vaga " + numeroVaga + ".");
    }

    public void remover(int numeroVaga) {
        if (!vagas.containsKey(numeroVaga)) {
            System.out.println("Vaga " + numeroVaga + " está vazia.");
            return;
        }
        System.out.println("Veículo " + vagas.remove(numeroVaga) + " removido da vaga " + numeroVaga + ".");
    }

    public void vagasDisponiveis() {
        int disponiveis = totalVagas - vagas.size();
        System.out.println("Vagas disponíveis: " + disponiveis + "/" + totalVagas);
        for (int i = 1; i <= totalVagas; i++) {
            String status = vagas.containsKey(i) ? "OCUPADA - " + vagas.get(i) : "LIVRE";
            System.out.println("  Vaga " + i + ": " + status);
        }
    }
}
