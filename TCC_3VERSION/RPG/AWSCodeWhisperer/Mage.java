public class Mage extends Character {
    private int bonusDefense = 0;

    public Mage(String name) {
        super(name, 80, 8, 20, 6);
    }

    @Override
    public void specialSkill(Character target) {
        // Alterna entre dano mágico e buff de defesa a cada uso
        if (bonusDefense == 0) {
            int damage = intelligence + 10;
            target.hp = Math.max(0, target.hp - damage);
            System.out.println(name + " usa Explosão Arcana em " + target.name + " causando " + damage + " de dano mágico (ignora defesa)! HP inimigo: " + target.hp);
        } else {
            defense -= bonusDefense;
            bonusDefense = 0;
            System.out.println(name + " o bônus de defesa expirou.");
        }
    }

    public void castShield() {
        bonusDefense = 10;
        defense += bonusDefense;
        System.out.println(name + " usa Escudo Arcano! Defesa aumentada em " + bonusDefense + " por 1 turno.");
    }

    @Override
    public int getEffectiveDefense() { return defense; }

    @Override
    public void resetDefense() {
        super.resetDefense();
        if (bonusDefense > 0) {
            defense -= bonusDefense;
            bonusDefense = 0;
            System.out.println(name + ": bônus de defesa do Escudo Arcano expirou.");
        }
    }

    @Override
    public String getSkillName() { return "Explosão Arcana (dano mágico) / Escudo Arcano (defesa +10)"; }
}
