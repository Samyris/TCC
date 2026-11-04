
import java.util.HashMap;
import java.util.Map;

class Estacionamento {
    private int capacidadeTotal;
    private final Map<String, Veiculo> veiculos;

    public Estacionamento() {
        this.capacidadeTotal = 0;
        this.veiculos = new HashMap<>(); // Usamos Map para buscar e remover facilmente pela placa
    }

    // 1. Cadastrar a quantidade de vagas
    public void definirCapacidade(int capacidade) {
        if (capacidade < 0) {
            System.out.println("Erro: A capacidade não pode ser negativa.");
            return;
        }
        if (veiculos.size() > capacidade) {
            System.out.println("Erro: A nova capacidade é menor que o número de veículos já estacionados!");
            return;
        }
        this.capacidadeTotal = capacidade;
        System.out.println("Capacidade do estacionamento definida com sucesso para " + capacidade + " vagas.");
    }

    // 2. Estacionar um veículo
    public void estacionar(Veiculo v) {
        if (capacidadeTotal == 0) {
            System.out.println("Erro: Cadastre a quantidade de vagas primeiro!");
            return;
        }
        if (veiculos.size() >= capacidadeTotal) {
            System.out.println("Estacionamento lotado! Não há vagas disponíveis.");
            return;
        }
        if (veiculos.containsKey(v.getPlaca())) {
            System.out.println("Erro: Veículo com a placa " + v.getPlaca() + " já está no estacionamento.");
            return;
        }
        
        veiculos.put(v.getPlaca(), v);
        System.out.println("Veículo " + v.getModelo() + " (Placa: " + v.getPlaca() + ") estacionado com sucesso.");
    }

    // 3. Remover veículo estacionado
    public void removerVeiculo(String placa) {
        if (veiculos.containsKey(placa)) {
            Veiculo removido = veiculos.remove(placa);
            System.out.println("Veículo " + removido.getModelo() + " (Placa: " + placa + ") removido com sucesso.");
        } else {
            System.out.println("Erro: Veículo com a placa " + placa + " não encontrado no estacionamento.");
        }
    }

    // 4. Verificar a quantidade de vagas disponíveis
    public int vagasDisponiveis() {
        return capacidadeTotal - veiculos.size();
    }

    public void relatorioVagas() {
        System.out.println("\n--- Status do Estacionamento ---");
        System.out.println("Vagas totais: " + capacidadeTotal);
        System.out.println("Vagas ocupadas: " + veiculos.size());
        System.out.println("Vagas disponíveis: " + vagasDisponiveis());
        System.out.println("--------------------------------");
    }
}
