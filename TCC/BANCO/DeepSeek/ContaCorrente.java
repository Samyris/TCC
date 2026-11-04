public class ContaCorrente extends Conta {
    private static final double TAXA_TRANSFERENCIA = 5.0;
    
    public ContaCorrente(String numeroConta, Cliente cliente) {
        super(numeroConta, cliente);
    }
    
    public void transferir(Conta destino, double valor) {
        if (valor > 0 && valor + TAXA_TRANSFERENCIA <= saldo) {
            saldo -= (valor + TAXA_TRANSFERENCIA);
            destino.depositar(valor);
            System.out.printf("Transferência de R$ %.2f para conta %s realizada com sucesso!%n", 
                            valor, destino.getNumeroConta());
            System.out.printf("Taxa de transferência: R$ %.2f%n", TAXA_TRANSFERENCIA);
        } else {
            System.out.println("Saldo insuficiente para transferência (incluindo taxa de R$ 5,00)!");
        }
    }
    
    @Override
    public String getTipoConta() {
        return "Conta Corrente";
    }
}