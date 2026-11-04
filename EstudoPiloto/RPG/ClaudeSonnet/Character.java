public abstract class Character {
    protected String name;
    protected int maxHp;
    protected int hp;
    protected int strength;
    protected int intelligence;
    protected int defense;
    protected int tempDefenseBonus;
    protected boolean isDefending;

    public Character(String name, int maxHp, int strength, int intelligence, int defense) {
        this.name = name;
        this.maxHp = maxHp;
        this.hp = maxHp;
        this.strength = strength;
        this.intelligence = intelligence;
        this.defense = defense;
        this.tempDefenseBonus = 0;
        this.isDefending = false;
    }

    public int attack() {
        int damage = strength + (int)(Math.random() * 6) + 1;
        return damage;
    }

    public void defend() {
        isDefending = true;
        tempDefenseBonus = defense / 2;
        System.out.println(Colors.CYAN + "⛨  " + name + " assume postura defensiva! +" + tempDefenseBonus + " de defesa." + Colors.RESET);
    }

    public void receiveDamage(int damage) {
        int totalDefense = defense + tempDefenseBonus;
        int reducedDamage = Math.max(1, damage - totalDefense);

        if (isDefending) {
            reducedDamage = reducedDamage / 2;
            System.out.println(Colors.YELLOW + "  🛡  Bloqueou parte do dano! Defesa total: " + totalDefense + Colors.RESET);
        }

        hp = Math.max(0, hp - reducedDamage);
        System.out.println(Colors.RED + "  💔 " + name + " recebeu " + reducedDamage + " de dano!" + Colors.RESET);
    }

    public void resetTurnState() {
        isDefending = false;
        tempDefenseBonus = 0;
    }

    public boolean isAlive() {
        return hp > 0;
    }

    public void printStatus() {
        int barLength = 20;
        int filled = (int)((double) hp / maxHp * barLength);
        StringBuilder bar = new StringBuilder("[");
        for (int i = 0; i < barLength; i++) {
            if (i < filled) bar.append("█");
            else bar.append("░");
        }
        bar.append("]");

        String hpColor = hp > maxHp * 0.5 ? Colors.GREEN : hp > maxHp * 0.25 ? Colors.YELLOW : Colors.RED;
        System.out.println(Colors.BOLD + getIcon() + " " + name + Colors.RESET +
                " | HP: " + hpColor + bar + " " + hp + "/" + maxHp + Colors.RESET +
                " | DEF: " + Colors.CYAN + (defense + tempDefenseBonus) + Colors.RESET);
    }

    public abstract String getIcon();
    public abstract String getClassName();
    public abstract void specialSkill(Character target);
    public abstract void printSkillDescription();

    // Getters
    public String getName() { return name; }
    public int getHp() { return hp; }
    public int getMaxHp() { return maxHp; }
}
