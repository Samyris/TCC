import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Classe Cliente
class Cliente {
    private String nome;
    private String cpf;
    private String telefone;
    
    public Cliente(String nome, String cpf, String telefone) {
        this.nome = nome;
        this.cpf = cpf;
        this.telefone = telefone;
    }
    
    public String getNome() {
        return nome;
    }
    
    public String getCpf() {
        return cpf;
    }
    
    public String getTelefone() {
        return telefone;
    }
    
    @Override
    public String toString() {
        return "Nome: " + nome + ", CPF: " + cpf + ", Telefone: " + telefone;
    }
}

// Interface Conta
interface Conta {
    void depositar(double valor);
    boolean sacar(double valor);
    double consultarSaldo();
    Cliente getCliente();
    String getTipoConta();
}

// Classe ContaCorrente
class ContaCorrente implements Conta {
    private static int contador = 1000;
    private int numeroConta;
    private double saldo;
    private Cliente cliente;
    
    public ContaCorrente(Cliente cliente) {
        this.numeroConta = ++contador;
        this.saldo = 0.0;
        this.cliente = cliente;
    }
    
    @Override
    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.printf("Depósito de R$ %.2f realizado com sucesso!\n", valor);
        } else {
            System.out.println("Valor inválido para depósito!");
        }
    }
    
    @Override
    public boolean sacar(double valor) {
        if (valor > 0 && valor <= saldo) {
            saldo -= valor;
            System.out.printf("Saque de R$ %.2f realizado com sucesso!\n", valor);
            return true;
        } else {
            System.out.println("Saldo insuficiente ou valor inválido!");
            return false;
        }
    }
    
    public boolean transferir(Conta destino, double valor) {
        if (sacar(valor)) {
            destino.depositar(valor);
            System.out.printf("Transferência de R$ %.2f realizada com sucesso!\n", valor);
            return true;
        }
        return false;
    }
    
    @Override
    public double consultarSaldo() {
        return saldo;
    }
    
    @Override
    public Cliente getCliente() {
        return cliente;
    }
    
    @Override
    public String getTipoConta() {
        return "Conta Corrente";
    }
    
    public int getNumeroConta() {
        return numeroConta;
    }
}

// Classe ContaPoupanca
class ContaPoupanca implements Conta {
    private static int contador = 2000;
    private int numeroConta;
    private double saldo;
    private Cliente cliente;
    private static double taxaJurosMensal = 0.005; // 0.5% ao mês
    
    public ContaPoupanca(Cliente cliente) {
        this.numeroConta = ++contador;
        this.saldo = 0.0;
        this.cliente = cliente;
    }
    
    @Override
    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.printf("Depósito de R$ %.2f realizado com sucesso!\n", valor);
        } else {
            System.out.println("Valor inválido para depósito!");
        }
    }
    
    @Override
    public boolean sacar(double valor) {
        if (valor > 0 && valor <= saldo) {
            saldo -= valor;
            System.out.printf("Saque de R$ %.2f realizado com sucesso!\n", valor);
            return true;
        } else {
            System.out.println("Saldo insuficiente ou valor inválido!");
            return false;
        }
    }
    
    @Override
    public double consultarSaldo() {
        return saldo;
    }
    
    @Override
    public Cliente getCliente() {
        return cliente;
    }
    
    @Override
    public String getTipoConta() {
        return "Conta Poupança";
    }
    
    public int getNumeroConta() {
        return numeroConta;
    }
    
    // Aplica rendimento mensal
    public void aplicarRendimentoMensal() {
        double rendimento = saldo * taxaJurosMensal;
        saldo += rendimento;
        System.out.printf("Rendimento mensal aplicado: R$ %.2f (Taxa: %.2f%%)\n", rendimento, taxaJurosMensal * 100);
    }
    
    // Simula rendimento por um período
    public void simularRendimento(int meses) {
        double saldoSimulado = saldo;
        System.out.println("\n=== SIMULAÇÃO DE RENDIMENTO ===");
        System.out.printf("Saldo inicial: R$ %.2f\n", saldoSimulado);
        System.out.printf("Taxa de juros mensal: %.2f%%\n", taxaJurosMensal * 100);
        
        for (int i = 1; i <= meses; i++) {
            double rendimento = saldoSimulado * taxaJurosMensal;
            saldoSimulado += rendimento;
            if (i <= 12 || i % 12 == 0) {
                System.out.printf("Mês %d: R$ %.2f (Rendimento: R$ %.2f)\n", i, saldoSimulado, rendimento);
            }
        }
        
        System.out.printf("\nSaldo final após %d meses: R$ %.2f\n", meses, saldoSimulado);
        System.out.printf("Rendimento total: R$ %.2f\n", saldoSimulado - saldo);
    }
    
    public static void setTaxaJurosMensal(double novaTaxa) {
        if (novaTaxa >= 0 && novaTaxa <= 0.1) { // Limite máximo de 10% ao mês
            taxaJurosMensal = novaTaxa;
            System.out.printf("Taxa de juros alterada para %.2f%%\n", novaTaxa * 100);
        } else {
            System.out.println("Taxa inválida! Use valores entre 0 e 0.1 (0% a 10%)");
        }
    }
    
    public static double getTaxaJurosMensal() {
        return taxaJurosMensal;
    }
}

// Classe Banco
class Banco {
    private List<Conta> contas;
    
    public Banco() {
        contas = new ArrayList<>();
    }
    
    public void cadastrarCliente(String nome, String cpf, String telefone, String tipoConta) {
        Cliente cliente = new Cliente(nome, cpf, telefone);
        Conta conta;
        
        if (tipoConta.equalsIgnoreCase("corrente")) {
            conta = new ContaCorrente(cliente);
            System.out.println("\n=== CONTA CORRENTE CRIADA ===");
        } else if (tipoConta.equalsIgnoreCase("poupanca")) {
            conta = new ContaPoupanca(cliente);
            System.out.println("\n=== CONTA POUPANÇA CRIADA ===");
        } else {
            System.out.println("Tipo de conta inválido!");
            return;
        }
        
        contas.add(conta);
        System.out.println("Cliente cadastrado com sucesso!");
        System.out.println(cliente);
        System.out.println("Tipo: " + conta.getTipoConta());
        if (conta instanceof ContaCorrente) {
            System.out.println("Número da conta: " + ((ContaCorrente) conta).getNumeroConta());
        } else {
            System.out.println("Número da conta: " + ((ContaPoupanca) conta).getNumeroConta());
        }
        System.out.printf("Saldo inicial: R$ %.2f\n", conta.consultarSaldo());
    }
    
    public Conta buscarContaPorCpf(String cpf) {
        for (Conta conta : contas) {
            if (conta.getCliente().getCpf().equals(cpf)) {
                return conta;
            }
        }
        return null;
    }
    
    public void consultarSaldo(String cpf) {
        Conta conta = buscarContaPorCpf(cpf);
        if (conta != null) {
            System.out.println("\n=== CONSULTA DE SALDO ===");
            System.out.println(conta.getCliente());
            System.out.println("Tipo: " + conta.getTipoConta());
            System.out.printf("Saldo atual: R$ %.2f\n", conta.consultarSaldo());
        } else {
            System.out.println("Cliente não encontrado!");
        }
    }
    
    public void realizarDeposito(String cpf, double valor) {
        Conta conta = buscarContaPorCpf(cpf);
        if (conta != null) {
            conta.depositar(valor);
        } else {
            System.out.println("Cliente não encontrado!");
        }
    }
    
    public void realizarSaque(String cpf, double valor) {
        Conta conta = buscarContaPorCpf(cpf);
        if (conta != null) {
            conta.sacar(valor);
        } else {
            System.out.println("Cliente não encontrado!");
        }
    }
    
    public void realizarTransferencia(String cpfOrigem, String cpfDestino, double valor) {
        Conta contaOrigem = buscarContaPorCpf(cpfOrigem);
        Conta contaDestino = buscarContaPorCpf(cpfDestino);
        
        if (contaOrigem == null) {
            System.out.println("Conta de origem não encontrada!");
            return;
        }
        
        if (contaDestino == null) {
            System.out.println("Conta de destino não encontrada!");
            return;
        }
        
        if (contaOrigem instanceof ContaCorrente) {
            ((ContaCorrente) contaOrigem).transferir(contaDestino, valor);
        } else {
            System.out.println("Apenas contas corrente podem realizar transferências!");
        }
    }
    
    public void aplicarRendimentoPoupanca(String cpf) {
        Conta conta = buscarContaPorCpf(cpf);
        if (conta != null && conta instanceof ContaPoupanca) {
            ((ContaPoupanca) conta).aplicarRendimentoMensal();
        } else {
            System.out.println("Cliente não encontrado ou não é conta poupança!");
        }
    }
    
    public void simularRendimentoPoupanca(String cpf, int meses) {
        Conta conta = buscarContaPorCpf(cpf);
        if (conta != null && conta instanceof ContaPoupanca) {
            ((ContaPoupanca) conta).simularRendimento(meses);
        } else {
            System.out.println("Cliente não encontrado ou não é conta poupança!");
        }
    }
    
    public void alterarTaxaJuros(double novaTaxa) {
        ContaPoupanca.setTaxaJurosMensal(novaTaxa);
    }
}

// Classe Principal com Menu
public class SistemaBancario {
    private static Scanner scanner = new Scanner(System.in);
    private static Banco banco = new Banco();
    
    public static void main(String[] args) {
        int opcao;
        
        do {
            System.out.println("\n=== SISTEMA BANCÁRIO ===");
            System.out.println("1. Cadastrar novo cliente");
            System.out.println("2. Consultar saldo");
            System.out.println("3. Realizar depósito");
            System.out.println("4. Realizar saque");
            System.out.println("5. Realizar transferência (apenas Conta Corrente)");
            System.out.println("6. Aplicar rendimento mensal (Conta Poupança)");
            System.out.println("7. Simular rendimento (Conta Poupança)");
            System.out.println("8. Alterar taxa de juros da poupança");
            System.out.println("9. Sair");
            System.out.print("Escolha uma opção: ");
            
            opcao = scanner.nextInt();
            scanner.nextLine(); // Limpar buffer
            
            switch (opcao) {
                case 1:
                    cadastrarCliente();
                    break;
                case 2:
                    consultarSaldo();
                    break;
                case 3:
                    realizarDeposito();
                    break;
                case 4:
                    realizarSaque();
                    break;
                case 5:
                    realizarTransferencia();
                    break;
                case 6:
                    aplicarRendimento();
                    break;
                case 7:
                    simularRendimento();
                    break;
                case 8:
                    alterarTaxaJuros();
                    break;
                case 9:
                    System.out.println("Saindo do sistema...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 9);
        
        scanner.close();
    }
    
    private static void cadastrarCliente() {
        System.out.println("\n=== CADASTRO DE CLIENTE ===");
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("CPF: ");
        String cpf = scanner.nextLine();
        System.out.print("Telefone: ");
        String telefone = scanner.nextLine();
        System.out.print("Tipo de conta (corrente/poupanca): ");
        String tipoConta = scanner.nextLine();
        
        banco.cadastrarCliente(nome, cpf, telefone, tipoConta);
    }
    
    private static void consultarSaldo() {
        System.out.println("\n=== CONSULTAR SALDO ===");
        System.out.print("Digite o CPF do cliente: ");
        String cpf = scanner.nextLine();
        banco.consultarSaldo(cpf);
    }
    
    private static void realizarDeposito() {
        System.out.println("\n=== REALIZAR DEPÓSITO ===");
        System.out.print("Digite o CPF do cliente: ");
        String cpf = scanner.nextLine();
        System.out.print("Valor do depósito: R$ ");
        double valor = scanner.nextDouble();
        scanner.nextLine();
        banco.realizarDeposito(cpf, valor);
    }
    
    private static void realizarSaque() {
        System.out.println("\n=== REALIZAR SAQUE ===");
        System.out.print("Digite o CPF do cliente: ");
        String cpf = scanner.nextLine();
        System.out.print("Valor do saque: R$ ");
        double valor = scanner.nextDouble();
        scanner.nextLine();
        banco.realizarSaque(cpf, valor);
    }
    
    private static void realizarTransferencia() {
        System.out.println("\n=== REALIZAR TRANSFERÊNCIA ===");
        System.out.print("Digite o CPF da conta de origem: ");
        String cpfOrigem = scanner.nextLine();
        System.out.print("Digite o CPF da conta de destino: ");
        String cpfDestino = scanner.nextLine();
        System.out.print("Valor da transferência: R$ ");
        double valor = scanner.nextDouble();
        scanner.nextLine();
        banco.realizarTransferencia(cpfOrigem, cpfDestino, valor);
    }
    
    private static void aplicarRendimento() {
        System.out.println("\n=== APLICAR RENDIMENTO MENSAL ===");
        System.out.print("Digite o CPF do cliente (Conta Poupança): ");
        String cpf = scanner.nextLine();
        banco.aplicarRendimentoPoupanca(cpf);
    }
    
    private static void simularRendimento() {
        System.out.println("\n=== SIMULAR RENDIMENTO ===");
        System.out.print("Digite o CPF do cliente (Conta Poupança): ");
        String cpf = scanner.nextLine();
        System.out.print("Digite a quantidade de meses para simular: ");
        int meses = scanner.nextInt();
        scanner.nextLine();
        banco.simularRendimentoPoupanca(cpf, meses);
    }
    
    private static void alterarTaxaJuros() {
        System.out.println("\n=== ALTERAR TAXA DE JUROS ===");
        System.out.printf("Taxa atual: %.2f%%\n", ContaPoupanca.getTaxaJurosMensal() * 100);
        System.out.print("Digite a nova taxa mensal (ex: 0.005 = 0.5%%): ");
        double novaTaxa = scanner.nextDouble();
        scanner.nextLine();
        banco.alterarTaxaJuros(novaTaxa);
    }
}