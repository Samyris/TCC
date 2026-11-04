import java.util.ArrayList;
import java.util.List;

class Estacionamento {
    private int totalVagas;
    private List<String> vagasOcupadas;

    public Estacionamento(int totalVagas) {
        this.totalVagas = totalVagas;
        this.vagasOcupadas = new ArrayList<>();
    }

    // 1. Cadastrar/Alterar quantidade de vagas
    public void configurarVagas(int novaQuantidade) {
        if (novaQuantidade < vagasOcupadas.size()) {
            System.out.println("Erro: A nova quantidade é menor que o número de carros estacionados!");
        } else {
            this.totalVagas = novaQuantidade;
            System.out.println("Capacidade atualizada para: " + totalVagas + " vagas.");
        }
    }

    // 2. Estacionar um veículo
    public void estacionar(String placa) {
        if (vagasOcupadas.size() < totalVagas) {
            vagasOcupadas.add(placa);
            System.out.println("Veículo [" + placa + "] estacionado com sucesso.");
        } else {
            System.out.println("Lote cheio! Não há vagas disponíveis.");
        }
    }

    // 3. Remover veículo
    public void remover(String placa) {
        if (vagasOcupadas.remove(placa)) {
            System.out.println("Veículo [" + placa + "] removido. Vaga liberada.");
        } else {
            System.out.println("Veículo não encontrado.");
        }
    }

    // 4. Verificar vagas disponíveis
    public int getVagasDisponiveis() {
        return totalVagas - vagasOcupadas.size();
    }

    public void exibirStatus() {
        System.out.println("\n--- Status do Estacionamento ---");
        System.out.println("Total de Vagas: " + totalVagas);
        System.out.println("Vagas Ocupadas: " + vagasOcupadas.size());
        System.out.println("Vagas Livres: " + getVagasDisponiveis());
        System.out.println("--------------------------------");
    }
}