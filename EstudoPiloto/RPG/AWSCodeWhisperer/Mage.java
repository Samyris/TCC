public class Mage extends Character {
    private static final int MAGIC_BONUS_DEFENSE = 8;
    private boolean barrierActive;

    public Mage(String name) {
        super(name, 80, 8, 25, 8);
    }

    @Override
    public void useSpecialSkill(Character target) {
        int damage = Math.max(1, intelligence * 2 - target.getEffectiveDefense() / 2);
        target.takeDamage(damage);
        System.out.println(name + " lança BOLA DE FOGO em " + target.name + " causando " + damage + " de dano mágico!");
    }

    @Override
    public void defend() {
        barrierActive = true;
        defending = true;
        System.out.println(name + " conjura BARREIRA MÁGICA! Defesa aumentada e dano reduzido neste turno.");
    }

    @Override
    public int getEffectiveDefense() {
        return barrierActive ? defense + MAGIC_BONUS_DEFENSE : defense;
    }

    @Override
    public void resetTurn() {
        super.resetTurn();
        barrierActive = false;
    }
}
