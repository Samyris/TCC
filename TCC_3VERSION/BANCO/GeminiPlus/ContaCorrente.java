public class ContaCorrente extends Conta {

    public ContaCorrente(String numero, Cliente cliente) {
        super(numero, cliente);
    }

    public boolean transferir(double valor, Conta contaDestino) {
        System.out.println("Iniciando transferência para a conta " + contaDestino.numero + "...");
        // Reutiliza a lógica de saque da classe mãe
        if (this.sacar(valor)) {
            contaDestino.depositar(valor);
            System.out.println("Transferência de R$ " + valor + " concluída com sucesso.");
            return true;
        }
        System.out.println("Falha na transferência.");
        return false;
    }
}