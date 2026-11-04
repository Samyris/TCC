import java.util.Random;
import java.util.Scanner;

// Classe base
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

    public void atacar(Personagem alvo) {
        int dano = forca - alvo.defesa;
        if (alvo.defendendo) {
            dano /= 2;
        }
        dano = Math.max(dano, 1);

        alvo.hp -= dano;
        System.out.println(nome + " atacou " + alvo.nome + " causando " + dano + " de dano!");
    }

    public void defender() {
        defendendo = true;
        System.out.println(nome + " está defendendo (dano reduzido no próximo turno)!");
    }

    public abstract void habilidadeEspecial(Personagem alvo);

    public boolean estaVivo() {
        return hp > 0;
    }

    public void resetarDefesa() {
        defendendo = false;
    }
}

// Guerreiro
class Guerreiro extends Personagem {

    public Guerreiro() {
        super("Guerreiro", 120, 20, 5, 10);
    }

    @Override
    public void habilidadeEspecial(Personagem alvo) {
        int dano = (forca * 2) - alvo.defesa;
        if (alvo.defendendo) {
            dano /= 2;
        }
        dano = Math.max(dano, 1);

        alvo.hp -= dano;
        System.out.println(nome + " usou Golpe Poderoso causando " + dano + " de dano!");
    }
}

// Mago
class Mago extends Personagem {

    public Mago() {
        super("Mago", 100, 10, 20, 5);
    }

    @Override
    public void habilidadeEspecial(Personagem alvo) {
        int dano = (inteligencia * 2) - alvo.defesa;
        if (alvo.defendendo) {
            dano /= 2;
        }
        dano = Math.max(dano, 1);

        alvo.hp -= dano;
        this.defesa += 5; // buff temporário
        System.out.println(nome + " lançou magia causando " + dano + " de dano e aumentou sua defesa!");
    }
}

// Classe principal
public class RPGGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.println("Escolha seu personagem:");
        System.out.println("1 - Guerreiro");
        System.out.println("2 - Mago");

        int escolha = scanner.nextInt();

        Personagem jogador;
        if (escolha == 1) {
            jogador = new Guerreiro();
        } else {
            jogador = new Mago();
        }

        // Inimigo aleatório
        Personagem inimigo = random.nextBoolean() ? new Guerreiro() : new Mago();

        System.out.println("Você escolheu: " + jogador.nome);
        System.out.println("Inimigo: " + inimigo.nome);

        // Loop do jogo
        while (jogador.estaVivo() && inimigo.estaVivo()) {
            jogador.resetarDefesa();
            inimigo.resetarDefesa();

            System.out.println("\nSeu HP: " + jogador.hp + " | HP Inimigo: " + inimigo.hp);
            System.out.println("Escolha ação:");
            System.out.println("1 - Atacar");
            System.out.println("2 - Habilidade Especial");
            System.out.println("3 - Defender");

            int acao = scanner.nextInt();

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
                default:
                    System.out.println("Ação inválida!");
            }

            // Verifica se inimigo morreu
            if (!inimigo.estaVivo()) break;

            // IA do inimigo
            int acaoInimigo = random.nextInt(3);

            switch (acaoInimigo) {
                case 0:
                    inimigo.atacar(jogador);
                    break;
                case 1:
                    inimigo.habilidadeEspecial(jogador);
                    break;
                case 2:
                    inimigo.defender();
                    break;
            }
        }

        // Resultado
        if (jogador.estaVivo()) {
            System.out.println("\n🎉 Você venceu!");
        } else {
            System.out.println("\n💀 Você perdeu!");
        }

        scanner.close();
    }
}