public class Warrior extends Character {
    private int rageCharges;

    public Warrior(String name) {
        super(name, 120, 18, 5, 12);
        this.rageCharges = 3;
    }

    @Override
    public int attack() {
        int damage = strength + (int)(Math.random() * 8) + 3;
        System.out.println(Colors.YELLOW + "  ⚔️  " + name + " desfere um golpe pesado!" + Colors.RESET);
        return damage;
    }

    @Override
    public void specialSkill(Character target) {
        if (rageCharges <= 0) {
            System.out.println(Colors.RED + "  ✗  Fúria Devastadora sem cargas! (" + rageCharges + "/3)" + Colors.RESET);
            return;
        }

        rageCharges--;
        int damage = (int)(strength * 2.0) + (int)(Math.random() * 10) + 5;
        System.out.println(Colors.RED + Colors.BOLD + "  🔥 FÚRIA DEVASTADORA! " + name +
                " entra em frenesi de batalha! (Cargas: " + rageCharges + "/3)" + Colors.RESET);
        target.receiveDamage(damage);
    }

    @Override
    public void defend() {
        isDefending = true;
        tempDefenseBonus = defense;
        System.out.println(Colors.CYAN + "⛨  " + name + " levanta o escudo e assume postura de Guarda Inabalável! +" + tempDefenseBonus + " de defesa." + Colors.RESET);
    }

    @Override
    public String getIcon() { return "⚔️ "; }

    @Override
    public String getClassName() { return "Guerreiro"; }

    @Override
    public void printSkillDescription() {
        System.out.println(Colors.YELLOW + "  ★ Habilidade Especial: 🔥 Fúria Devastadora " +
                "(" + rageCharges + "/3 cargas)" + Colors.RESET);
        System.out.println("    Causa " + Colors.BOLD + "dano dobrado" + Colors.RESET + " baseado na força. Cargas limitadas.");
    }

    public int getRageCharges() { return rageCharges; }
}
