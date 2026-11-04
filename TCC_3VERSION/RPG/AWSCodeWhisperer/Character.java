public abstract class Character {
    protected String name;
    protected int hp, maxHp, strength, intelligence, defense;
    protected boolean defending = false;

    public Character(String name, int hp, int strength, int intelligence, int defense) {
        this.name = name;
        this.hp = this.maxHp = hp;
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
        if (defending) System.out.println(name + " bloqueou parte do dano! Recebeu " + reduced + " de dano. HP: " + hp);
        else System.out.println(name + " recebeu " + reduced + " de dano. HP: " + hp);
    }

    public int getEffectiveDefense() { return defense; }
    public boolean isAlive() { return hp > 0; }
    public void resetDefense() { defending = false; }

    public abstract void specialSkill(Character target);
    public abstract String getSkillName();

    public String getStatus() {
        return name + " | HP: " + hp + "/" + maxHp + " | DEF: " + getEffectiveDefense();
    }
}
