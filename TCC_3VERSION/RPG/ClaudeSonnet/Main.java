import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        printTitle();
        boolean playAgain = true;

        while (playAgain) {
            Character player = chooseCharacter();
            Enemy enemy = chooseEnemy();

            System.out.println("\n" + "═".repeat(50));
            System.out.println("  ⚔️   BATALHA INICIADA! ⚔️");
            System.out.println("═".repeat(50));
            System.out.printf("  %s vs %s %s%n", player.getName(), enemy.getEmoji(), enemy.getName());
            System.out.println("═".repeat(50));
            pressEnter();

            boolean playerWon = runBattle(player, enemy);

            if (playerWon) {
                printVictory(player);
            } else {
                printDefeat(enemy);
            }

            playAgain = askPlayAgain();
        }

        System.out.println("\n  🏰 Obrigado por jogar! Até a próxima aventura!");
        scanner.close();
    }

    private static void printTitle() {
        System.out.println();
        System.out.println("  ╔════════════════════════════════════════════════╗");
        System.out.println("  ║                                                ║");
        System.out.println("  ║    ⚔️   RPG TURN-BASED  •  CHRONICLES OF DOOM  ║");
        System.out.println("  ║                                                ║");
        System.out.println("  ╚════════════════════════════════════════════════╝");
        System.out.println();
    }

    private static Character chooseCharacter() {
        System.out.println("  ┌─────────────────────────────────┐");
        System.out.println("  │    Escolha seu personagem:      │");
        System.out.println("  └─────────────────────────────────┘");
        System.out.println();

        Warrior sampleWarrior = new Warrior("Guerreiro");
        Mage sampleMage = new Mage("Mago");

        System.out.println(sampleWarrior);
        System.out.println();
        System.out.println(sampleMage);
        System.out.println();

        System.out.println("  [1] ⚔️   Guerreiro  |  [2] 🔮 Mago");
        System.out.print("  Escolha (1 ou 2): ");

        int choice = readInt(1, 2);

        System.out.print("\n  Digite o nome do seu personagem: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) name = (choice == 1) ? "Guerreiro" : "Mago";

        Character player = (choice == 1) ? new Warrior(name) : new Mage(name);

        System.out.println("\n  ✅ " + player.getName() + " está pronto para a batalha!");
        return player;
    }

    private static Enemy chooseEnemy() {
        System.out.println();
        System.out.println("  ┌─────────────────────────────────┐");
        System.out.println("  │    Escolha seu oponente:        │");
        System.out.println("  └─────────────────────────────────┘");
        System.out.println("  [1] 👺 Goblin Traiçoeiro  (Fácil)");
        System.out.println("  [2] 👹 Orc Selvagem        (Médio)");
        System.out.println("  [3] 🐉 Dragão Ancião       (Difícil)");
        System.out.print("  Escolha (1, 2 ou 3): ");

        int choice = readInt(1, 3);
        String[] types = {"goblin", "orc", "dragon"};
        Enemy enemy = new Enemy(types[choice - 1]);

        System.out.println("\n  ⚠️  " + enemy.getEmoji() + " " + enemy.getName() + " aparece!");
        return enemy;
    }

    private static boolean runBattle(Character player, Enemy enemy) {
        int turn = 1;

        while (player.isAlive() && enemy.isAlive()) {
            printBattleHeader(turn, player, enemy);
            playerTurn(player, enemy);

            if (!enemy.isAlive()) break;

            System.out.println("\n" + "─".repeat(50));
            System.out.println("  " + enemy.getEmoji() + "  TURNO DO INIMIGO");
            System.out.println("─".repeat(50));
            enemy.performAction(player);
            enemy.resetDefense();

            player.resetDefense();
            turn++;
            pressEnter();
        }

        return player.isAlive();
    }

    private static void printBattleHeader(int turn, Character player, Enemy enemy) {
        System.out.println("\n" + "═".repeat(50));
        System.out.println("  🎲 TURNO " + turn);
        System.out.println("═".repeat(50));
        System.out.println("  STATUS:");
        player.printStatus();
        enemy.printStatus();
        System.out.println("─".repeat(50));
    }

    private static void playerTurn(Character player, Character enemy) {
        System.out.println("  🎮 SEU TURNO — O que deseja fazer?");
        System.out.println();
        System.out.println("  [1] ⚔️   Atacar");

        if (player.isSpecialReady()) {
            System.out.println("  [2] ✨  Habilidade Especial");
        } else {
            System.out.println("  [2] ✨  Habilidade Especial  (Recarga: " + player.getSpecialCooldown() + " turnos)");
        }

        System.out.println("  [3] 🛡️   Defender");
        System.out.print("  Ação (1, 2 ou 3): ");

        int action = readInt(1, 3);

        switch (action) {
            case 1:
                player.attack(enemy);
                break;
            case 2:
                player.useSpecial(enemy);
                break;
            case 3:
                player.defend();
                break;
        }
    }

    private static void printVictory(Character player) {
        System.out.println();
        System.out.println("  ╔══════════════════════════════════════╗");
        System.out.println("  ║   🏆  VITÓRIA! VOCÊ VENCEU!  🏆      ║");
        System.out.println("  ╠══════════════════════════════════════╣");
        System.out.printf ("  ║  %s sobreviveu com %d/%d HP!%n", player.getName(), player.getHp(), player.getMaxHp());
        System.out.println("  ║  Você é um verdadeiro herói! ⚔️       ║");
        System.out.println("  ╚══════════════════════════════════════╝");
    }

    private static void printDefeat(Enemy enemy) {
        System.out.println();
        System.out.println("  ╔══════════════════════════════════════╗");
        System.out.println("  ║   💀  DERROTA! VOCÊ FOI DERROTADO!   ║");
        System.out.println("  ╠══════════════════════════════════════╣");
        System.out.println("  ║  " + enemy.getEmoji() + " " + enemy.getName() + " venceu esta batalha!");
        System.out.println("  ║  Tente novamente, aventureiro...     ║");
        System.out.println("  ╚══════════════════════════════════════╝");
    }

    private static boolean askPlayAgain() {
        System.out.println();
        System.out.print("  Jogar novamente? (1=Sim / 2=Não): ");
        return readInt(1, 2) == 1;
    }

    private static int readInt(int min, int max) {
        while (true) {
            try {
                String line = scanner.nextLine().trim();
                int value = Integer.parseInt(line);
                if (value >= min && value <= max) return value;
                System.out.print("  ⚠️  Digite um número entre " + min + " e " + max + ": ");
            } catch (NumberFormatException e) {
                System.out.print("  ⚠️  Entrada inválida. Digite um número: ");
            }
        }
    }

    private static void pressEnter() {
        System.out.print("\n  [ Pressione ENTER para continuar... ]");
        scanner.nextLine();
    }
}
