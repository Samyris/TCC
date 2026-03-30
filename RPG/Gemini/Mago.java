
class Mago extends Personagem {
    public Mago() {
        super("Mago", 80, 5, 20, 5);
    }

    @Override
    public void atacar(Personagem oponente) {
        System.out.println("Mago lança um dardo místico!");
        oponente.receberDano(this.inteligencia);
    }

    @Override
    public void habilidadeEspecial(Personagem oponente) {
        System.out.println("Mago conjura uma 'Explosão Arcana' e cria um escudo!");
        oponente.receberDano(this.inteligencia * 2);
        this.defesaTemporaria += 5;
    }
}
