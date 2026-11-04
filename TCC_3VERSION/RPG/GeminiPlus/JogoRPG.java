import java.util.Random;
import java.util.Scanner;

// Classe base para os personagens
abstract class Personagem {
    protected String nome;
    protected int hp, hpMaximo;
    protected int forca, inteligencia, defesa, defesaOriginal;
    protected boolean estaDefendendo;

    public Personagem(String nome, int hp, int forca, int inteligencia, int defesa) {
        this.nome = nome;
        this.hp = hp;
        this.hpMaximo = hp;
        this.forca = forca;
        this.inteligencia = inteligencia;
        this.defesa = defesa;
        this.defesaOriginal = defesa;
        this.estaDefendendo = false;
    }

    public String getNome() { return nome; }
    public int getHp() { return hp; }
    public boolean estaVivo() { return hp > 0; }

    public void receberDano(int danoBruto) {
        int danoReal = Math.max(0, danoBruto - defesa);
        hp -= danoReal;
        if (hp < 0) hp = 0;
        System.out.println("  -> " + nome + " recebeu " + danoReal + " de dano! (HP: " + hp + "/" + hpMaximo + ")");
    }

    // Ação 1: Atacar
    public void atacar(Personagem alvo) {
        System.out.println(nome + " desfere um ataque básico contra " + alvo.getNome() + "!");
        alvo.receberDano(forca);
    }

    // Ação 2: Defender
    public void defender() {
        System.out.println(nome + " assume uma postura defensiva, aumentando sua defesa!");
        estaDefendendo = true;
        defesa += 15; // Aumento temporário de defesa
    }

    // Reseta a defesa no início do turno se o personagem defendeu no turno anterior
    public void iniciarTurno() {
        if (estaDefendendo) {
            defesa = defesaOriginal;
            estaDefendendo = false;
        }
    }

    // Ação 3: Habilidade Especial (Implementada nas classes filhas)
    public abstract void usarHabilidadeEspecial(Personagem alvo);
}

// Personagem: Guerreiro
class Guerreiro extends Personagem {
    public Guerreiro() {
        // Alta força, HP alto, pouca inteligência
        super("Guerreiro", 100, 20, 5, 10);
    }

    @Override
    public void usarHabilidadeEspecial(Personagem alvo) {
        System.out.println(nome + " usa GOLPE DEVASTADOR, concentrando toda sua força!");
        alvo.receberDano(forca * 2); // Causa o dobro de dano da força
    }
}

// Personagem: Mago
class Mago extends Personagem {
    public Mago() {
        // HP menor, ataque físico baixo, alta inteligência
        super("Mago", 70, 5, 25, 5);
    }

    @Override
    public void atacar(Personagem alvo) {
        // O Mago usa a inteligência para seu ataque básico em vez de força física
        System.out.println(nome + " dispara um projétil mágico contra " + alvo.getNome() + "!");
        alvo.receberDano(inteligencia);
    }

    @Override
    public void usarHabilidadeEspecial(Personagem alvo) {
        System.out.println(nome + " usa EXPLOSÃO ARCANA! Causa dano massivo e ganha um escudo mágico!");
        alvo.receberDano((int)(inteligencia * 1.5));
        
        // Bônus adicional do especial do mago: ganha defesa permanente para o resto da batalha
        defesaOriginal += 5; 
        defesa += 5;
    }
}

// Classe principal para rodar o jogo
public class JogoRPG {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.println("=====================================");
        System.out.println("        BEM-VINDO AO RPG JAVA        ");
        System.out.println("=====================================");
        System.out.println("Escolha sua classe:");
        System.out.println("1. Guerreiro (Alto HP e Força)");
        System.out.println("2. Mago (Dano Mágico e Escudos)");
        System.out.print("Sua escolha: ");
        
        int escolha = scanner.nextInt();
        Personagem jogador;
        Personagem inimigo;

        if (escolha == 1) {
            jogador = new Guerreiro();
            inimigo = new Mago();
            System.out.println("\nVocê escolheu o Guerreiro! Seu oponente será o Mago.");
        } else {
            jogador = new Mago();
            inimigo = new Guerreiro();
            System.out.println("\nVocê escolheu o Mago! Seu oponente será o Guerreiro.");
        }

        inimigo.nome = "Inimigo (" + inimigo.nome + ")";
        int turno = 1;

        // Loop principal do jogo
        while (jogador.estaVivo() && inimigo.estaVivo()) {
            System.out.println("\n--- TURNO " + turno + " ---");
            System.out.println("Seu HP: " + jogador.getHp() + " | HP do Inimigo: " + inimigo.getHp());
            
            // Turno do Jogador
            jogador.iniciarTurno();
            System.out.println("\nEscolha sua ação:");
            System.out.println("1. Atacar");
            System.out.println("2. Habilidade Especial");
            System.out.println("3. Defender");
            System.out.print("Ação: ");
            
            int acao = scanner.nextInt();
            System.out.println();
            
            switch (acao) {
                case 1:
                    jogador.atacar(inimigo);
                    break;
                case 2:
                    jogador.usarHabilidadeEspecial(inimigo);
                    break;
                case 3:
                    jogador.defender();
                    break;
                default:
                    System.out.println("Ação inválida! Você perdeu o turno de tanto pensar.");
            }

            // Verifica se o inimigo morreu após o ataque do jogador
            if (!inimigo.estaVivo()) {
                break;
            }

            // Turno do Inimigo
            System.out.println("\nTurno do oponente...");
            inimigo.iniciarTurno();
            
            // IA simples para o inimigo: escolhe uma ação aleatória (1 a 3)
            int acaoInimigo = random.nextInt(3) + 1;
            
            // A IA será mais esperta e atacará em vez de curar/defender se o jogador estiver com 1 de HP
            if (jogador.getHp() <= 10) acaoInimigo = 1; 

            switch (acaoInimigo) {
                case 1:
                    inimigo.atacar(jogador);
                    break;
                case 2:
                    inimigo.usarHabilidadeEspecial(jogador);
                    break;
                case 3:
                    inimigo.defender();
                    break;
            }
            
            turno++;
        }

        // Fim de jogo
        System.out.println("\n=====================================");
        if (jogador.estaVivo()) {
            System.out.println("VITÓRIA! Você derrotou o " + inimigo.getNome() + "!");
        } else {
            System.out.println("DERROTA! O " + inimigo.getNome() + " venceu a batalha.");
        }
        System.out.println("=====================================");
        
        scanner.close();
    }
}