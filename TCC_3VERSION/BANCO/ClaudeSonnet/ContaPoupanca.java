public class ContaPoupanca extends Conta {
    private double taxaJurosMensal; // em decimal, ex: 0.005 = 0.5%
    private int mesesRendidos;

    public ContaPoupanca(String titular, double depositoInicial, double taxaJurosMensal) {
        super(titular, depositoInicial);
        this.taxaJurosMensal = taxaJurosMensal;
        this.mesesRendidos = 0;
    }

    @Override
    public String getTipoConta() {
        return "Conta Poupança";
    }

    // Poupança NÃO permite transferência
    public void aplicarRendimentoMensal() {
        double rendimento = saldo * taxaJurosMensal;
        saldo += rendimento;
        mesesRendidos++;
        System.out.printf("  [OK] Rendimento mensal aplicado: +R$ %.2f (%.4f%%). Saldo: R$ %.2f%n",
                rendimento, taxaJurosMensal * 100, saldo);
    }

    public void simularRendimento(double valorBase, int meses) {
        System.out.println("\n  ╔══════════════════════════════════════════════╗");
        System.out.println("  ║         SIMULAÇÃO DE RENDIMENTO              ║");
        System.out.println("  ╠══════════════════════════════════════════════╣");
        System.out.printf("  ║ Valor inicial  : R$ %,.2f%n", valorBase);
        System.out.printf("  ║ Taxa mensal    : %.4f%%%n", taxaJurosMensal * 100);
        System.out.printf("  ║ Taxa anual     : %.4f%%%n", (Math.pow(1 + taxaJurosMensal, 12) - 1) * 100);
        System.out.println("  ╠══════════════════════════════════════════════╣");
        System.out.println("  ║  Mês  │    Rendimento   │      Saldo Total   ║");
        System.out.println("  ╠══════════════════════════════════════════════╣");

        double saldoSim = valorBase;
        double totalRendido = 0;
        for (int i = 1; i <= meses; i++) {
            double rendimento = saldoSim * taxaJurosMensal;
            saldoSim += rendimento;
            totalRendido += rendimento;
            if (i <= 12 || i % 12 == 0 || i == meses) {
                System.out.printf("  ║  %3d  │  R$ %,10.2f  │  R$ %,13.2f   ║%n",
                        i, rendimento, saldoSim);
            }
        }

        System.out.println("  ╠══════════════════════════════════════════════╣");
        System.out.printf("  ║ Total rendido  : R$ %,.2f%n", totalRendido);
        System.out.printf("  ║ Saldo final    : R$ %,.2f%n", saldoSim);
        System.out.printf("  ║ Rentabilidade  : %.2f%%%n", (totalRendido / valorBase) * 100);
        System.out.println("  ╚══════════════════════════════════════════════╝");
    }

    @Override
    public void consultarSaldo() {
        System.out.println("  ┌─────────────────────────────────────────┐");
        System.out.printf("  │ Conta #%d | %s%n", numeroConta, getTipoConta());
        System.out.printf("  │ Titular     : %s%n", titular);
        System.out.printf("  │ Saldo       : R$ %.2f%n", saldo);
        System.out.printf("  │ Taxa mensal : %.4f%%%n", taxaJurosMensal * 100);
        System.out.printf("  │ Meses c/rend: %d%n", mesesRendidos);
        System.out.println("  └─────────────────────────────────────────┘");
    }

    public double getTaxaJurosMensal() { return taxaJurosMensal; }
    public int getMesesRendidos() { return mesesRendidos; }
}
