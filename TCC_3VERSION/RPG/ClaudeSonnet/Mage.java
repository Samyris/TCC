import java.util.Random;

public class Mage extends Character {
    private static final int SPECIAL_COOLDOWN_TURNS = 3;
    private int shieldTurns = 0;
    private int bonusDefense = 0;
    private Random random = new Random();

    public Mage(String name) {
        super(name, 80, 6, 20, 5);
    }

    @Override
    public void attack(Character target) {
        int baseDamage = intelligence + random.nextInt(10);
        // Chance de explosão mágica (25%)
        boolean explosion = random.nextInt(100) < 25;
        if (explosion) {
            baseDamage = (int)(baseDamage * 1.6);
            System.out.println("\n🔮 " + name + " lança uma EXPLOSÃO ARCANA!");
        } else {
            System.out.println("\n🔮 " + name + " conjura um Dardo Mágico!");
        }
        target.takeDamage(baseDamage);
    }

    @Override
    public void useSpecial(Character target) {
        if (specialCooldown > 0) {
            System.out.println("\n❌ Habilidade em recarga! Turnos restantes: " + specialCooldown);
            return;
        }

        // Tempestade Arcana: dano mágico massivo em área
        int damage = (int)(intelligence * 2.8) + random.nextInt(15);
        System.out.println("\n✨ " + name + " canaliza TEMPESTADE ARCANA!");
        System.out.println("   🌩️  Raios mágicos destroem o inimigo!");
        target.takeDamage(damage);

        // Escudo mágico temporário
        shieldTurns = 2;
        bonusDefense = 12;
        defense += bonusDefense;
        System.out.println("   🔵 " + name + " conjura um Escudo Mágico por 2 turnos! (+12 Defesa)");

        specialCooldown = SPECIAL_COOLDOWN_TURNS;
    }

    @Override
    public void defend() {
        isDefending = true;
        System.out.println("\n🔵 " + name + " conjura um Campo de Força!");
        System.out.println("   (Dano reduzido em " + (defense * 2) + " pontos neste turno)");
    }

    @Override
    public void resetDefense() {
        super.resetDefense();
        // Gerencia escudo mágico
        if (shieldTurns > 0) {
            shieldTurns--;
            if (shieldTurns == 0) {
                defense -= bonusDefense;
                bonusDefense = 0;
                System.out.println("   💨 O Escudo Mágico de " + name + " se dissipou!");
            } else {
                System.out.println("   🔵 Escudo Mágico de " + name + ": " + shieldTurns + " turno(s) restante(s)");
            }
        }
    }

    @Override
    public String toString() {
        return String.format(
            "╔══════════════════════════╗\n" +
            "║  🔮      MAGO    🔮       ║\n" +
            "╠══════════════════════════╣\n" +
            "║  HP:           %3d       ║\n" +
            "║  Força:        %3d       ║\n" +
            "║  Inteligência: %3d       ║\n" +
            "║  Defesa:       %3d       ║\n" +
            "╠══════════════════════════╣\n" +
            "║  HABILIDADE ESPECIAL:    ║\n" +
            "║  ✨ Tempestade Arcana    ║\n" +
            "╚══════════════════════════╝",
            maxHp, strength, intelligence, defense
        );
    }
}
