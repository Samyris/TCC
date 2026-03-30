import java.util.Scanner;

public class Game {
    private static Scanner scanner = new Scanner(System.in);
    private static final String[] ENEMY_TYPES = {"GOBLIN", "ORC", "LICH", "DRAGON"};

    public static void main(String[] args) {
        printBanner();
        pause(500);

        boolean playAgain = true;
        while (playAgain) {
            runGame();
            System.out.print("\n" + Colors.CYAN + "Deseja jogar novamente? (s/n): " + Colors.RESET);
            String choice = scanner.nextLine().trim().toLowerCase();
            playAgain = choice.equals("s") || choice.equals("sim");
        }

        System.out.println(Colors.YELLOW + "\n  Até a próxima aventura, herói! ⚔\n" + Colors.RESET);
    }

    private static void runGame() {
        Character player = chooseCharacter();
        System.out.println("\n" + Colors.GREEN + Colors.BOLD +
                "  ✔ " + player.getName() + " o " + player.getClassName() + " entra na arena!\n" + Colors.RESET);
        pause(800);

        int round = 1;
        for (String enemyType : ENEMY_TYPES) {
            Enemy enemy = new Enemy(enemyType);
            boolean won = runBattle(player, enemy, round);
            round++;

            if (!won) {
                printDefeat(player);
                return;
            }

            if (!player.isAlive()) break;

            if (round <= ENEMY_TYPES.length) {
                System.out.println(Colors.GREEN + Colors.BOLD +
                        "\n  ✦ Vitória! Prepare-se para o próximo inimigo...\n" + Colors.RESET);
                // Small heal between fights
                int heal = player.getMaxHp() / 5;
                player.hp = Math.min(player.getMaxHp(), player.getHp() + heal);
                System.out.println(Colors.GREEN + "  ❤  " + player.getName() + " recuperou " + heal + " HP! HP atual: " + player.getHp() + Colors.RESET);
                pause(1200);
            }
        }

        if (player.isAlive()) printVictory(player);
    }

    private static boolean runBattle(Character player, Enemy enemy, int round) {
        printBattleHeader(player, enemy, round);
        pause(600);

        int turn = 1;
        while (player.isAlive() && enemy.isAlive()) {
            printTurnHeader(turn);
            printBattleStatus(player, enemy);

            // Player turn
            System.out.println(Colors.BOLD + "\n  ─── Seu turno ───" + Colors.RESET);
            int action = getPlayerAction(player);
            executePlayerAction(action, player, enemy);

            if (!enemy.isAlive()) break;

            // Enemy turn
            pause(700);
            System.out.println(Colors.BOLD + "\n  ─── Turno do inimigo ───" + Colors.RESET);
            enemy.resetTurnState();
            enemy.decideAndAct(player);

            // End of turn cleanup
            player.resetTurnState();
            if (player instanceof Mage mage) mage.reduceCooldown();

            turn++;
            pause(500);
            printSeparator();
        }

        return player.isAlive();
    }

    private static int getPlayerAction(Character player) {
        while (true) {
            System.out.println();
            System.out.println(Colors.CYAN + "  [1] ⚔  Atacar" + Colors.RESET);
            System.out.println(Colors.PURPLE + "  [2] ★  Usar Habilidade Especial" + Colors.RESET);
            System.out.println(Colors.BLUE + "  [3] 🛡  Defender" + Colors.RESET);
            System.out.println(Colors.WHITE + "  [4] ℹ  Ver detalhes das habilidades" + Colors.RESET);
            System.out.print("\n  Escolha: ");

            try {
                String input = scanner.nextLine().trim();
                int choice = Integer.parseInt(input);
                if (choice >= 1 && choice <= 4) {
                    return choice;
                }
            } catch (NumberFormatException ignored) {}

            System.out.println(Colors.RED + "  Opção inválida! Digite 1, 2, 3 ou 4." + Colors.RESET);
        }
    }

    private static void executePlayerAction(int action, Character player, Character enemy) {
        System.out.println();
        switch (action) {
            case 1 -> {
                int dmg = player.attack();
                enemy.receiveDamage(dmg);
            }
            case 2 -> player.specialSkill(enemy);
            case 3 -> player.defend();
            case 4 -> {
                System.out.println(Colors.BOLD + "  ─── Suas Habilidades ───" + Colors.RESET);
                player.printSkillDescription();
                // Re-ask action
                int newAction = getPlayerAction(player);
                executePlayerAction(newAction, player, enemy);
            }
        }
    }

    private static Character chooseCharacter() {
        System.out.println(Colors.BOLD + Colors.YELLOW + "\n  ╔══════════════════════════════╗" + Colors.RESET);
        System.out.println(Colors.BOLD + Colors.YELLOW +   "  ║     ESCOLHA SEU HERÓI        ║" + Colors.RESET);
        System.out.println(Colors.BOLD + Colors.YELLOW +   "  ╚══════════════════════════════╝\n" + Colors.RESET);

        System.out.println(Colors.BOLD + "  [1] ⚔  Guerreiro" + Colors.RESET);
        System.out.println("      HP: 120 | Força: 18 | Inteligência: 5 | Defesa: 12");
        System.out.println("      Especial: 🔥 Fúria Devastadora — Dano duplo (3 cargas)");
        System.out.println("      Defesa: Guarda Inabalável — Dobra a defesa por 1 turno\n");

        System.out.println(Colors.BOLD + "  [2] 🔮 Mago" + Colors.RESET);
        System.out.println("      HP: 80  | Força: 7  | Inteligência: 20 | Defesa: 6");
        System.out.println("      Especial: ⚡ Explosão Arcana — Dano mágico massivo (recarga 2T)");
        System.out.println("      Defesa: 🛡  Escudo de Mana — Alta defesa mágica (3 cargas)\n");

        System.out.print("  Sua escolha (1 ou 2): ");

        String playerName;
        int classChoice;

        while (true) {
            try {
                classChoice = Integer.parseInt(scanner.nextLine().trim());
                if (classChoice == 1 || classChoice == 2) break;
            } catch (NumberFormatException ignored) {}
            System.out.print(Colors.RED + "  Opção inválida! Digite 1 ou 2: " + Colors.RESET);
        }

        System.out.print("  Digite o nome do seu herói: ");
        playerName = scanner.nextLine().trim();
        if (playerName.isEmpty()) playerName = classChoice == 1 ? "Thorin" : "Gandalf";

        return classChoice == 1 ? new Warrior(playerName) : new Mage(playerName);
    }

    private static void printBattleHeader(Character player, Enemy enemy, int round) {
        System.out.println("\n" + Colors.BOLD + Colors.RED);
        System.out.println("  ╔══════════════════════════════════════╗");
        System.out.printf("  ║  BATALHA %d: %-27s║%n", round, enemy.getName());
        System.out.println("  ╚══════════════════════════════════════╝" + Colors.RESET);
        System.out.println(Colors.YELLOW + "  " + player.getIcon() + " " + player.getName() +
                " vs " + enemy.getIcon() + " " + enemy.getName() + Colors.RESET + "\n");
    }

    private static void printTurnHeader(int turn) {
        System.out.println("\n" + Colors.BOLD + Colors.CYAN +
                "  ══════ TURNO " + turn + " ══════" + Colors.RESET);
    }

    private static void printBattleStatus(Character player, Character enemy) {
        System.out.println();
        player.printStatus();
        enemy.printStatus();
    }

    private static void printSeparator() {
        System.out.println(Colors.WHITE + "  ──────────────────────────────" + Colors.RESET);
    }

    private static void printBanner() {
        System.out.println(Colors.YELLOW + Colors.BOLD);
        System.out.println("  ██████╗ ██████╗  ██████╗ ");
        System.out.println("  ██╔══██╗██╔══██╗██╔════╝ ");
        System.out.println("  ██████╔╝██████╔╝██║  ███╗");
        System.out.println("  ██╔══██╗██╔═══╝ ██║   ██║");
        System.out.println("  ██║  ██║██║     ╚██████╔╝");
        System.out.println("  ╚═╝  ╚═╝╚═╝      ╚═════╝ ");
        System.out.println(Colors.RESET + Colors.CYAN + Colors.BOLD);
        System.out.println("  ══  TURN-BASED RPG  ══");
        System.out.println("  Java Edition — Arena das Sombras");
        System.out.println(Colors.RESET);
    }

    private static void printVictory(Character player) {
        System.out.println(Colors.GREEN + Colors.BOLD);
        System.out.println("\n  ╔══════════════════════════════════════╗");
        System.out.println("  ║          🏆 VITÓRIA TOTAL! 🏆         ║");
        System.out.println("  ╚══════════════════════════════════════╝");
        System.out.println(Colors.RESET + Colors.GREEN);
        System.out.println("  " + player.getIcon() + " " + player.getName() + " derrotou todos os inimigos!");
        System.out.println("  O reino está salvo graças à sua coragem!\n" + Colors.RESET);
    }

    private static void printDefeat(Character player) {
        System.out.println(Colors.RED + Colors.BOLD);
        System.out.println("\n  ╔══════════════════════════════════════╗");
        System.out.println("  ║            💀 DERROTA... 💀           ║");
        System.out.println("  ╚══════════════════════════════════════╝");
        System.out.println(Colors.RESET + Colors.RED);
        System.out.println("  " + player.getName() + " caiu em batalha...");
        System.out.println("  As trevas consumiram o reino.\n" + Colors.RESET);
    }

    private static void pause(int ms) {
        try { Thread.sleep(ms); } catch (InterruptedException ignored) {}
    }
}
