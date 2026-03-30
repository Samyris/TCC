abstract class Conta {
    protected int numero;
    protected double saldo;
    protected Cliente cliente;
    protected static int contadorContas = 1000;
    
    public Conta(Cliente cliente) {
        this.numero = contadorContas++;
        this.saldo = 0.0;
        this.cliente = cliente;
    }
    
    public int getNumero() {
        return numero;
    }
    
    public double getSaldo() {
        return saldo;
    }
    
    public Cliente getCliente() {
        return cliente;
    }
    
    public boolean depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.println("Depósito de R$ " + String.format("%.2f", valor) + " realizado com sucesso!");
            return true;
        }
        System.out.println("Valor inválido para depósito!");
        return false;
    }
    
    public boolean sacar(double valor) {
        if (valor > 0 && valor <= saldo) {
            saldo -= valor;
            System.out.println("Saque de R$ " + String.format("%.2f", valor) + " realizado com sucesso!");
            return true;
        }
        System.out.println("Saldo insuficiente ou valor inválido!");
        return false;
    }
    
    public abstract void exibirTipoConta();
    
    public void exibirDados() {
        System.out.println("\n=== Dados da Conta ===");
        System.out.println("Número: " + numero);
        System.out.println("Cliente: " + cliente.getNome());
        System.out.println("CPF: " + cliente.getCpf());
        System.out.println("Saldo: R$ " + String.format("%.2f", saldo));
        exibirTipoConta();
    }
}