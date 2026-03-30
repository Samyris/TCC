public class ContaPoupanca extends Conta {
    private double taxaJuros; // Ex: 0.01 = 1% ao mês

    public ContaPoupanca(Cliente cliente, double taxaJuros) {
        super(cliente);
        this.taxaJuros = taxaJuros;
    }

    public void aplicarRendimentoMensal() {
        saldo += saldo * taxaJuros;
    }

    public double simularRendimentoMensal() {
        return saldo * taxaJuros;
    }

    public double simularRendimentoAnual() {
        double saldoSimulado = saldo;
        for (int i = 0; i < 12; i++) {
            saldoSimulado += saldoSimulado * taxaJuros;
        }
        return saldoSimulado - saldo;
    }
}