public abstract class Character {
    protected String name;
    protected int hp, maxHp, strength, intelligence, defense;
    protected boolean defending = false;

    public Character(String name, int hp, int strength, int intelligence, int defense) {
        this.name = name;
        this.maxHp = this.hp = hp;
        this.strength = strength;
        this.intelligence = intelligence;
        this.defense = defense;
    }

    public void attack(Character target) {
        int damage = Math.max(1, strength - target.getEffectiveDefense());
        target.takeDamage(damage);
        System.out.println(name + " ataca " + target.name + " causando " + damage + " de dano!");
    }

    public void defend() {
        defending = true;
        System.out.println(name + " assume postura defensiva!");
    }

    public void takeDamage(int damage) {
        int reduced = defending ? damage / 2 : damage;
        hp = Math.max(0, hp - reduced);
        if (defending) System.out.println(name + " bloqueou parte do dano! Recebeu " + reduced + " de dano. HP: " + hp + "/" + maxHp);
        else System.out.println(name + " recebeu " + reduced + " de dano. HP: " + hp + "/" + maxHp);
    }

    public int getEffectiveDefense() {
        return defending ? defense * 2 : defense;
    }

    public void resetDefense() {
        defending = false;
    }

    public boolean isAlive() { return hp > 0; }
    public String getName() { return name; }
    public int getHp() { return hp; }
    public int getMaxHp() { return maxHp; }

    public abstract void specialSkill(Character target);
    public abstract void printStatus();
    public abstract String getSkillName();
}
