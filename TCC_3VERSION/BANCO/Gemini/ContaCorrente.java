public class ContaCorrente extends Conta {
    public ContaCorrente(String titular) {
        super(titular);
    }

    public void transferir(double valor, Conta destino) {
        if (this.sacar(valor)) {
            destino.depositar(valor);
            System.out.println("Transferência concluída para " + destino.getTitular());
        }
    }

    @Override
    public void exibirInfo() {
        System.out.println("[Conta Corrente] Titular: " + getTitular() + " | Saldo: R$ " + saldo);
    }
}