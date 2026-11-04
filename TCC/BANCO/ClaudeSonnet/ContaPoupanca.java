
public class ContaPoupanca extends Conta {
    private double taxaJurosMensal; // em decimal, ex: 0.005 = 0.5%
    private int mesesRendimento;

    public ContaPoupanca(Cliente cliente, double saldoInicial, double taxaJurosMensal) {
        super(cliente, saldoInicial);
        this.taxaJurosMensal = taxaJurosMensal;
        this.mesesRendimento = 0;
    }

    public void aplicarRendimentoMensal() {
        double rendimento = saldo * taxaJurosMensal;
        saldo += rendimento;
        mesesRendimento++;
        registrarTransacao(String.format("Rendimento mensal (%.2f%%): + R$ %.2f | Saldo: R$ %.2f",
                taxaJurosMensal * 100, rendimento, saldo));
        System.out.printf("  ✓ Rendimento mensal de R$ %.2f (%.2f%%) aplicado. Novo saldo: R$ %.2f%n",
                rendimento, taxaJurosMensal * 100, saldo);
    }

    public void simularRendimento(int meses) {
        System.out.println("\n  ╔══════════════════════════════════════════════════════╗");
        System.out.println("  ║           SIMULAÇÃO DE RENDIMENTO POUPANÇA           ║");
        System.out.println("  ╠══════════════════════════════════════════════════════╣");
        System.out.printf("  ║ Titular       : %-36s ║%n", getCliente().getNome());
        System.out.printf("  ║ Saldo Inicial : R$ %-33s ║%n", String.format("%.2f", saldo));
        System.out.printf("  ║ Taxa Mensal   : %-36s ║%n", String.format("%.4f%%", taxaJurosMensal * 100));
        System.out.printf("  ║ Taxa Anual    : %-36s ║%n", String.format("%.4f%%", calcularTaxaAnual() * 100));
        System.out.println("  ╠══════════════════════════════════════════════════════╣");
        System.out.println("  ║  Mês │ Saldo              │ Rendimento no Mês       ║");
        System.out.println("  ╠══════════════════════════════════════════════════════╣");

        double saldoSimulado = saldo;
        double totalRendimento = 0;

        for (int mes = 1; mes <= meses; mes++) {
            double rendimentoMes = saldoSimulado * taxaJurosMensal;
            saldoSimulado += rendimentoMes;
            totalRendimento += rendimentoMes;

            if (mes <= 12 || mes % 12 == 0 || mes == meses) {
                System.out.printf("  ║  %3d │ R$ %-15s │ + R$ %-19s ║%n",
                        mes,
                        String.format("%.2f", saldoSimulado),
                        String.format("%.2f", rendimentoMes));
            } else if (mes == 13) {
                System.out.println("  ║  ... │ ...                │ ...                     ║");
            }
        }

        System.out.println("  ╠══════════════════════════════════════════════════════╣");
        System.out.printf("  ║ Saldo Final   : R$ %-33s ║%n", String.format("%.2f", saldoSimulado));
        System.out.printf("  ║ Total Ganho   : R$ %-33s ║%n", String.format("%.2f", totalRendimento));
        System.out.printf("  ║ Rentabilidade : %-36s ║%n",
                String.format("%.2f%%", (totalRendimento / saldo) * 100));
        System.out.println("  ╚══════════════════════════════════════════════════════╝");
    }

    public void simularRendimentoAnual() {
        System.out.println("\n  ╔══════════════════════════════════════════════════════╗");
        System.out.println("  ║         SIMULAÇÃO DE RENDIMENTO ANUAL (5 ANOS)       ║");
        System.out.println("  ╠══════════════════════════════════════════════════════╣");
        System.out.printf("  ║ Saldo Base    : R$ %-33s ║%n", String.format("%.2f", saldo));
        System.out.printf("  ║ Taxa Mensal   : %-36s ║%n", String.format("%.4f%%", taxaJurosMensal * 100));
        System.out.println("  ╠══════════════════════════════════════════════════════╣");
        System.out.println("  ║  Ano │ Saldo ao Final     │ Rendimento no Ano       ║");
        System.out.println("  ╠══════════════════════════════════════════════════════╣");

        double saldoSimulado = saldo;
        for (int ano = 1; ano <= 5; ano++) {
            double saldoInicio = saldoSimulado;
            for (int mes = 0; mes < 12; mes++) {
                saldoSimulado *= (1 + taxaJurosMensal);
            }
            double rendimentoAno = saldoSimulado - saldoInicio;
            System.out.printf("  ║  %3d │ R$ %-15s │ + R$ %-19s ║%n",
                    ano,
                    String.format("%.2f", saldoSimulado),
                    String.format("%.2f", rendimentoAno));
        }

        System.out.println("  ╠══════════════════════════════════════════════════════╣");
        System.out.printf("  ║ Taxa Anual Ef.: %-36s ║%n", String.format("%.4f%%", calcularTaxaAnual() * 100));
        System.out.println("  ╚══════════════════════════════════════════════════════╝");
    }

    private double calcularTaxaAnual() {
        return Math.pow(1 + taxaJurosMensal, 12) - 1;
    }

    @Override
    public String getTipoConta() { return "Conta Poupança"; }

    @Override
    public void exibirDetalhes() {
        System.out.println("\n  ┌─────────────────────────────────────────┐");
        System.out.println("  │         CONTA POUPANÇA                  │");
        System.out.println("  ├─────────────────────────────────────────┤");
        System.out.printf("  │ Titular       : %-23s │%n", getCliente().getNome());
        System.out.printf("  │ Nº da Conta   : %-23s │%n", numeroConta);
        System.out.printf("  │ CPF           : %-23s │%n", getCliente().getCpf());
        System.out.printf("  │ Saldo Atual   : R$ %-20s │%n", String.format("%.2f", saldo));
        System.out.printf("  │ Taxa Mensal   : %-23s │%n", String.format("%.4f%%", taxaJurosMensal * 100));
        System.out.printf("  │ Taxa Anual    : %-23s │%n", String.format("%.4f%%", calcularTaxaAnual() * 100));
        System.out.printf("  │ Meses Rendidos: %-23s │%n", mesesRendimento);
        System.out.println("  └─────────────────────────────────────────┘");
    }

    public double getTaxaJurosMensal() { return taxaJurosMensal; }
    public int getMesesRendimento() { return mesesRendimento; }
}
