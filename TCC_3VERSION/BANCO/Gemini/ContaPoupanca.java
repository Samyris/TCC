public class ContaPoupanca extends Conta {
    private static final double TAXA_JUROS = 0.005; // 0.5% ao mês

    public ContaPoupanca(String titular) {
        super(titular);
    }

    public void simularRendimento(int meses) {
        double rendimento = saldo * Math.pow((1 + TAXA_JUROS), meses);
        System.out.printf("Simulação em %d meses: R$ %.2f\n", meses, rendimento);
    }

    @Override
    public void exibirInfo() {
        System.out.println("[Conta Poupança] Titular: " + getTitular() + " | Saldo: R$ " + saldo);
    }
}