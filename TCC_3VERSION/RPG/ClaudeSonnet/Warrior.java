import java.util.Random;

public class Warrior extends Character {
    private static final int SPECIAL_COOLDOWN_TURNS = 3;
    private Random random = new Random();

    public Warrior(String name) {
        super(name, 120, 18, 5, 10);
    }

    @Override
    public void attack(Character target) {
        int baseDamage = strength + random.nextInt(8);
        // Chance de crítico (20%)
        boolean critical = random.nextInt(100) < 20;
        if (critical) {
            baseDamage = (int)(baseDamage * 1.8);
            System.out.println("\n⚔️  " + name + " desfere um GOLPE CRÍTICO!");
        } else {
            System.out.println("\n⚔️  " + name + " ataca ferozmente!");
        }
        target.takeDamage(baseDamage);
    }

    @Override
    public void useSpecial(Character target) {
        if (specialCooldown > 0) {
            System.out.println("\n❌ Habilidade em recarga! Turnos restantes: " + specialCooldown);
            return;
        }

        // Golpe Devastador: dano massivo + buff de defesa temporária
        int damage = (int)(strength * 2.5) + random.nextInt(10);
        System.out.println("\n🌪️  " + name + " usa GOLPE DEVASTADOR!");
        System.out.println("   ⚡ Um ataque brutal é desferido!");
        target.takeDamage(damage);

        // Aplica boost de defesa temporário
        isDefending = true;
        System.out.println("   🛡️  " + name + " ganha postura de combate (+defesa por 1 turno)!");

        specialCooldown = SPECIAL_COOLDOWN_TURNS;
    }

    @Override
    public void defend() {
        isDefending = true;
        System.out.println("\n🛡️  " + name + " levanta o escudo! Bloqueio total ativado!");
        System.out.println("   (Dano reduzido em " + (defense * 2) + " pontos neste turno)");
    }

    @Override
    public String toString() {
        return String.format(
            "╔══════════════════════════╗\n" +
            "║  ⚔️   GUERREIRO  ⚔️        ║\n" +
            "╠══════════════════════════╣\n" +
            "║  HP:           %3d       ║\n" +
            "║  Força:        %3d       ║\n" +
            "║  Inteligência: %3d       ║\n" +
            "║  Defesa:       %3d       ║\n" +
            "╠══════════════════════════╣\n" +
            "║  HABILIDADE ESPECIAL:    ║\n" +
            "║  🌪️  Golpe Devastador    ║\n" +
            "╚══════════════════════════╝",
            maxHp, strength, intelligence, defense
        );
    }
}
