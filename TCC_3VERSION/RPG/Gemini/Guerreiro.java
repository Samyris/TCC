class Guerreiro extends Personagem {
    public Guerreiro() {
        super("Guerreiro", 120, 15, 5, 8);
    }

    @Override
    public void atacar(Personagem oponente) {
        System.out.println("O Guerreiro golpeia com sua espada!");
        oponente.receberDano(this.forca);
    }

    @Override
    public void habilidadeEspecial(Personagem oponente) {
        System.out.println("HABILIDADE: Golpe Esmagador! Dano massivo causado.");
        oponente.receberDano(this.forca * 2);
    }
}

class Mago extends Personagem {
    public Mago() {
        super("Mago", 80, 5, 20, 4);
    }

    @Override
    public void atacar(Personagem oponente) {
        System.out.println("O Mago lança um dardo místico!");
        oponente.receberDano(this.inteligencia);
    }

    @Override
    public void habilidadeEspecial(Personagem oponente) {
        System.out.println("HABILIDADE: Escudo Arcano e Explosão! Inteligência aumentada e dano causado.");
        this.defesaBonus += 10;
        oponente.receberDano(this.inteligencia + 5);
    }
}