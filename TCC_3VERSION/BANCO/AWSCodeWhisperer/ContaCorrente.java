public class ContaCorrente extends Conta {

    public ContaCorrente(String titular, double saldoInicial) {
        super(titular, saldoInicial);
    }

    public boolean transferir(ContaCorrente destino, double valor) {
        if (sacar(valor)) {
            destino.depositar(valor);
            return true;
        }
        return false;
    }

    @Override
    public String getTipo() { return "Conta Corrente"; }
}
