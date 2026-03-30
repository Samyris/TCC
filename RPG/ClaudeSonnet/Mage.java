public class Mage extends Character {
    private int manaShieldCharges;
    private int arcaneBlastCooldown;

    public Mage(String name) {
        super(name, 80, 7, 20, 6);
        this.manaShieldCharges = 3;
        this.arcaneBlastCooldown = 0;
    }

    @Override
    public int attack() {
        int damage = intelligence + (int)(Math.random() * 8) + 2;
        System.out.println(Colors.PURPLE + "  ✦  " + name + " conjura um projétil arcano!" + Colors.RESET);
        return damage;
    }

    @Override
    public void specialSkill(Character target) {
        if (arcaneBlastCooldown > 0) {
            System.out.println(Colors.RED + "  ✗  Explosão Arcana em recarga! (" + arcaneBlastCooldown + " turno(s) restantes)" + Colors.RESET);
            return;
        }

        arcaneBlastCooldown = 2;
        int damage = (int)(intelligence * 2.2) + (int)(Math.random() * 12) + 8;
        System.out.println(Colors.PURPLE + Colors.BOLD + "  ⚡ EXPLOSÃO ARCANA! " + name +
                " canaliza energia mágica pura! (Recarga: " + arcaneBlastCooldown + " turnos)" + Colors.RESET);
        target.receiveDamage(damage);
    }

    @Override
    public void defend() {
        if (manaShieldCharges <= 0) {
            isDefending = true;
            tempDefenseBonus = defense / 2;
            System.out.println(Colors.CYAN + "⛨  " + name + " tenta se proteger (sem escudo de mana). +" + tempDefenseBonus + " de defesa." + Colors.RESET);
            return;
        }

        manaShieldCharges--;
        isDefending = true;
        tempDefenseBonus = (int)(intelligence * 0.8);
        System.out.println(Colors.BLUE + Colors.BOLD + "⛨  " + name + " invoca o Escudo de Mana! +" +
                tempDefenseBonus + " de defesa mágica! (Cargas: " + manaShieldCharges + "/3)" + Colors.RESET);
    }

    @Override
    public String getIcon() { return "🔮"; }

    @Override
    public String getClassName() { return "Mago"; }

    @Override
    public void printSkillDescription() {
        String cooldownInfo = arcaneBlastCooldown > 0 ?
                Colors.RED + " [RECARGA: " + arcaneBlastCooldown + " turno(s)]" + Colors.RESET : Colors.GREEN + " [PRONTO]" + Colors.RESET;
        System.out.println(Colors.PURPLE + "  ★ Habilidade Especial: ⚡ Explosão Arcana" + Colors.RESET + cooldownInfo);
        System.out.println("    Causa " + Colors.BOLD + "dano mágico massivo" + Colors.RESET + ". Recarrega a cada 2 turnos.");
        System.out.println(Colors.BLUE + "  ✦ Defesa: 🛡  Escudo de Mana (" + manaShieldCharges + "/3 cargas)" + Colors.RESET);
    }

    public void reduceCooldown() {
        if (arcaneBlastCooldown > 0) arcaneBlastCooldown--;
    }

    public int getManaShieldCharges() { return manaShieldCharges; }
}
