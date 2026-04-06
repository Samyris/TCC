public class ContaPoupanca extends Conta {
    private double taxaJurosMensal;

    public ContaPoupanca(String titular, double saldoInicial, double taxaJurosMensal) {
        super(titular, saldoInicial);
        this.taxaJurosMensal = taxaJurosMensal;
    }

    public void aplicarRendimentoMensal() {
        saldo += saldo * taxaJurosMensal;
        System.out.printf("Rendimento aplicado. Novo saldo: R$ %.2f%n", saldo);
    }

    public void simularRendimento(int meses) {
        double saldoSimulado = saldo;
        System.out.printf("Simulação de rendimento para %s:%n", titular);
        for (int i = 1; i <= meses; i++) {
            saldoSimulado += saldoSimulado * taxaJurosMensal;
            if (i % 12 == 0)
                System.out.printf("  Ano %d: R$ %.2f%n", i / 12, saldoSimulado);
        }
        if (meses < 12)
            System.out.printf("  Após %d mês(es): R$ %.2f%n", meses, saldoSimulado);
    }

    public double getTaxaJurosMensal() { return taxaJurosMensal; }

    @Override
    public String getTipo() { return "Conta Poupança"; }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Taxa mensal: %.2f%%", taxaJurosMensal * 100);
    }
}
