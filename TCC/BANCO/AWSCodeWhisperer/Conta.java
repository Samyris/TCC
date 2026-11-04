public abstract class Conta {
    protected String titular;
    protected double saldo;

    public Conta(String titular, double saldoInicial) {
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    public void depositar(double valor) {
        if (valor > 0) saldo += valor;
    }

    public boolean sacar(double valor) {
        if (valor > 0 && valor <= saldo) {
            saldo -= valor;
            return true;
        }
        System.out.println("Saldo insuficiente ou valor inválido.");
        return false;
    }

    public double getSaldo() { return saldo; }
    public String getTitular() { return titular; }

    public abstract String getTipo();

    @Override
    public String toString() {
        return String.format("[%s] Titular: %s | Saldo: R$ %.2f", getTipo(), titular, saldo);
    }
}
