import java.util.Random;

public class Warrior extends Character {
    private Random rand = new Random();
    private boolean berserkActive = false;

    public Warrior(String name) {
        super(name, 120, 18, 5, 12);
    }

    @Override
    public int attack() {
        int base = strength + rand.nextInt(8) + 1;
        int dmg = berserkActive ? (int)(base * 1.5) : base;
        System.out.printf("%s⚔  %s ataca com sua espada causando %d de dano!%s%n",
            Colors.ORANGE, name, dmg, Colors.RESET);
        return dmg;
    }

    @Override
    public String useSpecialSkill(Character target) {
        // Golpe Devastador: causa dano massivo ignorando parte da defesa
        int base = strength * 2 + rand.nextInt(10) + 5;
        System.out.printf("%s%s╔══════════════════════════╗%n", Colors.BOLD, Colors.ORANGE);
        System.out.printf("║  ⚡ GOLPE DEVASTADOR! ⚡  ║%n");
        System.out.printf("╚══════════════════════════╝%s%n", Colors.RESET);

        // Ignora 50% da defesa do alvo
        int savedDefense = target.defense;
        target.defense = target.defense / 2;
        target.receiveDamage(base);
        target.defense = savedDefense;

        return Colors.ORANGE + name + " desferiu um golpe esmagador!" + Colors.RESET;
    }

    @Override
    public void defend() {
        isDefending = true;
        tempDefenseBonus = 8; // Guerreiro ganha bônus extra de defesa
        System.out.printf("%s⛨  %s ergue o escudo! Defesa temporária aumentada em +8!%s%n",
            Colors.CYAN, name, Colors.RESET);
    }

    public String getClassIcon() { return "⚔"; }
    public String getClassName() { return "Guerreiro"; }
    public String getStats() {
        return String.format("  %s❤ HP:%s %d  %s⚔ Força:%s %d  %s🛡 Defesa:%s %d  %s🧠 Int:%s %d",
            Colors.RED, Colors.RESET, maxHp,
            Colors.ORANGE, Colors.RESET, strength,
            Colors.CYAN, Colors.RESET, defense,
            Colors.BLUE, Colors.RESET, intelligence);
    }
    public String getSpecialName() { return "Golpe Devastador (ignora 50% da defesa)"; }
}
