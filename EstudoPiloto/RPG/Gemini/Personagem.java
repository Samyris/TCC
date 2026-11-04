import java.util.Scanner;
import java.util.Random;

abstract class Personagem {
    String nome;
    int hp, forca, inteligencia, defesa;
    int defesaTemporaria = 0;

    public Personagem(String nome, int hp, int forca, int inteligencia, int defesa) {
        this.nome = nome;
        this.hp = hp;
        this.forca = forca;
        this.inteligencia = inteligencia;
        this.defesa = defesa;
    }

    public boolean estaVivo() {
        return hp > 0;
    }

    public void receberDano(int dano) {
        int danoFinal = Math.max(0, dano - (defesa + defesaTemporaria));
        this.hp -= danoFinal;
        System.out.println(nome + " recebeu " + danoFinal + " de dano! HP atual: " + Math.max(0, hp));
        defesaTemporaria = 0; // Reseta a defesa extra após o turno
    }

    public abstract void atacar(Personagem oponente);
    public abstract void habilidadeEspecial(Personagem oponente);
    
    public void defender() {
        System.out.println(nome + " assumiu postura defensiva! Defesa aumentada no próximo turno.");
        defesaTemporaria = 10;
    }
}