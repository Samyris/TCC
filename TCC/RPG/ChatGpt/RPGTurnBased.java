import java.util.Random;
import java.util.Scanner;

abstract class Personagem {
    String nome;
    int hp;
    int forca;
    int inteligencia;
    int defesa;
    boolean defendendo = false;

    public Personagem(String nome, int hp, int forca, int inteligencia, int defesa) {
        this.nome = nome;
        this.hp = hp;
        this.forca = forca;
        this.inteligencia = inteligencia;
        this.defesa = defesa;
    }

    public void atacar(Personagem inimigo) {
        int dano = forca - inimigo.defesa;
        if (inimigo.defendendo) {
            dano /= 2;
        }
        dano = Math.max(dano, 1);
        inimigo.hp -= dano;
        System.out.println(nome + " atacou causando " + dano + " de dano!");
    }

    public void defender() {
        defendendo = true;
        System.out.println(nome + " está defendendo!");
    }

    public abstract void habilidadeEspecial(Personagem inimigo);
}

class Guerreiro extends Personagem {
    public Guerreiro() {
        super("Guerreiro", 120, 20, 5, 10);
    }

    @Override
    public void habilidadeEspecial(Personagem inimigo) {
        int dano = (forca * 2) - inimigo.defesa;
        dano = Math.max(dano, 1);
        inimigo.hp -= dano;
        System.out.println("Guerreiro usou Golpe Poderoso causando " + dano + " de dano!");
    }
}

class Mago extends Personagem {
    public Mago() {
        super("Mago", 80, 5, 20, 5);
    }

    @Override
    public void habilidadeEspecial(Personagem inimigo) {
        int dano = (inteligencia * 2) - inimigo.defesa;
        dano = Math.max(dano, 1);
        inimigo.hp -= dano;
        defesa += 5;
        System.out.println("Mago lançou magia causando " + dano + " de dano e aumentou defesa!");
    }
}

public class RPGTurnBased {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        System.out.println("Escolha seu personagem: 1 - Guerreiro | 2 - Mago");
        int escolha = sc.nextInt();

        Personagem jogador = (escolha == 1) ? new Guerreiro() : new Mago();
        Personagem inimigo = (escolha == 1) ? new Mago() : new Guerreiro();

        System.out.println("Você escolheu: " + jogador.nome);
        System.out.println("Inimigo: " + inimigo.nome);

        while (jogador.hp > 0 && inimigo.hp > 0) {
            jogador.defendendo = false;
            inimigo.defendendo = false;

            System.out.println("\nSeu HP: " + jogador.hp + " | HP Inimigo: " + inimigo.hp);
            System.out.println("1 - Atacar | 2 - Habilidade Especial | 3 - Defender");
            int acao = sc.nextInt();

            switch (acao) {
                case 1:
                    jogador.atacar(inimigo);
                    break;
                case 2:
                    jogador.habilidadeEspecial(inimigo);
                    break;
                case 3:
                    jogador.defender();
                    break;
            }

            if (inimigo.hp <= 0) break;

            int acaoInimigo = rand.nextInt(3) + 1;
            switch (acaoInimigo) {
                case 1:
                    inimigo.atacar(jogador);
                    break;
                case 2:
                    inimigo.habilidadeEspecial(jogador);
                    break;
                case 3:
                    inimigo.defender();
                    break;
            }
        }

        if (jogador.hp > 0) {
            System.out.println("\nVocê venceu!");
        } else {
            System.out.println("\nVocê perdeu!");
        }

        sc.close();
    }
}
