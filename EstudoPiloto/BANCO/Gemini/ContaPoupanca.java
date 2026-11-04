public class ContaPoupanca extends Conta {
    private static final double TAXA_JUROS = 0.005; // 0.5% ao mês

    public ContaPoupanca(Cliente titular) { super(titular); }

    @Override
    public boolean sacar(double valor) {
        if (valor <= saldo) {
            saldo -= valor;
            return true;
        }
        return false;
    }

    public void simularRendimento(int meses) {
        double rendimento = saldo * Math.pow((1 + TAXA_JUROS), meses);
        System.out.printf("Simulação para %d meses: R$ %.2f\n", meses, rendimento);
    }
}