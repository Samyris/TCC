import java.util.Scanner;
import java.util.Random;

abstract class Personagem {
    String nome;
    int hp, forca, inteligencia, defesa;
    int defesaBonus = 0;

    public Personagem(String nome, int hp, int forca, int inteligencia, int defesa) {
        this.nome = nome;
        this.hp = hp;
        this.forca = forca;
        this.inteligencia = inteligencia;
        this.defesa = defesa;
    }

    public abstract void habilidadeEspecial(Personagem inimigo);

    public void atacar(Personagem inimigo) {
        int dano = Math.max(0, this.forca - inimigo.defesa - inimigo.defesaBonus);
        inimigo.hp -= dano;
        System.out.println(this.nome + " atacou " + inimigo.nome + " e causou " + dano + " de dano!");
    }

    public void defender() {
        this.defesaBonus = 5;
        System.out.println(this.nome + " se preparou para defender! (Defesa aumentada temporariamente)");
    }

    public void resetarDefesa() {
        this.defesaBonus = 0;
    }

    public boolean estaVivo() {
        return this.hp > 0;
    }
}