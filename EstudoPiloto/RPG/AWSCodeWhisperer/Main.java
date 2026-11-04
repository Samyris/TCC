import java.util.Random;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final Random random = new Random();

    public static void main(String[] args) {
        System.out.println("=== RPG TURN-BASED ===");
        System.out.println("Escolha seu personagem:");
        System.out.println("1 - Guerreiro (HP:120 | FOR:20 | DEF:15)");
        System.out.println("2 - Mago      (HP:80  | INT:25 | DEF:8)");
        System.out.print("Opção: ");

        Character player = readChoice() == 1 ? new Warrior("Guerreiro") : new Mage("Mago");
        Character enemy = player instanceof Warrior ? new Mage("Mago Inimigo") : new Warrior("Guerreiro Inimigo");

        System.out.println("\nVocê escolheu: " + player.getStatus());
        System.out.println("Inimigo: " + enemy.getStatus());
        System.out.println("\n--- BATALHA INICIADA ---\n");

        int turn = 1;
        while (player.isAlive() && enemy.isAlive()) {
            System.out.println("=== TURNO " + turn++ + " ===");
            System.out.println(player.getStatus());
            System.out.println(enemy.getStatus());

            playerTurn(player, enemy);
            if (enemy.isAlive()) enemyTurn(enemy, player);

            player.resetTurn();
            enemy.resetTurn();
            System.out.println();
        }

        System.out.println("=== FIM DE JOGO ===");
        System.out.println(player.isAlive() ? "Você VENCEU!" : "Você PERDEU!");
    }

    private static void playerTurn(Character player, Character enemy) {
        System.out.println("\nSua vez! Escolha uma ação:");
        System.out.println("1 - Atacar");
        System.out.println("2 - Habilidade Especial");
        System.out.println("3 - Defender");
        System.out.print("Opção: ");

        switch (readChoice()) {
            case 1 -> player.attack(enemy);
            case 2 -> player.useSpecialSkill(enemy);
            case 3 -> player.defend();
            default -> { System.out.println("Opção inválida. Atacando..."); player.attack(enemy); }
        }
    }

    private static void enemyTurn(Character enemy, Character player) {
        System.out.println("\nTurno do inimigo:");
        int action = random.nextInt(3);
        switch (action) {
            case 0 -> enemy.attack(player);
            case 1 -> enemy.useSpecialSkill(player);
            case 2 -> enemy.defend();
        }
    }

    private static int readChoice() {
        try { return Integer.parseInt(scanner.nextLine().trim()); }
        catch (NumberFormatException e) { return -1; }
    }
}
