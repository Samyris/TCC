import java.util.ArrayList;
import java.util.Scanner;

class Estacionamento {
    private int capacidade;
    private ArrayList<Veiculo> vagas;

    public Estacionamento(int capacidade) {
        this.capacidade = capacidade;
        this.vagas = new ArrayList<>();
    }

    public boolean estacionar(Veiculo veiculo) {
        if (vagas.size() < capacidade) {
            vagas.add(veiculo);
            System.out.println("Veículo " + veiculo.getPlaca() + " estacionado com sucesso!");
            return true;
        } else {
            System.out.println("Estacionamento lotado!");
            return false;
        }
    }

    public boolean remover(String placa) {
        for (Veiculo v : vagas) {
            if (v.getPlaca().equalsIgnoreCase(placa)) {
                vagas.remove(v);
                System.out.println("Veículo " + placa + " removido com sucesso!");
                return true;
            }
        }
        System.out.println("Veículo não encontrado!");
        return false;
    }

    public void vagasDisponiveis() {
        System.out.println("Vagas disponíveis: " + (capacidade - vagas.size()));
    }

    public void listarVeiculos() {
        if (vagas.isEmpty()) {
            System.out.println("Nenhum veículo estacionado.");
        } else {
            System.out.println("Veículos estacionados:");
            for (Veiculo v : vagas) {
                System.out.println("- " + v.getPlaca());
            }
        }
    }
}