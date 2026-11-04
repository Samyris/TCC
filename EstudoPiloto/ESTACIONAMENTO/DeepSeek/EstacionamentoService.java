import java.util.ArrayList;
import java.util.List;

public class EstacionamentoService {
    private List<Vaga> vagas;
    private int totalVagas;

    public EstacionamentoService() {
        this.vagas = new ArrayList<>();
        this.totalVagas = 0;
    }

    // Cadastrar quantidade de vagas
    public void cadastrarVagas(int quantidade) {
        if (quantidade <= 0) {
            System.out.println("Erro: A quantidade de vagas deve ser maior que zero!");
            return;
        }

        this.vagas.clear();
        this.totalVagas = quantidade;
        
        for (int i = 1; i <= quantidade; i++) {
            vagas.add(new Vaga(i));
        }
        
        System.out.println("Sistema configurado com " + quantidade + " vagas com sucesso!");
    }

    // Estacionar veículo
    public boolean estacionarVeiculo(String placa, String modelo, String cor) {
        if (totalVagas == 0) {
            System.out.println("Erro: O estacionamento não foi configurado! Cadastre o número de vagas primeiro.");
            return false;
        }

        // Verificar se veículo já está estacionado
        if (veiculoJaEstacionado(placa)) {
            System.out.println("Erro: Veículo com placa " + placa + " já está estacionado!");
            return false;
        }

        // Procurar vaga livre
        for (Vaga vaga : vagas) {
            if (!vaga.isOcupada()) {
                Veiculo veiculo = new Veiculo(placa, modelo, cor, vaga.getNumero());
                vaga.estacionarVeiculo(veiculo);
                System.out.println("Veículo estacionado com sucesso na vaga " + vaga.getNumero());
                System.out.println("Horário de entrada: " + veiculo.getHoraEntradaFormatada());
                return true;
            }
        }

        System.out.println("Erro: Não há vagas disponíveis no momento!");
        return false;
    }

    // Remover veículo
    public Veiculo removerVeiculo(String placa) {
        if (totalVagas == 0) {
            System.out.println("Erro: O estacionamento não foi configurado!");
            return null;
        }

        for (Vaga vaga : vagas) {
            if (vaga.isOcupada() && vaga.getVeiculo().getPlaca().equalsIgnoreCase(placa)) {
                Veiculo veiculoRemovido = vaga.removerVeiculo();
                System.out.println("Veículo removido com sucesso da vaga " + vaga.getNumero());
                System.out.println("Placa: " + veiculoRemovido.getPlaca());
                System.out.println("Modelo: " + veiculoRemovido.getModelo());
                System.out.println("Hora de entrada: " + veiculoRemovido.getHoraEntradaFormatada());
                System.out.println("Hora de saída: " + java.time.LocalDateTime.now().format(
                    java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")));
                return veiculoRemovido;
            }
        }

        System.out.println("Erro: Veículo com placa " + placa + " não encontrado!");
        return null;
    }

    // Verificar vagas disponíveis
    public int getVagasDisponiveis() {
        if (totalVagas == 0) {
            return 0;
        }

        int disponiveis = 0;
        for (Vaga vaga : vagas) {
            if (!vaga.isOcupada()) {
                disponiveis++;
            }
        }
        return disponiveis;
    }

    // Verificar se veículo já está estacionado
    private boolean veiculoJaEstacionado(String placa) {
        for (Vaga vaga : vagas) {
            if (vaga.isOcupada() && vaga.getVeiculo().getPlaca().equalsIgnoreCase(placa)) {
                return true;
            }
        }
        return false;
    }

    // Listar todos os veículos estacionados
    public void listarVeiculosEstacionados() {
        if (totalVagas == 0) {
            System.out.println("Estacionamento não configurado!");
            return;
        }

        System.out.println("\n=== VEÍCULOS ESTACIONADOS ===");
        boolean temVeiculos = false;
        
        for (Vaga vaga : vagas) {
            if (vaga.isOcupada()) {
                System.out.println(vaga.toString());
                temVeiculos = true;
            }
        }

        if (!temVeiculos) {
            System.out.println("Nenhum veículo estacionado no momento.");
        }
    }

    // Mostrar status completo do estacionamento
    public void mostrarStatusCompleto() {
        if (totalVagas == 0) {
            System.out.println("Estacionamento não configurado!");
            return;
        }

        System.out.println("\n=== STATUS DO ESTACIONAMENTO ===");
        System.out.println("Total de vagas: " + totalVagas);
        System.out.println("Vagas disponíveis: " + getVagasDisponiveis());
        System.out.println("Vagas ocupadas: " + (totalVagas - getVagasDisponiveis()));
        System.out.println("\nDetalhamento das vagas:");
        
        for (Vaga vaga : vagas) {
            System.out.println(vaga.toString());
        }
    }
}