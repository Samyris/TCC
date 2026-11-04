public class ContaCorrente extends ContaBancaria {

    public ContaCorrente(Cliente cliente, int numeroConta) {
        super(cliente, numeroConta);
    }

    public boolean transferir(ContaBancaria contaDestino, double valor) {
        System.out.println("Iniciando transferência de R$" + valor + " para a conta " + contaDestino.getNumeroConta() + "...");
        if (this.sacar(valor)) {
            contaDestino.depositar(valor);
            System.out.println("Transferência concluída com sucesso!");
            return true;
        }
        System.out.println("Falha na transferência.");
        return false;
    }
}