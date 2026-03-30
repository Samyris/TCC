public class ContaPoupanca extends Conta {

    private double taxaJurosMensal; // ex.: 0.005 = 0.5% ao mes

    public ContaPoupanca(String numeroConta, Cliente cliente,
                         double depositoInicial, double taxaJurosMensal) {
        super(numeroConta, cliente, depositoInicial);
        this.taxaJurosMensal = taxaJurosMensal;
    }

    @Override
    public String getTipoConta() {
        return "CONTA POUPANCA";
    }

    /**
     * Aplica o rendimento de 1 mes sobre o saldo atual.
     */
    public void aplicarRendimentoMensal() {
        double rendimento = saldo * taxaJurosMensal;
        saldo += rendimento;
        registrarExtrato("RENDIMENTO MENSAL", rendimento);
        System.out.printf("[OK] Rendimento de R$ %.2f aplicado. Novo saldo: R$ %.2f%n",
                rendimento, saldo);
    }

    /**
     * Simula o crescimento do saldo durante N meses sem novos depositos.
     * Nao altera o saldo real da conta.
     */
    public void simularRendimento(int meses) {
        System.out.println("\n========================================");
        System.out.println("  SIMULACAO DE RENDIMENTO");
        System.out.println("  " + cliente.getNome() + " | Conta: " + numeroConta);
        System.out.printf("  Taxa mensal: %.4f%% | Periodo: %d mes(es)%n",
                taxaJurosMensal * 100, meses);
        System.out.println("========================================");
        System.out.printf("  %-6s | %s%n", "MES", "SALDO PROJETADO");
        System.out.println("  -------+-------------------");

        double saldoSimulado = this.saldo;
        System.out.printf("  %-6s | R$ %.2f  (saldo atual)%n", "0", saldoSimulado);

        for (int i = 1; i <= meses; i++) {
            saldoSimulado += saldoSimulado * taxaJurosMensal;
            System.out.printf("  %-6d | R$ %.2f%n", i, saldoSimulado);
        }

        double totalRendimento = saldoSimulado - this.saldo;
        System.out.println("  ----------------------------------------");
        System.out.printf("  Rendimento total projetado : R$ %.2f%n", totalRendimento);
        System.out.printf("  Saldo final projetado      : R$ %.2f%n", saldoSimulado);
        System.out.println("========================================");
    }

    public double getTaxaJurosMensal() { return taxaJurosMensal; }

    public void setTaxaJurosMensal(double taxa) {
        if (taxa > 0) {
            this.taxaJurosMensal = taxa;
            System.out.printf("[OK] Taxa de juros atualizada para %.4f%% ao mes.%n", taxa * 100);
        } else {
            System.out.println("[ERRO] Taxa invalida.");
        }
    }
}