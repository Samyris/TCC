public class Mage extends Character {
    private int shieldTurns = 0;

    public Mage() {
        super("Mago", 80, 8, 20, 6);
    }

    // Habilidade: Bola de Fogo - dano mágico que ignora defesa
    @Override
    public void specialSkill(Character target) {
        int damage = intelligence + 10;
        target.hp = Math.max(0, target.hp - damage);
        System.out.println(name + " lança Bola de Fogo em " + target.name + " causando " + damage + " de dano mágico (ignora defesa)! HP do alvo: " + target.hp + "/" + target.maxHp);
    }

    // Sobrescreve defend para adicionar escudo mágico temporário (+5 defesa por 2 turnos)
    @Override
    public void defend() {
        defending = true;
        shieldTurns = 2;
        defense += 5;
        System.out.println(name + " conjura Escudo Mágico! Defesa aumentada por 2 turnos.");
    }

    public void tickShield() {
        if (shieldTurns > 0) {
            shieldTurns--;
            if (shieldTurns == 0) {
                defense -= 5;
                System.out.println(name + ": Escudo Mágico se dissipou.");
            }
        }
    }

    @Override
    public String getSkillName() { return "Bola de Fogo"; }

    @Override
    public void printStatus() {
        System.out.println("[Mago] HP: " + hp + "/" + maxHp + " | Inteligência: " + intelligence + " | Defesa: " + defense + (shieldTurns > 0 ? " (Escudo: " + shieldTurns + " turnos)" : ""));
    }
}
