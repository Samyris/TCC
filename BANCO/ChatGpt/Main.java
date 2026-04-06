import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// ======================= CLIENTE =======================
class Cliente {
    private String nome;
    private String cpf;
    private Conta conta;

    public Cliente(String nome, String cpf, Conta conta) {
        this.nome = nome;
        this.cpf = cpf;
        this.conta = conta;
    }

    public String getNome() { return nome; }
    public String getCpf() { return cpf; }
    public Conta getConta() { return conta; }
}

// ======================= CONTA (ABSTRATA) =======================
abstract class Conta {
    protected double saldo;

    public Conta() {
        this.saldo = 0.0;
    }

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
        }
    }

    public abstract boolean sacar(double valor);
}

// ======================= CONTA CORRENTE =======================
class ContaCorrente extends Conta {

    @Override
    public boolean sacar(double valor) {
        if (valor > 0 && saldo >= valor) {
            saldo -= valor;
            return true;
        }
        return false;
    }

    public boolean transferir(Conta destino, double valor) {
        if (sacar(valor)) {
            destino.depositar(valor);
            return true;
        }
        return false;
    }
}

// ======================= CONTA POUPANÇA =======================
class ContaPoupanca extends Conta {
    private double taxaJuros; // ex: 0.01 = 1%

    public ContaPoupanca(double taxaJuros) {
        super();
        this.taxaJuros = taxaJuros;
    }

    @Override
    public boolean sacar(double valor) {
        if (valor > 0 && saldo >= valor) {
            saldo -= valor;
            return true;
        }
        return false;
    }

    public double simularRendimentoMensal() {
        return saldo * taxaJuros;
    }

    public double simularRendimentoAnual() {
        return saldo * Math.pow(1 + taxaJuros, 12) - saldo;
    }

    public void aplicarRendimentoMensal() {
        saldo += simularRendimentoMensal();
    }
}

// ======================= BANCO =======================
class Banco {
    private List<Cliente> clientes = new ArrayList<>();

    public void cadastrarCliente(String nome, String cpf, String tipoConta) {
        Conta conta;

        if (tipoConta.equalsIgnoreCase("corrente")) {
            conta = new ContaCorrente();
        } else if (tipoConta.equalsIgnoreCase("poupanca")) {
            conta = new ContaPoupanca(0.01); // 1% ao mês
        } else {
            System.out.println("Tipo de conta inválido.");
            return;
        }

        Cliente cliente = new Cliente(nome, cpf, conta);
        clientes.add(cliente);
        System.out.println("Cliente cadastrado com sucesso!");
    }

    public Cliente buscarCliente(String cpf) {
        for (Cliente c : clientes) {
            if (c.getCpf().equals(cpf)) {
                return c;
            }
        }
        return null;
    }

    public void consultarSaldo(String cpf) {
        Cliente c = buscarCliente(cpf);
        if (c != null) {
            System.out.println("Saldo: R$ " + c.getConta().getSaldo());
        } else {
            System.out.println("Cliente não encontrado.");
        }
    }
}

// ======================= MAIN =======================
public class Main {
    public static void main(String[] args) {
        Banco banco = new Banco();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1 - Cadastrar Cliente");
            System.out.println("2 - Depositar");
            System.out.println("3 - Sacar");
            System.out.println("4 - Transferir");
            System.out.println("5 - Consultar Saldo");
            System.out.println("6 - Simular Poupança");
            System.out.println("0 - Sair");

            int opcao = sc.nextInt();
            sc.nextLine();

            if (opcao == 0) break;

            switch (opcao) {
                case 1:
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();
                    System.out.print("CPF: ");
                    String cpf = sc.nextLine();
                    System.out.print("Tipo (corrente/poupanca): ");
                    String tipo = sc.nextLine();
                    banco.cadastrarCliente(nome, cpf, tipo);
                    break;

                case 2:
                    System.out.print("CPF: ");
                    cpf = sc.nextLine();
                    Cliente cDep = banco.buscarCliente(cpf);
                    if (cDep != null) {
                        System.out.print("Valor: ");
                        double valor = sc.nextDouble();
                        cDep.getConta().depositar(valor);
                    }
                    break;

                case 3:
                    System.out.print("CPF: ");
                    cpf = sc.nextLine();
                    Cliente cSac = banco.buscarCliente(cpf);
                    if (cSac != null) {
                        System.out.print("Valor: ");
                        double valor = sc.nextDouble();
                        if (!cSac.getConta().sacar(valor)) {
                            System.out.println("Saldo insuficiente.");
                        }
                    }
                    break;

                case 4:
                    System.out.print("CPF origem: ");
                    String cpfOrigem = sc.nextLine();
                    System.out.print("CPF destino: ");
                    String cpfDestino = sc.nextLine();

                    Cliente origem = banco.buscarCliente(cpfOrigem);
                    Cliente destino = banco.buscarCliente(cpfDestino);

                    if (origem != null && destino != null &&
                        origem.getConta() instanceof ContaCorrente) {

                        System.out.print("Valor: ");
                        double valor = sc.nextDouble();

                        ContaCorrente cc = (ContaCorrente) origem.getConta();
                        if (!cc.transferir(destino.getConta(), valor)) {
                            System.out.println("Erro na transferência.");
                        }
                    } else {
                        System.out.println("Transferência não permitida.");
                    }
                    break;

                case 5:
                    System.out.print("CPF: ");
                    cpf = sc.nextLine();
                    banco.consultarSaldo(cpf);
                    break;

                case 6:
                    System.out.print("CPF: ");
                    cpf = sc.nextLine();
                    Cliente c = banco.buscarCliente(cpf);

                    if (c != null && c.getConta() instanceof ContaPoupanca) {
                        ContaPoupanca cp = (ContaPoupanca) c.getConta();
                        System.out.println("Rendimento mensal: R$ " + cp.simularRendimentoMensal());
                        System.out.println("Rendimento anual: R$ " + cp.simularRendimentoAnual());
                    } else {
                        System.out.println("Conta não é poupança.");
                    }
                    break;
            }
        }

        sc.close();
    }
}