public abstract class Character {
    protected String name;
    protected int hp;
    protected int maxHp;
    protected int strength;
    protected int intelligence;
    protected int defense;
    protected boolean isDefending;
    protected int specialCooldown;

    public Character(String name, int hp, int strength, int intelligence, int defense) {
        this.name = name;
        this.hp = hp;
        this.maxHp = hp;
        this.strength = strength;
        this.intelligence = intelligence;
        this.defense = defense;
        this.isDefending = false;
        this.specialCooldown = 0;
    }

    public abstract void attack(Character target);
    public abstract void useSpecial(Character target);

    public void defend() {
        isDefending = true;
        System.out.println("\n🛡️  " + name + " assume postura defensiva!");
    }

    public void takeDamage(int damage) {
        int reduction = isDefending ? defense * 2 : defense;
        int finalDamage = Math.max(1, damage - reduction);
        hp = Math.max(0, hp - finalDamage);

        if (isDefending) {
            System.out.println("   🔰 Defesa reduziu " + (damage - finalDamage) + " de dano!");
        }
        System.out.println("   💥 " + name + " recebeu " + finalDamage + " de dano! HP: " + hp + "/" + maxHp);
    }

    public void resetDefense() {
        isDefending = false;
        if (specialCooldown > 0) specialCooldown--;
    }

    public boolean isAlive() {
        return hp > 0;
    }

    public String getStatusBar() {
        int barLength = 20;
        int filled = (int) ((double) hp / maxHp * barLength);
        StringBuilder bar = new StringBuilder("[");
        for (int i = 0; i < barLength; i++) {
            bar.append(i < filled ? "█" : "░");
        }
        bar.append("]");
        return bar.toString();
    }

    public void printStatus() {
        String hpColor = hp > maxHp * 0.5 ? "" : hp > maxHp * 0.25 ? "⚠️  " : "❗ ";
        System.out.printf("  %-12s HP: %s %s%d/%d%n",
                name, getStatusBar(), hpColor, hp, maxHp);
    }

    // Getters
    public String getName() { return name; }
    public int getHp() { return hp; }
    public int getMaxHp() { return maxHp; }
    public boolean isSpecialReady() { return specialCooldown == 0; }
    public int getSpecialCooldown() { return specialCooldown; }
}
