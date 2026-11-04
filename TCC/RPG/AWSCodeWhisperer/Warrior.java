public class Warrior extends Character {

    public Warrior() {
        super("Guerreiro", 120, 18, 5, 12);
    }

    // Habilidade: Golpe Poderoso - causa dano dobrado
    @Override
    public void specialSkill(Character target) {
        int damage = Math.max(1, (strength * 2) - target.getEffectiveDefense());
        target.takeDamage(damage);
        System.out.println(name + " usa Golpe Poderoso em " + target.name + " causando " + damage + " de dano!");
    }

    @Override
    public String getSkillName() { return "Golpe Poderoso"; }

    @Override
    public void printStatus() {
        System.out.println("[Guerreiro] HP: " + hp + "/" + maxHp + " | Força: " + strength + " | Defesa: " + defense);
    }
}
