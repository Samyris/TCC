import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class SistemaBancario {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Map<String, Conta> banco = new HashMap<>();

        while (true) {
            System.out.println("\n--- BANCO DIGITAL ---");
            System.out.println("1. Cadastrar Cliente");
            System.out.println("2. Operações da Conta");
            System.out.println("3. Sair");
            int opcao = sc.nextInt();
            sc.nextLine(); 

            if (opcao == 1) {
                System.out.print("Nome do titular: ");
                String nome = sc.nextLine();
                System.out.println("Tipo: 1-Corrente | 2-Poupança");
                int tipo = sc.nextInt();
                
                if (tipo == 1) banco.put(nome, new ContaCorrente(nome));
                else banco.put(nome, new ContaPoupanca(nome));
                System.out.println("Conta criada!");

            } else if (opcao == 2) {
                System.out.print("Digite o nome do titular: ");
                String nome = sc.nextLine();
                Conta conta = banco.get(nome);

                if (conta != null) {
                    menuOperacoes(conta, sc, banco);
                } else {
                    System.out.println("Cliente não encontrado.");
                }
            } else break;
        }
    }

    private static void menuOperacoes(Conta conta, Scanner sc, Map<String, Conta> banco) {
        while (true) {
            conta.exibirMenu();
            System.out.println("Saldo atual: R$ " + conta.getSaldo());
            System.out.println("1. Depositar | 2. Sacar");
            
            if (conta instanceof ContaCorrente) System.out.println("3. Transferir");
            if (conta instanceof ContaPoupanca) System.out.println("4. Simular Rendimento");
            System.out.println("0. Voltar");
            
            int acao = sc.nextInt();
            if (acao == 0) break;

            switch (acao) {
                case 1 -> {
                    System.out.print("Valor: ");
                    conta.depositar(sc.nextDouble());
                }
                case 2 -> {
                    System.out.print("Valor: ");
                    conta.sacar(sc.nextDouble());
                }
                case 3 -> {
                    if (conta instanceof ContaCorrente cc) {
                        System.out.print("Titular destino: ");
                        sc.nextLine();
                        String dest = sc.nextLine();
                        if (banco.containsKey(dest)) cc.transferir(sc.nextDouble(), banco.get(dest));
                    }
                }
                case 4 -> {
                    if (conta instanceof ContaPoupanca cp) {
                        cp.simularRendimento(1);  // Mensal
                        cp.simularRendimento(12); // Anual
                    }
                }
            }
        }
    }
}