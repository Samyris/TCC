public class ContaCorrente extends Conta {

    public ContaCorrente(String titular, double saldoInicial) {
        super(titular, saldoInicial);
    }

    public boolean transferir(ContaCorrente destino, double valor) {
        if (sacar(valor)) {
            destino.depositar(valor);
            System.out.printf("Transferência de R$ %.2f para %s realizada.%n", valor, destino.getTitular());
            return true;
        }
        return false;
    }

    @Override
    public String getTipo() { return "Conta Corrente"; }
}
