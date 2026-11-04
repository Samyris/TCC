import java.util.ArrayList;
import java.util.Scanner;

public class SistemaBancario {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Conta> contas = new ArrayList<>();

        while (true) {
            System.out.println("\n--- SISTEMA BANCÁRIO ---");
            System.out.println("1. Criar Conta");
            System.out.println("2. Depositar");
            System.out.println("3. Sacar");
            System.out.println("4. Transferir (Apenas Corrente)");
            System.out.println("5. Simular Rendimento (Poupança)");
            System.out.println("6. Consultar Saldo");
            System.out.println("0. Sair");
            int opcao = sc.nextInt();
            sc.nextLine(); 

            if (opcao == 0) break;

            switch (opcao) {
                case 1:
                    System.out.print("Nome do titular: ");
                    String nome = sc.nextLine();
                    System.out.print("Tipo (1-Corrente, 2-Poupança): ");
                    int tipo = sc.nextInt();
                    if (tipo == 1) contas.add(new ContaCorrente(nome));
                    else contas.add(new ContaPoupanca(nome));
                    break;

                case 2:
                    System.out.print("Índice da conta: ");
                    int idxDep = sc.nextInt();
                    System.out.print("Valor: ");
                    contas.get(idxDep).depositar(sc.nextDouble());
                    break;

                case 3:
                    System.out.print("Índice da conta: ");
                    int idxSac = sc.nextInt();
                    System.out.print("Valor: ");
                    contas.get(idxSac).sacar(sc.nextDouble());
                    break;

                case 4:
                    System.out.print("Índice Origem (Corrente): ");
                    int ori = sc.nextInt();
                    System.out.print("Índice Destino: ");
                    int des = sc.nextInt();
                    System.out.print("Valor: ");
                    double vTrans = sc.nextDouble();
                    if (contas.get(ori) instanceof ContaCorrente) {
                        ((ContaCorrente) contas.get(ori)).transferir(vTrans, contas.get(des));
                    } else {
                        System.out.println("Erro: Apenas conta corrente transfere.");
                    }
                    break;

                case 5:
                    System.out.print("Índice da conta Poupança: ");
                    int idxP = sc.nextInt();
                    if (contas.get(idxP) instanceof ContaPoupanca) {
                        System.out.println("Simulação: 1 para Mensal, 12 para Anual.");
                        int meses = sc.nextInt();
                        ((ContaPoupanca) contas.get(idxP)).simularRendimento(meses);
                    }
                    break;

                case 6:
                    for (int i = 0; i < contas.size(); i++) {
                        System.out.print("[" + i + "] ");
                        contas.get(i).exibirInfo();
                    }
                    break;
            }
        }
        sc.close();
    }
}