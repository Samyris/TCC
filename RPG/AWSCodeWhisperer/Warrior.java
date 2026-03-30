public class Warrior extends Character {
    private static final int BONUS_DEFENSE = 10;
    private boolean shieldActive;

    public Warrior(String name) {
        super(name, 120, 20, 5, 15);
    }

    @Override
    public void useSpecialSkill(Character target) {
        int damage = Math.max(1, (strength * 2) - target.getEffectiveDefense());
        target.takeDamage(damage);
        System.out.println(name + " usa GOLPE PODEROSO em " + target.name + " causando " + damage + " de dano!");
    }

    @Override
    public void defend() {
        shieldActive = true;
        defending = true;
        System.out.println(name + " ativa ESCUDO DE AÇO! Defesa aumentada e dano reduzido neste turno.");
    }

    @Override
    public int getEffectiveDefense() {
        return shieldActive ? defense + BONUS_DEFENSE : defense;
    }

    @Override
    public void resetTurn() {
        super.resetTurn();
        shieldActive = false;
    }
}
