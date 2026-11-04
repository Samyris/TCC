public class ContaCorrente extends Conta {
    public ContaCorrente(String titular) {
        super(titular);
    }

    public void transferir(double valor, Conta destino) {
        if (this.sacar(valor)) {
            destino.depositar(valor);
            System.out.println("Transferência para " + destino.getTitular() + " concluída.");
        }
    }

    @Override
    public void exibirMenu() {
        System.out.println("\n--- Conta Corrente de " + getTitular() + " ---");
    }
}