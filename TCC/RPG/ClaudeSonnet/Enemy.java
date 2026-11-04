import java.util.Random;

public class Enemy extends Character {
    private Random rand = new Random();
    private String type;
    private int specialCooldown = 0;

    public Enemy(String type) {
        super(getNameFor(type), getHpFor(type), getStrFor(type), getIntFor(type), getDefFor(type));
        this.type = type;
    }

    private static String getNameFor(String t) {
        return switch(t) {
            case "orc"    -> "Orc Guerreiro";
            case "dragon" -> "Dragão Ancião";
            case "lich"   -> "Lich das Sombras";
            default       -> "Monstro";
        };
    }
    private static int getHpFor(String t)  { return switch(t){ case "dragon"->180; case "lich"->100; default->100; }; }
    private static int getStrFor(String t) { return switch(t){ case "dragon"->20;  case "orc"->14;   default->10; }; }
    private static int getIntFor(String t) { return switch(t){ case "lich"->18;    default->5; }; }
    private static int getDefFor(String t) { return switch(t){ case "dragon"->10;  case "orc"->8;    default->6; }; }

    @Override
    public int attack() {
        int dmg = strength + rand.nextInt(6) + 1;
        String icon = switch(type) {
            case "dragon" -> "🔥";
            case "lich"   -> "💀";
            default       -> "🪓";
        };
        System.out.printf("%s%s  %s ataca! %d de dano!%s%n",
            Colors.RED, icon, name, dmg, Colors.RESET);
        return dmg;
    }

    @Override
    public String useSpecialSkill(Character target) {
        int dmg = (strength + intelligence) + rand.nextInt(12) + 5;
        String skill = switch(type) {
            case "dragon" -> "Bafo de Fogo";
            case "lich"   -> "Toque da Morte";
            default       -> "Golpe Brutal";
        };
        System.out.printf("%s%s╔════════════════════════╗%n", Colors.BOLD, Colors.RED);
        System.out.printf("║  💥 %-19s║%n", skill.toUpperCase() + "! ");
        System.out.printf("╚════════════════════════╝%s%n", Colors.RESET);
        target.receiveDamage(dmg);
        return Colors.RED + name + " usou " + skill + "!" + Colors.RESET;
    }

    // AI decision logic
    public void takeTurn(Character player) {
        System.out.printf("%n%s--- Turno do %s ---%s%n", Colors.RED, name, Colors.RESET);

        if (specialCooldown > 0) specialCooldown--;

        double hpRatio = (double) hp / maxHp;

        // If low HP, sometimes defend
        if (hpRatio < 0.3 && rand.nextInt(3) == 0) {
            defend();
            return;
        }

        // Use special every ~3 turns
        if (specialCooldown == 0 && rand.nextInt(3) == 0) {
            specialCooldown = 3;
            useSpecialSkill(player);
            return;
        }

        int dmg = attack();
        player.receiveDamage(dmg);
    }

    public String getIcon() {
        return switch(type) {
            case "dragon" -> "🐉";
            case "lich"   -> "💀";
            default       -> "👹";
        };
    }

    public String getDescription() {
        return switch(type) {
            case "dragon" -> "Um dragão ancestral com escamas impenetráveis e fogo devastador";
            case "lich"   -> "Um feiticeiro morto-vivo com poderes necromânticos aterrorizantes";
            default       -> "Um orc brutal de força descomunal e sede de batalha";
        };
    }
}
