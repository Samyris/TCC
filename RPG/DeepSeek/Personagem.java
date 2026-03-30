import java.util.Random;
import java.util.Scanner;

// Classe abstrata Personagem
abstract class Personagem {
    protected String nome;
    protected int hp;
    protected int hpMaximo;
    protected int forca;
    protected int inteligencia;
    protected int defesa;
    protected boolean defendendo;
    
    public Personagem(String nome, int hp, int forca, int inteligencia, int defesa) {
        this.nome = nome;
        this.hp = hp;
        this.hpMaximo = hp;
        this.forca = forca;
        this.inteligencia = inteligencia;
        this.defesa = defesa;
        this.defendendo = false;
    }
    
    public abstract int atacar();
    public abstract int habilidadeEspecial();
    public abstract void defender();
    
    public void receberDano(int dano) {
        int danoFinal = dano;
        if (defendendo) {
            danoFinal = dano / 2;
            System.out.println(nome + " está defendendo! Dano reduzido pela metade!");
            defendendo = false;
        }
        
        hp -= danoFinal;
        if (hp < 0) hp = 0;
        System.out.println(nome + " recebeu " + danoFinal + " de dano! HP: " + hp + "/" + hpMaximo);
    }
    
    public boolean estaVivo() {
        return hp > 0;
    }
    
    public void resetDefesa() {
        defendendo = false;
    }
    
    public String getNome() {
        return nome;
    }
    
    public int getHp() {
        return hp;
    }
    
    public int getHpMaximo() {
        return hpMaximo;
    }
    
    public void mostrarStatus() {
        System.out.println("\n=== Status de " + nome + " ===");
        System.out.println("HP: " + hp + "/" + hpMaximo);
        System.out.println("Força: " + forca);
        System.out.println("Inteligência: " + inteligencia);
        System.out.println("Defesa: " + defesa);
        System.out.println("===================");
    }
}

// Classe Guerreiro
class Guerreiro extends Personagem {
    private boolean escudoAtivo;
    
    public Guerreiro(String nome) {
        super(nome, 150, 25, 10, 15);
        this.escudoAtivo = false;
    }
    
    @Override
    public int atacar() {
        System.out.println(nome + " realiza um ataque poderoso!");
        int dano = forca + new Random().nextInt(11) + 5; // Dano extra
        return dano;
    }
    
    @Override
    public int habilidadeEspecial() {
        System.out.println(nome + " usa Fúria do Guerreiro! Aumenta o dano drasticamente!");
        int dano = (forca * 2) + new Random().nextInt(15) + 10;
        return dano;
    }
    
    @Override
    public void defender() {
        System.out.println(nome + " assume postura defensiva!");
        defendendo = true;
        // Guerreiro ganha defesa extra quando defende
        defesa += 5;
        System.out.println("Defesa aumentada temporariamente para " + defesa);
    }
    
    public void resetDefesaEspecial() {
        if (defendendo) {
            defesa -= 5;
        }
        defendendo = false;
    }
}

// Classe Mago
class Mago extends Personagem {
    private int defesaOriginal;
    
    public Mago(String nome) {
        super(nome, 100, 10, 30, 8);
        this.defesaOriginal = defesa;
    }
    
    @Override
    public int atacar() {
        System.out.println(nome + " lança uma bola de fogo!");
        int dano = inteligencia + new Random().nextInt(15) + 5;
        return dano;
    }
    
    @Override
    public int habilidadeEspecial() {
        System.out.println(nome + " conjura Escudo Arcano!");
        // Mago aumenta sua defesa temporariamente
        int aumentoDefesa = 15;
        defesa += aumentoDefesa;
        System.out.println("Defesa aumentada em " + aumentoDefesa + " por 1 turno!");
        // Retorna 0 de dano, mas aumenta defesa
        return 0;
    }
    
    @Override
    public void defender() {
        System.out.println(nome + " concentra energia mágica defensiva!");
        defendendo = true;
        // Mago ganha defesa extra quando defende
        defesa += 3;
        System.out.println("Defesa aumentada temporariamente para " + defesa);
    }
    
    public void resetDefesaEspecial() {
        defesa = defesaOriginal;
        defendendo = false;
    }
}