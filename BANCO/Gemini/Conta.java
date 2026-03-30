abstract class Conta {
    protected double saldo;
    protected Cliente titular;

    public Conta(Cliente titular) {
        this.titular = titular;
        this.saldo = 0.0;
    }

    public void depositar(double valor) {
        if (valor > 0) saldo += valor;
    }

    public abstract boolean sacar(double valor);

    public double getSaldo() { return saldo; }
    public Cliente getTitular() { return titular; }
}