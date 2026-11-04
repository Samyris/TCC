import java.util.Random;
import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);
    static Random random = new Random();

    public static void main(String[] args) {
        System.out.println("=== RPG TURN-BASED ===");
        System.out.println("Escolha seu personagem:");
        System.out.println("1 - Guerreiro (HP: 120 | Força: 18 | Defesa: 12)");
        System.out.println("2 - Mago      (HP: 80  | Inteligência: 20 | Defesa: 6)");
        System.out.print("Opção: ");

        Character player, enemy;
        int choice = readInt(1, 2);

        if (choice == 1) {
            player = new Warrior();
            enemy = new Mage();
        } else {
            player = new Mage();
            enemy = new Warrior();
        }

        System.out.println("\nVocê escolheu: " + player.getName());
        System.out.println("Inimigo: " + enemy.getName());
        System.out.println("==============================\n");

        int turn = 1;
        while (player.isAlive() && enemy.isAlive()) {
            System.out.println("--- TURNO " + turn + " ---");
            player.printStatus();
            enemy.printStatus();

            // Turno do jogador
            System.out.println("\nSua vez! Escolha uma ação:");
            System.out.println("1 - Atacar");
            System.out.println("2 - Habilidade Especial (" + player.getSkillName() + ")");
            System.out.println("3 - Defender");
            System.out.print("Opção: ");

            int action = readInt(1, 3);
            System.out.println();

            switch (action) {
                case 1 -> player.attack(enemy);
                case 2 -> player.specialSkill(enemy);
                case 3 -> player.defend();
            }

            if (!enemy.isAlive()) break;

            // Turno do inimigo (IA simples)
            System.out.println();
            enemyTurn(enemy, player);

            // Reset defesa ao fim do turno
            player.resetDefense();
            enemy.resetDefense();

            // Tick do escudo mágico
            if (player instanceof Mage m) m.tickShield();
            if (enemy instanceof Mage m) m.tickShield();

            System.out.println();
            turn++;
        }

        System.out.println("\n=== FIM DE JOGO ===");
        if (player.isAlive()) System.out.println("Você venceu! Parabéns!");
        else System.out.println("Você foi derrotado. Tente novamente!");
    }

    static void enemyTurn(Character enemy, Character player) {
        int action = random.nextInt(3); // 0=atacar, 1=habilidade, 2=defender
        System.out.print("[" + enemy.getName() + "] ");
        switch (action) {
            case 0 -> enemy.attack(player);
            case 1 -> enemy.specialSkill(player);
            case 2 -> enemy.defend();
        }
    }

    static int readInt(int min, int max) {
        while (true) {
            try {
                int val = Integer.parseInt(scanner.nextLine().trim());
                if (val >= min && val <= max) return val;
            } catch (NumberFormatException ignored) {}
            System.out.print("Opção inválida. Digite entre " + min + " e " + max + ": ");
        }
    }
}
