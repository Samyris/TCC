import java.util.Scanner;
import java.util.Random;

// Classe Base Personagem
abstract class Personagem {
    String nome;
    int hp, forca, inteligencia, defesaOriginal, defesaTurno;
    boolean defendendo = false;

    public Personagem(String nome, int hp, int forca, int inteligencia, int defesa) {
        this.nome = nome;
        this.hp = hp;
        this.forca = forca;
        this.inteligencia = inteligencia;
        this.defesaOriginal = defesa;
        this.defesaTurno = defesa;
    }

    public abstract void habilidadeEspecial(Personagem inimigo);

    public void atacar(Personagem inimigo) {
        int dano = Math.max(0, this.forca - inimigo.defesaTurno);
        inimigo.receberDano(dano);
        System.out.println(this.nome + " atacou " + inimigo.nome + " causando " + dano + " de dano!");
    }

    public void defender() {
        this.defesaTurno += 5;
        this.defendendo = true;
        System.out.println(this.nome + " assumiu postura defensiva (+5 de defesa)!");
    }

    public void receberDano(int dano) {
        this.hp -= dano;
        if (this.hp < 0) this.hp = 0;
    }

    public void resetarDefesa() {
        this.defesaTurno = this.defesaOriginal;
        this.defendendo = false;
    }

    public boolean estaVivo() {
        return this.hp > 0;
    }
}

// Classe Guerreiro
class Guerreiro extends Personagem {
    public Guerreiro() {
        super("Guerreiro", 120, 15, 5, 8);
    }

    @Override
    public void habilidadeEspecial(Personagem inimigo) {
        int danoExtra = this.forca + 10;
        inimigo.receberDano(danoExtra);
        this.defesaTurno += 3; // Bônus de defesa ao usar habilidade
        System.out.println(this.nome + " usou GOLPE PESADO! Causou " + danoExtra + " de dano e ganhou armadura!");
    }
}

// Classe Mago
class Mago extends Personagem {
    public Mago() {
        super("Mago", 80, 5, 20, 4);
    }

    @Override
    public void habilidadeEspecial(Personagem inimigo) {
        int danoMagico = this.inteligencia + 5;
        inimigo.receberDano(danoMagico);
        this.defesaTurno += 10; // Escudo mágico
        System.out.println(this.nome + " usou EXPLOSÃO ARCANA! Causou " + danoMagico + " de dano e criou um escudo mágico!");
    }
}
