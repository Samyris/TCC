class Guerreiro extends Personagem {
    public Guerreiro() {
        super("Guerreiro", 120, 15, 5, 10);
    }

    @Override
    public void atacar(Personagem oponente) {
        System.out.println("Guerreiro golpeia com sua espada!");
        oponente.receberDano(this.forca);
    }

    @Override
    public void habilidadeEspecial(Personagem oponente) {
        System.out.println("Guerreiro usa 'Golpe Esmagador'!");
        oponente.receberDano(this.forca * 2);
    }
}
