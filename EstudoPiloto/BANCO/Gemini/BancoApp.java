import java.util.Scanner;

public class BancoApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Bem-vindo ao JavaBank!");
        System.out.print("Nome do Cliente: ");
        Cliente cliente = new Cliente(sc.nextLine());

        System.out.println("Escolha: 1-Corrente | 2-Poupança");
        int opcao = sc.nextInt();

        if (opcao == 2) {
            ContaPoupanca cp = new ContaPoupanca(cliente);
            cp.depositar(1000);
            System.out.println("Saldo: " + cp.getSaldo());
            cp.simularRendimento(1);  // Mensal
            cp.simularRendimento(12); // Anual
        } else {
            ContaCorrente cc = new ContaCorrente(cliente);
            cc.depositar(500);
            System.out.println("Saldo CC: " + cc.getSaldo());
        }
    }
}