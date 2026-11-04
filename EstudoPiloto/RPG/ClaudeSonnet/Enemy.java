import java.util.Random;

public class Enemy extends Character {
    private String type;
    private Random random;
    private int specialCooldown;

    public Enemy(String type) {
        super(getEnemyName(type), getEnemyHp(type), getEnemyStrength(type),
              getEnemyIntelligence(type), getEnemyDefense(type));
        this.type = type;
        this.random = new Random();
        this.specialCooldown = 0;
    }

    private static String getEnemyName(String type) {
        return switch (type) {
            case "DRAGON"    -> "Dragão das Sombras";
            case "ORC"       -> "Orc Brutal";
            case "LICH"      -> "Lich Sombrio";
            default          -> "Goblin";
        };
    }

    private static int getEnemyHp(String type) {
        return switch (type) {
            case "DRAGON" -> 150;
            case "ORC"    -> 110;
            case "LICH"   -> 90;
            default       -> 70;
        };
    }

    private static int getEnemyStrength(String type) {
        return switch (type) {
            case "DRAGON" -> 20;
            case "ORC"    -> 16;
            case "LICH"   -> 10;
            default       -> 10;
        };
    }

    private static int getEnemyIntelligence(String type) {
        return switch (type) {
            case "LICH"   -> 18;
            case "DRAGON" -> 14;
            default       -> 6;
        };
    }

    private static int getEnemyDefense(String type) {
        return switch (type) {
            case "DRAGON" -> 14;
            case "ORC"    -> 10;
            case "LICH"   -> 7;
            default       -> 5;
        };
    }

    public int decideAndAct(Character player) {
        if (specialCooldown > 0) specialCooldown--;

        int roll = random.nextInt(100);

        // Low HP: higher chance to defend
        if (hp < maxHp * 0.3 && roll < 25) {
            defend();
            return 0;
        }

        // Use special every ~3 turns
        if (specialCooldown == 0 && roll < 40) {
            specialSkill(player);
            specialCooldown = 3;
            return 0;
        }

        // Normal attack
        int dmg = attack();
        player.receiveDamage(dmg);
        return dmg;
    }

    @Override
    public int attack() {
        int damage = strength + random.nextInt(6) + 1;
        System.out.println(Colors.RED + "  ⚔  " + name + " ataca ferozmente!" + Colors.RESET);
        return damage;
    }

    @Override
    public void specialSkill(Character target) {
        int damage;
        switch (type) {
            case "DRAGON" -> {
                damage = (int)(strength * 1.8) + random.nextInt(10) + 5;
                System.out.println(Colors.RED + Colors.BOLD + "  🔥 BAFORADA DE FOGO! O " + name + " cospe chamas devastadoras!" + Colors.RESET);
            }
            case "ORC" -> {
                damage = (int)(strength * 1.5) + random.nextInt(8) + 3;
                System.out.println(Colors.RED + Colors.BOLD + "  💥 GOLPE ESMAGADOR! O " + name + " esmaga com toda a força!" + Colors.RESET);
            }
            case "LICH" -> {
                damage = (int)(intelligence * 2.0) + random.nextInt(10) + 5;
                System.out.println(Colors.PURPLE + Colors.BOLD + "  💀 DRENAGEM DE ALMA! O " + name + " suga sua força vital!" + Colors.RESET);
            }
            default -> {
                damage = strength + random.nextInt(4) + 2;
                System.out.println(Colors.YELLOW + "  🗡  O " + name + " golpeia traiçoeiramente!" + Colors.RESET);
            }
        }
        target.receiveDamage(damage);
    }

    @Override
    public String getIcon() {
        return switch (type) {
            case "DRAGON" -> "🐉";
            case "ORC"    -> "👹";
            case "LICH"   -> "💀";
            default       -> "👺";
        };
    }

    @Override
    public String getClassName() { return type; }

    @Override
    public void printSkillDescription() {}
}
