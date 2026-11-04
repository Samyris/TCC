public class Mago extends Personagem {

    public Mago(String nome) {
        super(nome, 80, 5, 20, 4);
    }

    @Override
    public void habilidadeEspecial(Personagem inimigo) {
        // Explosão Arcana e Escudo Mágico
        int dano = this.inteligencia + 10;
        inimigo.hp -= dano;
        this.defesaBonus += 10;
        System.out.println(this.nome + " lançou EXPLOSÃO ARCANA! Causou " + dano + " de dano e criou um escudo!");
    }
}