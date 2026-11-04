
import java.util.HashMap;
import java.util.Map;

class Estacionamento {
    private int capacidade;
    private Map<String, Veiculo> vagas;

    public Estacionamento(int capacidade) {
        this.capacidade = capacidade;
        this.vagas = new HashMap<>();
    }

    // Estacionar veículo
    public void estacionar(Veiculo veiculo) {
        if (vagas.size() >= capacidade) {
            System.out.println("❌ Estacionamento lotado!");
            return;
        }

        if (vagas.containsKey(veiculo.getPlaca())) {
            System.out.println("⚠️ Veículo já está estacionado!");
            return;
        }

        vagas.put(veiculo.getPlaca(), veiculo);
        System.out.println("✅ Veículo estacionado com sucesso!");
    }

    // Remover veículo
    public void remover(String placa) {
        if (!vagas.containsKey(placa)) {
            System.out.println("❌ Veículo não encontrado!");
            return;
        }

        vagas.remove(placa);
        System.out.println("✅ Veículo removido com sucesso!");
    }

    // Verificar vagas disponíveis
    public int vagasDisponiveis() {
        return capacidade - vagas.size();
    }

    // Exibir status
    public void exibirStatus() {
        System.out.println("\n📊 STATUS DO ESTACIONAMENTO");
        System.out.println("Capacidade total: " + capacidade);
        System.out.println("Ocupadas: " + vagas.size());
        System.out.println("Disponíveis: " + vagasDisponiveis());

        if (vagas.isEmpty()) {
            System.out.println("Nenhum veículo estacionado.");
        } else {
            System.out.println("\n🚗 Veículos estacionados:");
            for (Veiculo v : vagas.values()) {
                System.out.println(v);
            }
        }
    }
}
