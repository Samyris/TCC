public class ContaCorrente extends Conta {

    public ContaCorrente(String numeroConta, Cliente cliente, double depositoInicial) {
        super(numeroConta, cliente, depositoInicial);
    }

    @Override
    public String getTipoConta() {
        return "CONTA CORRENTE";
    }

    /**
     * Transfere valor para outra Conta (Corrente ou Poupanca).
     * Conta Poupanca nao aceita transferencias como destino — validado aqui.
     */
    public boolean transferir(Conta destino, double valor) {
        if (destino instanceof ContaPoupanca) {
            System.out.println("[ERRO] Nao e possivel transferir para uma Conta Poupanca.");
            return false;
        }
        if (!this.sacar(valor)) {
            return false;   // mensagem de erro ja exibida em sacar()
        }
        destino.depositar(valor);
        registrarExtrato("TRANSF. ENVIADA -> " + destino.getNumeroConta(), valor);
        // Ajusta o extrato do destino com descricao adequada
        destino.extrato.remove(destino.extrato.size() - 1);
        destino.registrarExtrato("TRANSF. RECEBIDA <- " + this.numeroConta, valor);
        System.out.printf("[OK] Transferencia de R$ %.2f realizada para a conta %s.%n",
                valor, destino.getNumeroConta());
        return true;
    }
}
