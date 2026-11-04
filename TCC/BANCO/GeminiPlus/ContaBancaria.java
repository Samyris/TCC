public abstract class ContaBancaria {
    protected Cliente cliente;
    protected int numeroConta;
    protected double saldo;

    public ContaBancaria(Cliente cliente, int numeroConta) {
        this.cliente = cliente;
        this.numeroConta = numeroConta;
        this.saldo = 0.0;
    }

    public void depositar(double valor) {
        if (valor > 0) {
            this.saldo += valor;
            System.out.println("Depósito de R$" + valor + " realizado na conta " + numeroConta);
        } else {
            System.out.println("Valor de depósito inválido.");
        }
    }

    public boolean sacar(double valor) {
        if (valor > 0 && this.saldo >= valor) {
            this.saldo -= valor;
            System.out.println("Saque de R$" + valor + " realizado na conta " + numeroConta);
            return true;
        }
        System.out.println("Saldo insuficiente ou valor inválido para saque na conta " + numeroConta);
        return false;
    }

    public void consultarSaldo() {
        System.out.println("Saldo atual da conta " + numeroConta + " (" + cliente.getNome() + "): R$" + String.format("%.2f", saldo));
    }

    public int getNumeroConta() { return numeroConta; }
    public Cliente getCliente() { return cliente; }
    public double getSaldo() { return saldo; }
}