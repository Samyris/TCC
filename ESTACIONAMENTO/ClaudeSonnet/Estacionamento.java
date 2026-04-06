import java.util.ArrayList;
import java.util.List;

public class Estacionamento {
    private String nome;
    private List<Vaga> vagas;
    private int capacidadeTotal;

    public Estacionamento(String nome) {
        this.nome = nome;
        this.vagas = new ArrayList<>();
        this.capacidadeTotal = 0;
    }

    // Cadastrar/redefinir quantidade de vagas
    public void configurarVagas(int quantidade) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("Quantidade deve ser maior que zero.");
        }
        // Preserva vagas ocupadas
        List<Vaga> vagasOcupadas = new ArrayList<>();
        for (Vaga v : vagas) {
            if (v.isOcupada()) vagasOcupadas.add(v);
        }

        if (quantidade < vagasOcupadas.size()) {
            throw new IllegalArgumentException(
                "Não é possível reduzir para " + quantidade + " vagas. " +
                vagasOcupadas.size() + " vagas estão ocupadas."
            );
        }

        vagas.clear();
        this.capacidadeTotal = quantidade;
        // Reinsere as vagas ocupadas primeiro
        int idx = 1;
        for (Vaga antiga : vagasOcupadas) {
            Vaga nova = new Vaga(idx++);
            nova.estacionar(antiga.getVeiculo());
            vagas.add(nova);
        }
        // Completa com vagas livres
        while (vagas.size() < quantidade) {
            vagas.add(new Vaga(idx++));
        }
    }

    // Estacionar veículo (retorna número da vaga)
    public int estacionarVeiculo(Veiculo veiculo) {
        // Verifica se a placa já está estacionada
        for (Vaga v : vagas) {
            if (v.isOcupada() && v.getVeiculo().getPlaca().equals(veiculo.getPlaca())) {
                throw new IllegalArgumentException(
                    "Veículo com placa " + veiculo.getPlaca() + " já está estacionado na vaga " + v.getNumero() + "."
                );
            }
        }
        for (Vaga v : vagas) {
            if (!v.isOcupada()) {
                v.estacionar(veiculo);
                return v.getNumero();
            }
        }
        throw new RuntimeException("Estacionamento lotado! Nenhuma vaga disponível.");
    }

    // Remover veículo pela placa (retorna a vaga liberada)
    public Vaga removerVeiculo(String placa) {
        String placaUpper = placa.toUpperCase();
        for (Vaga v : vagas) {
            if (v.isOcupada() && v.getVeiculo().getPlaca().equals(placaUpper)) {
                v.remover();
                return v;
            }
        }
        throw new RuntimeException("Veículo com placa " + placaUpper + " não encontrado.");
    }

    // Remover veículo pelo número da vaga
    public Vaga removerVeiculoPorVaga(int numeroVaga) {
        for (Vaga v : vagas) {
            if (v.getNumero() == numeroVaga) {
                if (!v.isOcupada()) {
                    throw new RuntimeException("Vaga " + numeroVaga + " já está livre.");
                }
                v.remover();
                return v;
            }
        }
        throw new RuntimeException("Vaga " + numeroVaga + " não existe.");
    }

    // Buscar veículo pela placa
    public Vaga buscarPorPlaca(String placa) {
        String placaUpper = placa.toUpperCase();
        for (Vaga v : vagas) {
            if (v.isOcupada() && v.getVeiculo().getPlaca().equals(placaUpper)) {
                return v;
            }
        }
        return null;
    }

    public int getVagasDisponiveis() {
        int count = 0;
        for (Vaga v : vagas) {
            if (!v.isOcupada()) count++;
        }
        return count;
    }

    public int getVagasOcupadas() {
        return capacidadeTotal - getVagasDisponiveis();
    }

    public int getCapacidadeTotal() { return capacidadeTotal; }
    public String getNome() { return nome; }
    public List<Vaga> getVagas() { return vagas; }

    public boolean estaConfigurado() { return capacidadeTotal > 0; }
}
