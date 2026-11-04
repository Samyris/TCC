
import java.util.ArrayList;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

class Estacionamento {
    private int totalVagas;
    private ArrayList<Veiculo> veiculos;

    public Estacionamento(int totalVagas) {
        this.totalVagas = totalVagas;
        this.veiculos = new ArrayList<>();
    }

    // Estacionar veículo
    public boolean estacionar(String placa) {
        if (veiculos.size() < totalVagas) {
            veiculos.add(new Veiculo(placa));
            System.out.println("✅ Veículo " + placa + " estacionado com sucesso!");
            return true;
        } else {
            System.out.println("❌ Estacionamento cheio!");
            return false;
        }
    }

    // Remover veículo
    public boolean remover(String placa) {
        for (Veiculo v : veiculos) {
            if (v.getPlaca().equalsIgnoreCase(placa)) {
                veiculos.remove(v);
                System.out.println("🚗 Veículo " + placa + " removido com sucesso!");
                return true;
            }
        }
        System.out.println("⚠️ Veículo não encontrado.");
        return false;
    }

    // Verificar vagas disponíveis
    public int vagasDisponiveis() {
        return totalVagas - veiculos.size();
    }

    // Cadastrar quantidade de vagas
    public void cadastrarVagas(int novasVagas) {
        if (novasVagas >= veiculos.size()) {
            this.totalVagas = novasVagas;
            System.out.println("📌 Capacidade atualizada para " + novasVagas + " vagas.");
        } else {
            System.out.println("⚠️ Não é possível reduzir para menos que os veículos já estacionados.");
        }
    }

    // Listar veículos estacionados
    public void listarVeiculos() {
        if (veiculos.isEmpty()) {
            System.out.println("🚙 Nenhum veículo estacionado.");
        } else {
            System.out.println("📋 Veículos estacionados:");
            for (Veiculo v : veiculos) {
                System.out.println("- " + v.getPlaca());
            }
        }
    }
}

