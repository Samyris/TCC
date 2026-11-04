public class Vaga {
    private int numero;
    private boolean ocupada;
    private Veiculo veiculo;

    public Vaga(int numero) {
        this.numero = numero;
        this.ocupada = false;
        this.veiculo = null;
    }

    public int getNumero() { return numero; }
    public boolean isOcupada() { return ocupada; }
    public Veiculo getVeiculo() { return veiculo; }

    public void ocupar(Veiculo veiculo) {
        this.veiculo = veiculo;
        this.ocupada = true;
    }

    public void liberar() {
        this.veiculo = null;
        this.ocupada = false;
    }

    @Override
    public String toString() {
        if (ocupada) {
            return String.format("Vaga %03d [OCUPADA] -> %s", numero, veiculo);
        }
        return String.format("Vaga %03d [LIVRE]", numero);
    }
}
