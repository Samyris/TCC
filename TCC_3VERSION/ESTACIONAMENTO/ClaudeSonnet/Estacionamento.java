import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Estacionamento {
    private String nome;
    private List<Vaga> vagas;

    public Estacionamento(String nome, int totalVagas) {
        this.nome = nome;
        this.vagas = new ArrayList<>();
        configurarVagas(totalVagas);
    }

    // ──────────────────────────────────────────────
    //  Configurar / redimensionar vagas
    // ──────────────────────────────────────────────

    public void configurarVagas(int totalVagas) {
        if (totalVagas <= 0) {
            throw new IllegalArgumentException("O número de vagas deve ser maior que zero.");
        }

        int vagasAtuais = vagas.size();

        if (totalVagas > vagasAtuais) {
            for (int i = vagasAtuais + 1; i <= totalVagas; i++) {
                vagas.add(new Vaga(i));
            }
            System.out.printf("  ✔  %d vaga(s) adicionada(s). Total: %d vagas.%n",
                totalVagas - vagasAtuais, vagas.size());

        } else if (totalVagas < vagasAtuais) {
            // Só remove vagas que estejam livres (do fim para o início)
            int removidas = 0;
            for (int i = vagas.size() - 1; i >= totalVagas; i--) {
                if (!vagas.get(i).isOcupada()) {
                    vagas.remove(i);
                    removidas++;
                } else {
                    System.out.printf("  ⚠  Vaga %03d está ocupada e não pode ser removida.%n",
                        vagas.get(i).getNumero());
                }
            }
            System.out.printf("  ✔  %d vaga(s) removida(s). Total: %d vagas.%n",
                removidas, vagas.size());

        } else {
            System.out.println("  ℹ  O número de vagas não foi alterado.");
        }
    }

    // ──────────────────────────────────────────────
    //  Estacionar
    // ──────────────────────────────────────────────

    public boolean estacionar(Veiculo veiculo) {
        // Verifica duplicata de placa
        Optional<Vaga> jaEstacionado = vagas.stream()
            .filter(v -> v.isOcupada() && v.getVeiculo().getPlaca().equals(veiculo.getPlaca()))
            .findFirst();

        if (jaEstacionado.isPresent()) {
            System.out.printf("  ✘  Veículo com placa %s já está estacionado na Vaga %03d.%n",
                veiculo.getPlaca(), jaEstacionado.get().getNumero());
            return false;
        }

        Optional<Vaga> vagaLivre = vagas.stream().filter(v -> !v.isOcupada()).findFirst();
        if (vagaLivre.isPresent()) {
            vagaLivre.get().ocupar(veiculo);
            System.out.printf("  ✔  Veículo %s estacionado na Vaga %03d.%n",
                veiculo.getPlaca(), vagaLivre.get().getNumero());
            return true;
        }

        System.out.println("  ✘  Estacionamento lotado! Nenhuma vaga disponível.");
        return false;
    }

    // ──────────────────────────────────────────────
    //  Remover
    // ──────────────────────────────────────────────

    public boolean remover(String placa) {
        String placaNorm = placa.toUpperCase().trim();
        Optional<Vaga> vagaOcupada = vagas.stream()
            .filter(v -> v.isOcupada() && v.getVeiculo().getPlaca().equals(placaNorm))
            .findFirst();

        if (vagaOcupada.isPresent()) {
            Vaga vaga = vagaOcupada.get();
            Veiculo veiculo = vaga.getVeiculo();
            vaga.liberar();
            System.out.printf("  ✔  Veículo %s (%s) removido da Vaga %03d.%n",
                veiculo.getPlaca(), veiculo.getModelo(), vaga.getNumero());
            return true;
        }

        System.out.printf("  ✘  Nenhum veículo com placa %s encontrado.%n", placaNorm);
        return false;
    }

    // ──────────────────────────────────────────────
    //  Consultas
    // ──────────────────────────────────────────────

    public int getTotalVagas()       { return vagas.size(); }
    public int getVagasOcupadas()    { return (int) vagas.stream().filter(Vaga::isOcupada).count(); }
    public int getVagasDisponiveis() { return getTotalVagas() - getVagasOcupadas(); }
    public String getNome()          { return nome; }

    public void listarVagas() {
        if (vagas.isEmpty()) {
            System.out.println("  ℹ  Nenhuma vaga cadastrada.");
            return;
        }
        System.out.println();
        for (Vaga v : vagas) {
            System.out.println("  " + v);
        }
        System.out.println();
    }

    public void listarVeiculos() {
        List<Vaga> ocupadas = vagas.stream().filter(Vaga::isOcupada).toList();
        if (ocupadas.isEmpty()) {
            System.out.println("  ℹ  Nenhum veículo estacionado.");
            return;
        }
        System.out.println();
        for (Vaga v : ocupadas) {
            System.out.printf("  Vaga %03d -> %s%n", v.getNumero(), v.getVeiculo());
        }
        System.out.println();
    }

    public void buscarPorPlaca(String placa) {
        String placaNorm = placa.toUpperCase().trim();
        Optional<Vaga> resultado = vagas.stream()
            .filter(v -> v.isOcupada() && v.getVeiculo().getPlaca().equals(placaNorm))
            .findFirst();

        if (resultado.isPresent()) {
            Vaga v = resultado.get();
            System.out.printf("  ✔  Encontrado na Vaga %03d -> %s%n", v.getNumero(), v.getVeiculo());
        } else {
            System.out.printf("  ✘  Placa %s não encontrada no estacionamento.%n", placaNorm);
        }
    }

    public void exibirResumo() {
        double pct = getTotalVagas() == 0 ? 0 : (getVagasOcupadas() * 100.0 / getTotalVagas());
        System.out.printf("  Total: %d  |  Ocupadas: %d  |  Livres: %d  |  Ocupação: %.1f%%%n",
            getTotalVagas(), getVagasOcupadas(), getVagasDisponiveis(), pct);
    }
}
