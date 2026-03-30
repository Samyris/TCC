public class Vaga {
    private int numero;
    private boolean ocupada;
    private Veiculo veiculo;

    public Vaga(int numero) {
        this.numero = numero;
        this.ocupada = false;
        this.veiculo = null;
    }

    public int getNumero() {
        return numero;
    }

    public boolean isOcupada() {
        return ocupada;
    }

    public Veiculo getVeiculo() {
        return veiculo;
    }

    public boolean estacionarVeiculo(Veiculo veiculo) {
        if (!ocupada) {
            this.veiculo = veiculo;
            this.ocupada = true;
            return true;
        }
        return false;
    }

    public Veiculo removerVeiculo() {
        if (ocupada) {
            Veiculo veiculoRemovido = this.veiculo;
            this.veiculo = null;
            this.ocupada = false;
            return veiculoRemovido;
        }
        return null;
    }

    @Override
    public String toString() {
        if (ocupada) {
            return String.format("Vaga %d: OCUPADA - %s", numero, veiculo.toString());
        } else {
            return String.format("Vaga %d: LIVRE", numero);
        }
    }
}