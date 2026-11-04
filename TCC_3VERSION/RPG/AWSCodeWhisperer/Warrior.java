public class Warrior extends Character {

    public Warrior(String name) {
        super(name, 120, 18, 5, 12);
    }

    @Override
    public void specialSkill(Character target) {
        int damage = Math.max(1, (strength * 2) - target.getEffectiveDefense());
        target.takeDamage(damage);
        System.out.println(name + " usa Golpe Devastador em " + target.name + " causando " + damage + " de dano!");
    }

    @Override
    public String getSkillName() { return "Golpe Devastador (dano duplo)"; }
}
