import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        RestauranteApp app = new RestauranteApp(scanner);
        app.iniciar();
        scanner.close();
    }
}
