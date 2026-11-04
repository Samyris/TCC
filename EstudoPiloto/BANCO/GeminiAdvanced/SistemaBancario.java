import java.util.ArrayList;
import java.util.Scanner;

// Classe Base Abstrata para todas as contas
abstract class Conta {
    protected String titular;
    protected double saldo;

    public Conta(String titular) {
        this.titular = titular;
        this.saldo = 0.0;
    }

    public void depositar(double valor) {
        if (valor > 0) {
            this.saldo += valor;
            System.out.println(">>> Depósito de R$" + String.format("%.2f", valor) + " realizado.");
        } else {
            System.out.println(">>> Valor de depósito inválido.");
        }
    }

    public boolean sacar(double valor) {
        if (valor > 0 && valor <= saldo) {
            this.saldo -= valor;
            System.out.println(">>> Saque de R$" + String.format("%.2f", valor) + " realizado.");
            return true;
        }
        System.out.println(">>> Saldo insuficiente ou valor inválido.");
        return false;
    }

    public String getTitular() { return titular; }
    public double getSaldo() { return saldo; }

    public abstract void exibirDados();
}

// Subclasse: Conta Corrente (Permite Transferência)
class ContaCorrente extends Conta {
    public ContaCorrente(String titular) {
        super(titular);
    }

    public void transferir(double valor, Conta destino) {
        System.out.println("Iniciando transferência...");
        if (this.sacar(valor)) {
            destino.depositar(valor);
            System.out.println(">>> Transferência para " + destino.getTitular() + " concluída com sucesso.");
        }
    }

    @Override
    public void exibirDados() {
        System.out.println("[CORRENTE] Titular: " + titular + " | Saldo Atual: R$" + String.format("%.2f", saldo));
    }
}

// Subclasse: Conta Poupança (Permite Rendimentos)
class ContaPoupanca extends Conta {
    private static final double TAXA_MENSAL = 0.005; // 0.5% ao mês

    public ContaPoupanca(String titular) {
        super(titular);
    }

    public void simularRendimentos() {
        double mensal = saldo * TAXA_MENSAL;
        // Juros Compostos: M = P * (1 + i)^n
        double anual = saldo * (Math.pow((1 + TAXA_MENSAL), 12) - 1);

        System.out.println("--- Simulação de Rendimentos (Taxa: 0.5% a.m.) ---");
        System.out.printf("Rendimento em 1 mês: R$ %.2f\n", mensal);
        System.out.printf("Rendimento em 1 ano: R$ %.2f\n", anual);
        System.out.printf("Saldo total após 1 ano: R$ %.2f\n", (saldo + anual));
    }

    @Override
    public void exibirDados() {
        System.out.println("[POUPANÇA] Titular: " + titular + " | Saldo Atual: R$" + String.format("%.2f", saldo));
    }
}

// Classe Principal com o Menu Interativo
public class SistemaBancario {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Conta> contas = new ArrayList<>();

        int opcao = 0;
        do {
            System.out.println("\n========= MENU BANCO JAVA =========");
            System.out.println("1. Cadastrar Novo Cliente");
            System.out.println("2. Consultar Saldo (Lista de Clientes)");
            System.out.println("3. Realizar Depósito");
            System.out.println("4. Realizar Saque");
            System.out.println("5. Realizar Transferência (Apenas Corrente)");
            System.out.println("6. Simular Rendimentos (Apenas Poupança)");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine(); // Limpar buffer

            switch (opcao) {
                case 1:
                    System.out.print("Nome do Titular: ");
                    String nome = sc.nextLine();
                    System.out.print("Tipo de Conta (1-Corrente | 2-Poupança): ");
                    int tipo = sc.nextInt();
                    if (tipo == 1) contas.add(new ContaCorrente(nome));
                    else if (tipo == 2) contas.add(new ContaPoupanca(nome));
                    else System.out.println("Tipo inválido.");
                    break;

                case 2:
                    if (contas.isEmpty()) System.out.println("Nenhuma conta cadastrada.");
                    for (int i = 0; i < contas.size(); i++) {
                        System.out.print("[" + i + "] ");
                        contas.get(i).exibirDados();
                    }
                    break;

                case 3:
                    System.out.print("ID da conta para depósito: ");
                    int idDep = sc.nextInt();
                    System.out.print("Valor: ");
                    contas.get(idDep).depositar(sc.nextDouble());
                    break;

                case 4:
                    System.out.print("ID da conta para saque: ");
                    int idSaq = sc.nextInt();
                    System.out.print("Valor: ");
                    contas.get(idSaq).sacar(sc.nextDouble());
                    break;

                case 5:
                    System.out.print("ID da conta de ORIGEM (Corrente): ");
                    int idOri = sc.nextInt();
                    if (contas.get(idOri) instanceof ContaCorrente cc) {
                        System.out.print("ID da conta de DESTINO: ");
                        int idDes = sc.nextInt();
                        System.out.print("Valor da transferência: ");
                        cc.transferir(sc.nextDouble(), contas.get(idDes));
                    } else {
                        System.out.println("A conta de origem deve ser Corrente.");
                    }
                    break;

                case 6:
                    System.out.print("ID da conta poupança: ");
                    int idPoup = sc.nextInt();
                    if (contas.get(idPoup) instanceof ContaPoupanca cp) {
                        cp.simularRendimentos();
                    } else {
                        System.out.println("A conta selecionada não é Poupança.");
                    }
                    break;

                case 0:
                    System.out.println("Encerrando sistema...");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 0);

        sc.close();
    }
}