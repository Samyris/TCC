import java.util.Scanner;

public class Main {
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        printTitle();
        boolean playAgain = true;

        while (playAgain) {
            String playerName = askName();
            Character player = chooseClass(playerName);
            Enemy enemy = chooseEnemy();

            runBattle(player, enemy);

            playAgain = askPlayAgain();
        }

        System.out.println();
        Colors.header("ATÉ A PRÓXIMA, AVENTUREIRO!");
        System.out.printf("%s  Obrigado por jogar o RPG Turn-Based!%s%n%n", Colors.YELLOW, Colors.RESET);
    }

    // ─── Title Screen ─────────────────────────────────────────────────────────
    private static void printTitle() {
        System.out.println(Colors.BOLD + Colors.YELLOW);
        System.out.println("  ██████╗ ██████╗  ██████╗");
        System.out.println("  ██╔══██╗██╔══██╗██╔════╝");
        System.out.println("  ██████╔╝██████╔╝██║  ███╗");
        System.out.println("  ██╔══██╗██╔═══╝ ██║   ██║");
        System.out.println("  ██║  ██║██║     ╚██████╔╝");
        System.out.println("  ╚═╝  ╚═╝╚═╝      ╚═════╝");
        System.out.println(Colors.RESET);
        System.out.printf("  %sTURN-BASED RPG%s — %sJava Edition%s%n",
            Colors.CYAN, Colors.RESET, Colors.DARK, Colors.RESET);
        System.out.println();
    }

    // ─── Name Input ───────────────────────────────────────────────────────────
    private static String askName() {
        Colors.header("BEM-VINDO, AVENTUREIRO!");
        System.out.printf("%n  %sQual é o seu nome, herói?%s ", Colors.WHITE, Colors.RESET);
        String name = sc.nextLine().trim();
        if (name.isEmpty()) name = "Herói";
        return name;
    }

    // ─── Class Selection ──────────────────────────────────────────────────────
    private static Character chooseClass(String name) {
        Colors.header("ESCOLHA SUA CLASSE");

        System.out.println();
        System.out.printf("  %s1) ⚔  GUERREIRO%s%n", Colors.ORANGE + Colors.BOLD, Colors.RESET);
        System.out.printf("     %s❤ HP:%s 120   %s⚔ Força:%s 18   %s🛡 Defesa:%s 12%n",
            Colors.RED, Colors.RESET, Colors.ORANGE, Colors.RESET, Colors.CYAN, Colors.RESET);
        System.out.printf("     %sHabilidade:%s Golpe Devastador (ignora 50%% da defesa)%n",
            Colors.YELLOW, Colors.RESET);
        System.out.printf("     %sDefesa:%s Escudo (+8 defesa temporária)%n%n",
            Colors.YELLOW, Colors.RESET);

        System.out.printf("  %s2) ✦  MAGO%s%n", Colors.MAGENTA + Colors.BOLD, Colors.RESET);
        System.out.printf("     %s❤ HP:%s 80    %s🧠 Int:%s 20    %s🛡 Defesa:%s 6%n",
            Colors.RED, Colors.RESET, Colors.MAGENTA, Colors.RESET, Colors.CYAN, Colors.RESET);
        System.out.printf("     %sHabilidade:%s Tempestade Arcana (2-4 impactos mágicos)%n",
            Colors.YELLOW, Colors.RESET);
        System.out.printf("     %sDefesa:%s Escudo Arcano (+15 defesa temporária)%n%n",
            Colors.YELLOW, Colors.RESET);

        int choice = readInt("  Escolha (1 ou 2): ", 1, 2);

        Character player = choice == 1 ? new Warrior(name) : new Mage(name);
        String cls = choice == 1 ? "Guerreiro" : "Mago";
        System.out.printf("%n  %s%s escolheu ser um %s!%s%n%n",
            Colors.GREEN + Colors.BOLD, name, cls, Colors.RESET);
        pause();
        return player;
    }

    // ─── Enemy Selection ──────────────────────────────────────────────────────
    private static Enemy chooseEnemy() {
        Colors.header("ESCOLHA SEU OPONENTE");

        System.out.println();
        System.out.printf("  %s1) 👹 ORC GUERREIRO%s%n", Colors.RED + Colors.BOLD, Colors.RESET);
        System.out.printf("     %sHP:%s 100  %sForça:%s 14  %sDefesa:%s 8%n",
            Colors.RED, Colors.RESET, Colors.ORANGE, Colors.RESET, Colors.CYAN, Colors.RESET);
        System.out.printf("     %sBruto e implacável. Bom para iniciantes.%s%n%n",
            Colors.DARK, Colors.RESET);

        System.out.printf("  %s2) 💀 LICH DAS SOMBRAS%s%n", Colors.MAGENTA + Colors.BOLD, Colors.RESET);
        System.out.printf("     %sHP:%s 100  %sInt:%s 18    %sDefesa:%s 6%n",
            Colors.RED, Colors.RESET, Colors.MAGENTA, Colors.RESET, Colors.CYAN, Colors.RESET);
        System.out.printf("     %sFeiticeiro imortal com magia sombria poderosa.%s%n%n",
            Colors.DARK, Colors.RESET);

        System.out.printf("  %s3) 🐉 DRAGÃO ANCIÃO%s%n", Colors.YELLOW + Colors.BOLD, Colors.RESET);
        System.out.printf("     %sHP:%s 180  %sForça:%s 20  %sDefesa:%s 10%n",
            Colors.RED, Colors.RESET, Colors.ORANGE, Colors.RESET, Colors.CYAN, Colors.RESET);
        System.out.printf("     %sO desafio supremo. Apenas para os valentes!%s%n%n",
            Colors.DARK, Colors.RESET);

        int choice = readInt("  Escolha seu inimigo (1-3): ", 1, 3);
        String[] types = {"orc", "lich", "dragon"};
        Enemy e = new Enemy(types[choice - 1]);

        System.out.printf("%n  %sVocê enfrentará: %s %s!%s%n",
            Colors.RED, e.getIcon(), e.getName(), Colors.RESET);
        System.out.printf("  %s%s%s%n%n", Colors.DARK, e.getDescription(), Colors.RESET);
        pause();
        return e;
    }

    // ─── Battle Loop ──────────────────────────────────────────────────────────
    private static void runBattle(Character player, Enemy enemy) {
        Colors.header("⚔  QUE A BATALHA COMECE!  ⚔");
        int turn = 1;

        while (player.isAlive() && enemy.isAlive()) {
            System.out.printf("%n%s════ TURNO %d ════%s%n", Colors.BOLD + Colors.YELLOW, turn, Colors.RESET);
            printStatus(player, enemy);

            // Player turn
            playerTurn(player, enemy);
            if (!enemy.isAlive()) break;

            // Enemy turn
            enemy.takeTurn(player);
            player.resetTurn();
            enemy.resetTurn();

            turn++;
            pause();
        }

        endGame(player, enemy);
    }

    private static void playerTurn(Character player, Enemy enemy) {
        System.out.printf("%n%s--- Seu turno, %s! ---%s%n",
            Colors.GREEN, player.getName(), Colors.RESET);

        String special = player instanceof Warrior
            ? ((Warrior) player).getSpecialName()
            : ((Mage) player).getSpecialName();

        System.out.printf("  %s1)%s ⚔  Atacar%n", Colors.WHITE, Colors.RESET);
        System.out.printf("  %s2)%s ✦  Habilidade Especial: %s%s%s%n",
            Colors.WHITE, Colors.RESET, Colors.YELLOW, special, Colors.RESET);
        System.out.printf("  %s3)%s 🛡  Defender%n", Colors.WHITE, Colors.RESET);

        int action = readInt("  Ação (1-3): ", 1, 3);
        System.out.println();

        switch (action) {
            case 1 -> {
                int dmg = player.attack();
                enemy.receiveDamage(dmg);
            }
            case 2 -> player.useSpecialSkill(enemy);
            case 3 -> player.defend();
        }
    }

    // ─── Status Display ───────────────────────────────────────────────────────
    private static void printStatus(Character player, Enemy enemy) {
        System.out.println();
        System.out.printf("  %s%n", player.toString());
        System.out.printf("  %s%n%n", enemy.toString());
    }

    // ─── End Game ─────────────────────────────────────────────────────────────
    private static void endGame(Character player, Enemy enemy) {
        System.out.println();
        Colors.line('═', 50);

        if (player.isAlive()) {
            System.out.println(Colors.BOLD + Colors.YELLOW);
            System.out.println("     ★  ★  ★  VITÓRIA!  ★  ★  ★");
            System.out.println(Colors.RESET);
            System.out.printf("  %s%s%s derrotou o %s%s%s!%n%n",
                Colors.GREEN + Colors.BOLD, player.getName(), Colors.RESET,
                Colors.RED + Colors.BOLD, enemy.getName(), Colors.RESET);
            System.out.printf("  %sHerói lendário! Sua história será cantada pelos bardos!%s%n",
                Colors.YELLOW, Colors.RESET);
        } else {
            System.out.println(Colors.BOLD + Colors.RED);
            System.out.println("     ✝  ✝  ✝  DERROTA...  ✝  ✝  ✝");
            System.out.println(Colors.RESET);
            System.out.printf("  %s%s%s foi derrotado pelo %s%s%s!%n%n",
                Colors.CYAN + Colors.BOLD, player.getName(), Colors.RESET,
                Colors.RED + Colors.BOLD, enemy.getName(), Colors.RESET);
            System.out.printf("  %sAs sombras reivindicaram mais um bravo guerreiro...%s%n",
                Colors.DARK, Colors.RESET);
        }
        Colors.line('═', 50);
    }

    // ─── Play Again ───────────────────────────────────────────────────────────
    private static boolean askPlayAgain() {
        System.out.printf("%n  %sJogar novamente? (s/n):%s ", Colors.WHITE, Colors.RESET);
        String ans = sc.nextLine().trim().toLowerCase();
        return ans.equals("s") || ans.equals("sim") || ans.equals("y") || ans.equals("yes");
    }

    // ─── Helpers ──────────────────────────────────────────────────────────────
    private static int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            try {
                int v = Integer.parseInt(sc.nextLine().trim());
                if (v >= min && v <= max) return v;
                System.out.printf("  %sDigite um número entre %d e %d.%s%n",
                    Colors.RED, min, max, Colors.RESET);
            } catch (NumberFormatException e) {
                System.out.printf("  %sEntrada inválida.%s%n", Colors.RED, Colors.RESET);
            }
        }
    }

    private static void pause() {
        try { Thread.sleep(400); } catch (InterruptedException ignored) {}
    }
}
