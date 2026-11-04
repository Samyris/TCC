import java.util.Random;

public class Mage extends Character {
    private Random rand = new Random();
    private int shieldTurns = 0;

    public Mage(String name) {
        super(name, 80, 6, 20, 6);
    }

    @Override
    public int attack() {
        int dmg = intelligence + rand.nextInt(10) + 3;
        System.out.printf("%s✦  %s lança uma bola de fogo causando %d de dano mágico!%s%n",
            Colors.MAGENTA, name, dmg, Colors.RESET);
        return dmg;
    }

    @Override
    public String useSpecialSkill(Character target) {
        // Tempestade Arcana: dano mágico massivo em múltiplos impactos
        System.out.printf("%s%s╔══════════════════════════════╗%n", Colors.BOLD, Colors.MAGENTA);
        System.out.printf("║  ✦ TEMPESTADE ARCANA! ✦  ║%n");
        System.out.printf("╚══════════════════════════════╝%s%n", Colors.RESET);

        int hits = rand.nextInt(3) + 2; // 2 a 4 impactos
        int totalDmg = 0;
        System.out.printf("%s  %d impactos mágicos:%s%n", Colors.MAGENTA, hits, Colors.RESET);
        for (int i = 0; i < hits; i++) {
            int dmg = intelligence + rand.nextInt(8) + 2;
            totalDmg += dmg;
            System.out.printf("    ✦ Impacto %d: %d dano%n", i + 1, dmg);
        }
        target.receiveDamage(totalDmg);
        return Colors.MAGENTA + name + " desencadeou " + hits + " impactos arcanos!" + Colors.RESET;
    }

    @Override
    public void defend() {
        isDefending = true;
        tempDefenseBonus = 15; // Escudo mágico poderoso
        shieldTurns = 1;
        System.out.printf("%s✦  %s conjura um Escudo Arcano! Defesa temporária +15!%s%n",
            Colors.CYAN, name, Colors.RESET);
    }

    @Override
    public void resetTurn() {
        isDefending = false;
        if (shieldTurns > 0) {
            shieldTurns--;
            if (shieldTurns == 0) {
                tempDefenseBonus = 0;
                System.out.printf("%s  O Escudo Arcano de %s se dissipou.%s%n",
                    Colors.DARK, name, Colors.RESET);
            }
        }
    }

    public String getClassIcon() { return "✦"; }
    public String getClassName() { return "Mago"; }
    public String getStats() {
        return String.format("  %s❤ HP:%s %d  %s🧠 Int:%s %d  %s🛡 Defesa:%s %d  %s⚔ Força:%s %d",
            Colors.RED, Colors.RESET, maxHp,
            Colors.MAGENTA, Colors.RESET, intelligence,
            Colors.CYAN, Colors.RESET, defense,
            Colors.ORANGE, Colors.RESET, strength);
    }
    public String getSpecialName() { return "Tempestade Arcana (2-4 impactos mágicos)"; }
}
