class Guerreiro extends Personagem {
    public Guerreiro(String nome) {
        super(nome, 120, 15, 5, 8);
    }

    @Override
    public void habilidadeEspecial(Personagem inimigo) {
        // Golpe Pesado: Ignora parte da defesa e usa 2x a força
        int dano = (this.forca * 2) - (inimigo.defesa / 2);
        inimigo.hp -= dano;
        System.out.println(this.nome + " usou GOLPE PESADO em " + inimigo.nome + " causando " + dano + " de dano!");
    }
}

