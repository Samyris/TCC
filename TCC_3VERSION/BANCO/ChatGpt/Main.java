import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Banco banco = new Banco();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n1 - Criar Cliente");
            System.out.println("2 - Depositar");
            System.out.println("3 - Sacar");
            System.out.println("4 - Transferir");
            System.out.println("5 - Consultar Saldo");
            System.out.println("6 - Simular Poupança");
            System.out.println("0 - Sair");

            int opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Nome: ");
                    String nome = scanner.nextLine();

                    System.out.print("CPF: ");
                    String cpf = scanner.nextLine();

                    System.out.println("Tipo (1 - Corrente | 2 - Poupança): ");
                    int tipo = scanner.nextInt();

                    Cliente cliente = new Cliente(nome, cpf);

                    if (tipo == 1) {
                        banco.adicionarConta(new ContaCorrente(cliente));
                    } else {
                        System.out.print("Taxa de juros (ex: 0.01): ");
                        double taxa = scanner.nextDouble();
                        banco.adicionarConta(new ContaPoupanca(cliente, taxa));
                    }

                    break;

                case 2:
                    System.out.print("CPF: ");
                    cpf = scanner.nextLine();
                    Conta contaDep = banco.buscarContaPorCpf(cpf);

                    if (contaDep != null) {
                        System.out.print("Valor: ");
                        double valor = scanner.nextDouble();
                        contaDep.depositar(valor);
                    }
                    break;

                case 3:
                    System.out.print("CPF: ");
                    cpf = scanner.nextLine();
                    Conta contaSaque = banco.buscarContaPorCpf(cpf);

                    if (contaSaque != null) {
                        System.out.print("Valor: ");
                        double valor = scanner.nextDouble();
                        contaSaque.sacar(valor);
                    }
                    break;

                case 4:
                    System.out.print("CPF origem: ");
                    String cpfOrigem = scanner.nextLine();

                    System.out.print("CPF destino: ");
                    String cpfDestino = scanner.nextLine();

                    Conta origem = banco.buscarContaPorCpf(cpfOrigem);
                    Conta destino = banco.buscarContaPorCpf(cpfDestino);

                    if (origem instanceof ContaCorrente && destino != null) {
                        System.out.print("Valor: ");
                        double valor = scanner.nextDouble();
                        ((ContaCorrente) origem).transferir(destino, valor);
                    } else {
                        System.out.println("Transferência inválida.");
                    }
                    break;

                case 5:
                    System.out.print("CPF: ");
                    cpf = scanner.nextLine();
                    Conta contaSaldo = banco.buscarContaPorCpf(cpf);

                    if (contaSaldo != null) {
                        System.out.println("Saldo: " + contaSaldo.consultarSaldo());
                    }
                    break;

                case 6:
                    System.out.print("CPF: ");
                    cpf = scanner.nextLine();
                    Conta conta = banco.buscarContaPorCpf(cpf);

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