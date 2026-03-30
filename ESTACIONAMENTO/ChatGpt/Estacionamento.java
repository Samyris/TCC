import java.util.ArrayList;
import java.util.Scanner;

public class Estacionamento {

    private int totalVagas;
    private ArrayList<String> veiculos;

    public Estacionamento() {
        veiculos = new ArrayList<>();
    }

    public void cadastrarVagas(int quantidade) {
        totalVagas = quantidade;
        System.out.println("Total de vagas cadastradas: " + totalVagas);
    }

    public void estacionarVeiculo(String placa) {
        if (veiculos.size() < totalVagas) {
            veiculos.add(placa);
            System.out.println("Veículo " + placa + " estacionado com sucesso.");
        } else {
            System.out.println("Estacionamento lotado!");
        }
    }

    public void removerVeiculo(String placa) {
        if (veiculos.remove(placa)) {
            System.out.println("Veículo " + placa + " removido.");
        } else {
            System.out.println("Veículo não encontrado.");
        }
    }

    public void vagasDisponiveis() {
        int vagasLivres = totalVagas - veiculos.size();
        System.out.println("Vagas disponíveis: " + vagasLivres);
    }
}