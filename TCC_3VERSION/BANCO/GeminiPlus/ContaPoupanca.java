public class ContaPoupanca extends Conta {
    private double taxaJurosMensal; // Ex: 0.01 representa 1% ao mês

    public ContaPoupanca(String numero, Cliente cliente, double taxaJurosMensal) {
        super(numero, cliente);
        this.taxaJurosMensal = taxaJurosMensal;
    }

    // Aplica o rendimento real ao saldo da conta
    public void aplicarRendimentoMensal() {
        double rendimento = this.saldo * taxaJurosMensal;
        this.saldo += rendimento;
        System.out.printf("Rendimento mensal de R$ %.2f aplicado. Novo saldo: R$ %.2f%n", rendimento, this.saldo);
    }

    // Apenas simula, sem alterar o saldo (Cálculo de Juros Compostos: M = C * (1 + i)^t)
    public void simularRendimento(int meses) {
        double montante = this.saldo * Math.pow(1 + taxaJurosMensal, meses);
        double lucro = montante - this.saldo;
        
        System.out.printf("--- Simulação de Rendimento para %d mes(es) ---%n", meses);
        System.out.printf("Saldo Base: R$ %.2f%n", this.saldo);
        System.out.printf("Taxa de Juros: %.2f%% ao mês%n", (taxaJurosMensal * 100));
        System.out.printf("Montante Final: R$ %.2f (Lucro estimado de R$ %.2f)%n", montante, lucro);
        System.out.println("-------------------------------------------------");
    }

    public void simularRendimentoAnual() {
        simularRendimento(12); // 1 ano = 12 meses
    }
}