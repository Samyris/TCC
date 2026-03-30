import java.util.*;

// CLASSE BASE PERSONAGEM
abstract class Personagem {
    protected String nome;
    protected int hp;
    protected int forca;
    protected int inteligencia;
    protected int defesa;
    protected boolean defendendo;

    public Personagem(String nome, int hp, int forca, int inteligencia, int defesa) {
        this.nome = nome;
        this.hp = hp;
        this.forca = forca;
        this.inteligencia = inteligencia;
        this.defesa = defesa;
        this.defendendo = false;
    }

    public boolean estaVivo() {
        return hp > 0;
    }

    public void receberDano(int dano) {
        int defesaAtual = defendendo ? defesa * 2 : defesa;
        int danoFinal = Math.max(0, dano - defesaAtual);
        hp -= danoFinal;
        System.out.println(nome + " recebeu " + danoFinal + " de dano. HP restante: " + hp);
        defendendo = false;
    }

    public void defender() {
        defendendo = true;
        System.out.println(nome + " está defendendo! Defesa dobrada no próximo turno.");
    }

    public abstract void atacar(Personagem inimigo);
    public abstract void habilidadeEspecial(Personagem inimigo);

    public String getNome() {
        return nome;
    }
}

// GUERREIRO
class Guerreiro extends Personagem {

    public Guerreiro(String nome) {
        super(nome, 120, 25, 5, 10);
    }

    @Override
    public void atacar(Personagem inimigo) {
        System.out.println(nome + " ataca com espada!");
        inimigo.receberDano(forca);
    }

    @Override
    public void habilidadeEspecial(Personagem inimigo) {
        System.out.println(nome + " usa GOLPE PODEROSO!");
        inimigo.receberDano(forca * 2);
    }
}

// MAGO
class Mago extends Personagem {

    public Mago(String nome) {
        super(nome, 80, 10, 30, 5);
    }

    @Override
    public void atacar(Personagem inimigo) {
        System.out.println(nome + " lança magia básica!");
        inimigo.receberDano(inteligencia);
    }

    @Override
    public void habilidadeEspecial(Personagem inimigo) {
        System.out.println(nome + " usa MAGIA ARCANA!");
        inimigo.receberDano(inteligencia * 2);
        this.defesa += 5;
        System.out.println(nome + " aumentou sua defesa temporariamente!");
    }
}

// JOGO PRINCIPAL
public class RPGTurnBased {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== RPG TURN-BASED ===");
        System.out.println("Escolha seu personagem:");
        System.out.println("1 - Guerreiro");
        System.out.println("2 - Mago");

        int escolha = scanner.nextInt();

        Personagem jogador;
        if (escolha == 1) {
            jogador = new Guerreiro("Guerreiro");
        } else {
            jogador = new Mago("Mago");
        }

        // Inimigo simples (Guerreiro)
        Personagem inimigo = new Guerreiro("Inimigo");

        System.out.println("\nVocê escolheu: " + jogador.getNome());

        // LOOP DO JOGO
        while (jogador.estaVivo() && inimigo.estaVivo()) {

            System.out.println("\n--- Seu turno ---");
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

            if (!inimigo.estaVivo()) break;

            // TURNO DO INIMIGO (IA SIMPLES)
            System.out.println("\n--- Turno do Inimigo ---");
            int acaoInimigo = new Random().nextInt(3) + 1;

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

        // RESULTADO FINAL
        System.out.println("\n=== FIM DE JOGO ===");
        if (jogador.estaVivo()) {
            System.out.println("🎉 Você venceu!");
        } else {
            System.out.println("💀 Você foi derrotado...");
        }

        scanner.close();
    }
}