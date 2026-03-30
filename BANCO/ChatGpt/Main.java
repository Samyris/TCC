import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Banco banco = new Banco();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1 - Criar Conta");
            System.out.println("2 - Depositar");
            System.out.println("3 - Sacar");
            System.out.println("4 - Transferir");
            System.out.println("5 - Ver Saldo");
            System.out.println("6 - Simular Poupança");
            System.out.println("0 - Sair");

            int opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();
                    System.out.print("CPF: ");
                    String cpf = sc.nextLine();

                    Cliente cliente = new Cliente(nome, cpf);

                    System.out.println("1 - Conta Corrente | 2 - Conta Poupança");
                    int tipo = sc.nextInt();

                    if (tipo == 1) {
                        banco.adicionarConta(new ContaCorrente(cliente));
                    } else {
                        System.out.print("Taxa de juros (ex: 0.01): ");
                        double taxa = sc.nextDouble();
                        banco.adicionarConta(new ContaPoupanca(cliente, taxa));
                    }
                    break;

                case 2:
                    System.out.print("CPF: ");
                    cpf = sc.nextLine();
                    Conta conta = banco.buscarContaPorCpf(cpf);

                    if (conta != null) {
                        System.out.print("Valor: ");
                        double valor = sc.nextDouble();
                        conta.depositar(valor);
                    }
                    break;

                case 3:
                    System.out.print("CPF: ");
                    cpf = sc.nextLine();
                    conta = banco.buscarContaPorCpf(cpf);

                    if (conta != null) {
                        System.out.print("Valor: ");
                        double valor = sc.nextDouble();
                        conta.sacar(valor);
                    }
                    break;

                case 4:
                    System.out.print("CPF origem: ");
                    String cpfOrigem = sc.nextLine();
                    System.out.print("CPF destino: ");
                    String cpfDestino = sc.nextLine();

                    Conta origem = banco.buscarContaPorCpf(cpfOrigem);
                    Conta destino = banco.buscarContaPorCpf(cpfDestino);

                    if (origem instanceof ContaCorrente && destino != null) {
                        System.out.print("Valor: ");
                        double valor = sc.nextDouble();
                        ((ContaCorrente) origem).transferir(destino, valor);
                    } else {
                        System.out.println("Transferência não permitida.");
                    }
                    break;

                case 5:
                    System.out.print("CPF: ");
                    cpf = sc.nextLine();
                    conta = banco.buscarContaPorCpf(cpf);

                    if (conta != null) {
                        System.out.println("Saldo: " + conta.getSaldo());
                    }
                    break;

                case 6:
                    System.out.print("CPF: ");
                    cpf = sc.nextLine();
                    conta = banco.buscarContaPorCpf(cpf);

                    if (conta instanceof ContaPoupanca) {
                        ContaPoupanca cp = (ContaPoupanca) conta;
                        System.out.println("Rendimento mensal: " + cp.simularRendimentoMensal());
                        System.out.println("Rendimento anual: " + cp.simularRendimentoAnual());
                    } else {
                        System.out.println("Conta não é poupança.");
                    }
                    break;

                case 0:
                    System.exit(0);
            }
        }
    }
}