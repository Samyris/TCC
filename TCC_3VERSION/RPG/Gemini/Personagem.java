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

    public boolean estaVivo() {
        return hp > 0;
    }

    public void receberDano(int dano) {
        int danoFinal = Math.max(0, dano - (defesa + defesaBonus));
        this.hp -= danoFinal;
        System.out.println(nome + " recebeu " + danoFinal + " de dano! HP restante: " + hp);
        defesaBonus = 0; // Reseta o bônus de defesa após o turno
    }

    public abstract void atacar(Personagem oponente);
    public abstract void habilidadeEspecial(Personagem oponente);
    
    public void defender() {
        this.defesaBonus = 5;
        System.out.println(nome + " se preparou para o impacto! Defesa aumentada temporariamente.");
    }
}