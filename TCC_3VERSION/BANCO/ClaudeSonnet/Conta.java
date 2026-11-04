public abstract class Conta {
    protected int numeroConta;
    protected String titular;
    protected double saldo;
    protected static int contadorContas = 1000;

    public Conta(String titular, double depositoInicial) {
        this.numeroConta = ++contadorContas;
        this.titular = titular;
        this.saldo = depositoInicial;
    }

    public abstract String getTipoConta();

    public boolean depositar(double valor) {
        if (valor <= 0) {
            System.out.println("  [ERRO] Valor de depósito inválido.");
            return false;
        }
        saldo += valor;
        System.out.printf("  [OK] Depósito de R$ %.2f realizado. Saldo atual: R$ %.2f%n", valor, saldo);
        return true;
    }

    public boolean sacar(double valor) {
        if (valor <= 0) {
            System.out.println("  [ERRO] Valor de saque inválido.");
            return false;
        }
        if (valor > saldo) {
            System.out.println("  [ERRO] Saldo insuficiente.");
            return false;
        }
        saldo -= valor;
        System.out.printf("  [OK] Saque de R$ %.2f realizado. Saldo atual: R$ %.2f%n", valor, saldo);
        return true;
    }

    public void consultarSaldo() {
        System.out.println("  ┌─────────────────────────────────────────┐");
        System.out.printf("  │ Conta #%d | %s%n", numeroConta, getTipoConta());
        System.out.printf("  │ Titular : %s%n", titular);
        System.out.printf("  │ Saldo   : R$ %.2f%n", saldo);
        System.out.println("  └─────────────────────────────────────────┘");
    }

    public int getNumeroConta() { return numeroConta; }
    public String getTitular() { return titular; }
    public double getSaldo() { return saldo; }
}
