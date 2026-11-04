public class ContaPoupanca extends ContaBancaria {
    private double taxaJurosMensal; // Ex: 0.01 para 1% ao mês

    public ContaPoupanca(Cliente cliente, int numeroConta, double taxaJurosMensal) {
        super(cliente, numeroConta);
        this.taxaJurosMensal = taxaJurosMensal;
    }

    public void aplicarRendimento() {
        double rendimento = this.saldo * taxaJurosMensal;
        this.saldo += rendimento;
        System.out.println("Rendimento de R$" + String.format("%.2f", rendimento) + " aplicado. Novo saldo: R$" + String.format("%.2f", saldo));
    }

    public double simularRendimentoMensal() {
        return this.saldo * taxaJurosMensal;
    }

    public double simularRendimentoAnual() {
        // Cálculo de juros compostos: Montante = Capital * (1 + taxa)^tempo
        double montanteAnual = this.saldo * Math.pow(1 + taxaJurosMensal, 12);
        return montanteAnual - this.saldo; // Retorna apenas o valor que rendeu
    }
}