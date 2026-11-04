import java.util.Scanner;
import java.util.Random;

abstract class Personagem {
    String nome;
    int hp;
    int forca;
    int inteligencia;
    int defesa;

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

    public void atacar(Personagem inimigo) {
        int dano = Math.max(0, forca - inimigo.defesa);
        inimigo.hp -= dano;
        System.out.println(nome + " atacou causando " + dano + " de dano!");
    }

    public abstract void habilidadeEspecial(Personagem inimigo);

    public void defender() {
        defesa += 2;
        System.out.println(nome + " está defendendo! Defesa aumentada temporariamente.");
    }
}

class Guerreiro extends Personagem {
    public Guerreiro() {
        super("Guerreiro", 100, 15, 5, 8);
    }

    @Override
    public void habilidadeEspecial(Personagem inimigo) {
        int dano = Math.max(0, (forca * 2) - inimigo.defesa);
        inimigo.hp -= dano;
        System.out.println(nome + " usou Golpe Poderoso causando " + dano + " de dano!");
    }
}

class Mago extends Personagem {
    public Mago() {
        super("Mago", 80, 6, 15, 5);
    }

    @Override
    public void habilidadeEspecial(Personagem inimigo) {
        int dano = Math.max(0, inteligencia * 2 - inimigo.defesa);
        inimigo.hp -= dano;
        System.out.println(nome + " lançou Magia causando " + dano + " de dano!");
    }

    @Override
    public void defender() {
        defesa += 5;
        System.out.println(nome + " conjurou Escudo Mágico! Defesa aumentada temporariamente.");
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
        System.out.println("Seu inimigo é: " + inimigo.nome);

        while (jogador.estaVivo() && inimigo.estaVivo()) {
            System.out.println("\nSeu HP: " + jogador.hp + " | HP Inimigo: " + inimigo.hp);
            System.out.println("Escolha sua ação: 1 - Atacar | 2 - Habilidade Especial | 3 - Defender");
            int acao = sc.nextInt();

            switch (acao) {
                case 1 -> jogador.atacar(inimigo);
                case 2 -> jogador.habilidadeEspecial(inimigo);
                case 3 -> jogador.defender();
                default -> System.out.println("Ação inválida!");
            }

            if (!inimigo.estaVivo()) break;

            // Turno do inimigo (IA simples)
            int acaoInimigo = rand.nextInt(3) + 1;
            switch (acaoInimigo) {
                case 1 -> inimigo.atacar(jogador);
                case 2 -> inimigo.habilidadeEspecial(jogador);
                case 3 -> inimigo.defender();
            }
        }

        if (jogador.estaVivo()) {
            System.out.println("\nVocê venceu!");
        } else {
            System.out.println("\nVocê foi derrotado...");
        }

        sc.close();
    }
}
