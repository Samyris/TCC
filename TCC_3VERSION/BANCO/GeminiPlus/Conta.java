public abstract class Conta {
    protected String numero;
    protected Cliente cliente;
    protected double saldo;

    public Conta(String numero, Cliente cliente) {
        this.numero = numero;
        this.cliente = cliente;
        this.saldo = 0.0;
    }

    public boolean depositar(double valor) {
        if (valor > 0) {
            this.saldo += valor;
            System.out.println("Depósito de R$ " + valor + " realizado com sucesso.");
            return true;
        }
        System.out.println("Valor de depósito inválido.");
        return false;
    }

    public boolean sacar(double valor) {
        if (valor > 0 && this.saldo >= valor) {
            this.saldo -= valor;
            System.out.println("Saque de R$ " + valor + " realizado com sucesso.");
            return true;
        }
        System.out.println("Saldo insuficiente ou valor de saque inválido.");
        return false;
    }

    public void consultarSaldo() {
        System.out.printf("Saldo atual da conta %s (Titular: %s): R$ %.2f%n", 
                          this.numero, this.cliente.getNome(), this.saldo);
    }

    public double getSaldo() {
        return saldo;
    }
}