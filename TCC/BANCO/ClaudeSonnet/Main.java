
public class Main {
    public static void main(String[] args) {
        BankService bankService = new BankService();
        BankingUI ui = new BankingUI(bankService);
        ui.start();
    }
}
