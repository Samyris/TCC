// Classe ContaCorrente
public class ContaCorrente extends Conta {
    private static final double TAXA_TRANSFERENCIA = 5.00;
    
    public ContaCorrente(Cliente cliente) {
        super(cliente);
    }
    
    public boolean transferir(Conta destino, double valor) {
        if (valor > 0 && valor <= saldo) {
            saldo -= valor;
            destino.depositar(valor);
            System.out.println("Transferência de R$ " + String.format("%.2f", valor) + 
                               " realizada com sucesso para conta " + destino.getNumero());
            return true;
        }
        System.out.println("Saldo insuficiente ou valor inválido para transferência!");
        return false;
    }
    
    @Override
    public void exibirTipoConta() {
        System.out.println("Tipo: Conta Corrente");
    }
}