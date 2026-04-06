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

    public boolean estacionar(Veiculo v) {
        if (!ocupada) {
            this.veiculo = v;
            this.ocupada = true;
            return true;
        }
        return false;
    }

    public Veiculo remover() {
        if (ocupada) {
            Veiculo v = this.veiculo;
            this.veiculo = null;
            this.ocupada = false;
            return v;
        }
        return null;
    }

    @Override
    public String toString() {
        if (ocupada) {
            return String.format("[%3d] OCUPADA  | %s", numero, veiculo);
        } else {
            return String.format("[%3d] LIVRE    | ---", numero);
        }
    }
}
