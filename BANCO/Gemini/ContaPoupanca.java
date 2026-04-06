public class ContaPoupanca extends Conta {
    private static final double TAXA_JUROS = 0.005; // 0.5% ao mês

    public ContaPoupanca(String titular) {
        super(titular);
    }

    public void simularRendimento(int meses) {
        double rendimento = getSaldo() * Math.pow((1 + TAXA_JUROS), meses);
        double lucro = rendimento - getSaldo();
        System.out.printf("Simulação para %d meses: R$ %.2f (Rendimento: R$ %.2f)%n", 
                          meses, rendimento, lucro);
    }

    @Override
    public void exibirMenu() {
        System.out.println("\n--- Conta Poupança de " + getTitular() + " ---");
    }
}