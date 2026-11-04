public abstract class Character {
    protected String name;
    protected int maxHp;
    protected int hp;
    protected int strength;
    protected int intelligence;
    protected int defense;
    protected boolean isDefending;
    protected int tempDefenseBonus;

    public Character(String name, int hp, int strength, int intelligence, int defense) {
        this.name = name;
        this.maxHp = hp;
        this.hp = hp;
        this.strength = strength;
        this.intelligence = intelligence;
        this.defense = defense;
        this.isDefending = false;
        this.tempDefenseBonus = 0;
    }

    public abstract int attack();
    public abstract String useSpecialSkill(Character target);

    public void defend() {
        isDefending = true;
        System.out.println(Colors.CYAN + "⛨  " + name + " assume postura defensiva!" + Colors.RESET);
    }

    public void receiveDamage(int rawDamage) {
        int totalDefense = defense + tempDefenseBonus;
        if (isDefending) totalDefense += 10;

        int damage = Math.max(1, rawDamage - totalDefense);
        hp = Math.max(0, hp - damage);

        String shield = isDefending ? " (defendendo)" : "";
        System.out.printf("%s💥 %s recebeu %d de dano%s! HP: %d/%d%s%n",
            Colors.RED, name, damage, shield, hp, maxHp, Colors.RESET);
    }

    public void resetTurn() {
        isDefending = false;
        if (tempDefenseBonus > 0) {
            tempDefenseBonus = 0;
        }
    }

    public boolean isAlive() { return hp > 0; }
    public String getName() { return name; }
    public int getHp() { return hp; }
    public int getMaxHp() { return maxHp; }
    public int getDefense() { return defense; }

    public String getHpBar() {
        int barLen = 20;
        int filled = (int) Math.round((double) hp / maxHp * barLen);
        filled = Math.max(0, Math.min(barLen, filled));
        double ratio = (double) hp / maxHp;
        String color = ratio > 0.5 ? Colors.GREEN : ratio > 0.25 ? Colors.YELLOW : Colors.RED;
        return color + "█".repeat(filled) + Colors.DARK + "░".repeat(barLen - filled) + Colors.RESET;
    }

    @Override
    public String toString() {
        return String.format("%s%-12s%s HP:[%s] %s%d/%d%s",
            Colors.BOLD, name, Colors.RESET, getHpBar(), Colors.YELLOW, hp, maxHp, Colors.RESET);
    }
}
