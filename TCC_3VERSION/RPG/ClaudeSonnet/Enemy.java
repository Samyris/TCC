import java.util.Random;

public class Enemy extends Character {
    private Random random = new Random();
    private String type;

    public Enemy(String type) {
        super(getEnemyName(type),
              getEnemyStat(type, "hp"),
              getEnemyStat(type, "str"),
              getEnemyStat(type, "int"),
              getEnemyStat(type, "def"));
        this.type = type;
    }

    private static String getEnemyName(String type) {
        switch (type) {
            case "goblin":   return "Goblin Traiçoeiro";
            case "orc":      return "Orc Selvagem";
            case "dragon":   return "Dragão Ancião";
            default:         return "Monstro";
        }
    }

    private static int getEnemyStat(String type, String stat) {
        switch (type) {
            case "goblin":
                switch (stat) {
                    case "hp":  return 70;
                    case "str": return 12;
                    case "int": return 6;
                    case "def": return 4;
                }
            case "orc":
                switch (stat) {
                    case "hp":  return 100;
                    case "str": return 15;
                    case "int": return 4;
                    case "def": return 8;
                }
            case "dragon":
                switch (stat) {
                    case "hp":  return 150;
                    case "str": return 22;
                    case "int": return 18;
                    case "def": return 12;
                }
        }
        return 10;
    }

    public String getEmoji() {
        switch (type) {
            case "goblin": return "👺";
            case "orc":    return "👹";
            case "dragon": return "🐉";
            default:       return "👾";
        }
    }

    @Override
    public void attack(Character target) {
        int baseDamage = strength + random.nextInt(6);
        System.out.println("\n" + getEmoji() + "  " + name + " ataca!");
        target.takeDamage(baseDamage);
    }

    @Override
    public void useSpecial(Character target) {
        int baseDamage = (int)(strength * 1.8) + random.nextInt(8);
        System.out.println("\n" + getEmoji() + "  " + name + " usa ataque especial!");
        target.takeDamage(baseDamage);
    }

    // IA do inimigo: decide ação baseado no HP e situação
    public void performAction(Character target) {
        int roll = random.nextInt(100);
        double hpPercent = (double) hp / maxHp;

        if (hpPercent < 0.3 && roll < 40) {
            // Com HP baixo, tende a defender
            defend();
        } else if (roll < 25 && specialCooldown == 0) {
            // 25% de chance de usar especial quando disponível
            useSpecial(target);
            specialCooldown = 3;
        } else if (roll < 15) {
            defend();
        } else {
            attack(target);
        }
    }

    public String getType() { return type; }
}
