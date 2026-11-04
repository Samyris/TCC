public class ContaPoupanca extends Conta {
    private double taxaJurosMensal;

    public ContaPoupanca(String titular, double saldoInicial, double taxaJurosMensal) {
        super(titular, saldoInicial);
        this.taxaJurosMensal = taxaJurosMensal;
    }

    public void aplicarRendimentoMensal() {
        saldo += saldo * taxaJurosMensal;
    }

    public double simularRendimento(int meses) {
        double saldoSimulado = saldo;
        for (int i = 0; i < meses; i++) {
            saldoSimulado += saldoSimulado * taxaJurosMensal;
        }
        return saldoSimulado;
    }

    public double getTaxaJurosMensal() { return taxaJurosMensal; }

    @Override
    public String getTipo() { return "Conta Poupança"; }
}
