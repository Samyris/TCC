import java.util.Random;
import java.util.Scanner;

// Classe base para todos os personagens do jogo
abstract class Personagem {
    protected String nome;
    protected int hp;
    protected int hpMax;
    protected int forca;
    protected int inteligencia;
    protected int defesa;
    protected boolean defendendo;

    public Personagem(String nome, int hp, int forca, int inteligencia, int defesa) {
        this.nome = nome;
        this.hp = hp;
        this.hpMax = hp;
        this.forca = forca;
        this.inteligencia = inteligencia;
        this.defesa = defesa;
        this.defendendo = false;
    }

    public boolean isVivo() {
        return hp > 0;
    }

    public String getNome() {
        return nome;
    }

    public int getHp() {
        return hp;
    }

    // Ação 1: Atacar (Ataque básico físico)
    public void atacar(Personagem alvo) {
        System.out.println("\n>>> " + this.nome + " ataca " + alvo.getNome() + " com um ataque básico!");
        int dano = this.forca + new Random().nextInt(5); // Dano base + variação
        alvo.receberDano(dano);
    }

    // Ação 2: Defender (Prepara-se para o próximo turno)
    public void defender() {
        this.defendendo = true;
        System.out.println("\n>>> " + this.nome + " assume uma postura defensiva! Sua defesa aumentará neste turno.");
    }

    // Ação 3: Habilidade Especial (Cada classe implementa a sua)
    public abstract void usarHabilidadeEspecial(Personagem alvo);

    // Lógica para calcular e aplicar o dano recebido
    public void receberDano(int danoBruto) {
        // Se estiver defendendo, a defesa é dobrada contra aquele ataque
        int defesaAtual = defendendo ? defesa * 2 : defesa;
        int danoReal = danoBruto - defesaAtual;

        if (danoReal < 0) danoReal = 0; // O dano não pode ser negativo

        this.hp -= danoReal;
        if (this.hp < 0) this.hp = 0;

        if (danoReal > 0) {
            System.out.println("    " + this.nome + " recebeu " + danoReal + " de dano! (HP: " + this.hp + "/" + this.hpMax + ")");
        } else {
            System.out.println("    O ataque foi totalmente bloqueado pela defesa de " + this.nome + "!");
        }
    }

    // Remove o status de defesa no início de um novo turno
    public void resetarDefesa() {
        this.defendendo = false;
    }
}

// Classe Guerreiro
class Guerreiro extends Personagem {
    public Guerreiro(String nome) {
        // Nome, HP, Força, Inteligência, Defesa
        super(nome, 120, 20, 5, 12);
    }

    @Override
    public void usarHabilidadeEspecial(Personagem alvo) {
        System.out.println("\n>>> " + this.nome + " usa GOLPE DEVASTADOR! Um ataque focado na força física.");
        // Causa muito mais dano físico
        int dano = (this.forca * 2) + new Random().nextInt(10);
        alvo.receberDano(dano);
    }
}

// Classe Mago
class Mago extends Personagem {
    public Mago(String nome) {
        // Nome, HP, Força, Inteligência, Defesa
        super(nome, 80, 5, 25, 6);
    }

    @Override
    public void usarHabilidadeEspecial(Personagem alvo) {
        System.out.println("\n>>> " + this.nome + " conjura BOLA DE FOGO! Um ataque baseado em inteligência.");
        // Causa dano mágico ignorando parte da defesa (simulado com dano alto baseado em Inteligência)
        int dano = (this.inteligencia * 2) + new Random().nextInt(15);
        alvo.receberDano(dano);
    }

    @Override
    public void defender() {
        this.defendendo = true;
        System.out.println("\n>>> " + this.nome + " conjura um ESCUDO DE MANA! Sua defesa aumenta significativamente contra o próximo ataque.");
        // A lógica do escudo de mana é aplicada no método receberDano (dobrando a defesa)
    }
}

// Classe Inimigo (Um monstro genérico para você enfrentar)
class Inimigo extends Personagem {
    public Inimigo(String nome) {
        super(nome, 100, 15, 5, 8);
    }

    @Override
    public void usarHabilidadeEspecial(Personagem alvo) {
        System.out.println("\n>>> " + this.nome + " usa INVESTIDA BRUTAL!");
        int dano = this.forca + 15;
        alvo.receberDano(dano);
    }

    // Inteligência artificial simples para o inimigo
    public void acaoAleatoria(Personagem jogador) {
        Random rand = new Random();
        int escolha = rand.nextInt(3); // 0, 1 ou 2

        if (escolha == 0) {
            this.atacar(jogador);
        } else if (escolha == 1) {
            this.usarHabilidadeEspecial(jogador);
        } else {
            this.defender();
        }
    }
}

// Classe Principal que controla o fluxo do jogo
public class JogoRPG {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Personagem jogador = null;
        Personagem inimigo = new Inimigo("Orc Furioso");

        System.out.println("===================================");
        System.out.println("    BEM-VINDO AO RPG EM JAVA!      ");
        System.out.println("===================================");
        System.out.println("Escolha sua classe:");
        System.out.println("1 - Guerreiro (Alto HP, Alta Força, Boa Defesa)");
        System.out.println("2 - Mago (Baixo HP, Alta Inteligência, Habilidades Fortes)");
        System.out.print("Sua escolha: ");
        
        int escolhaClasse = scanner.nextInt();

        if (escolhaClasse == 1) {
            jogador = new Guerreiro("Guerreiro");
            System.out.println("\nVocê escolheu o Guerreiro! Prepare-se para a batalha.");
        } else {
            jogador = new Mago("Mago");
            System.out.println("\nVocê escolheu o Mago! Prepare-se para a batalha.");
        }

        System.out.println("Um " + inimigo.getNome() + " selvagem apareceu!");

        // Loop principal do jogo (Turnos)
        int turno = 1;
        while (jogador.isVivo() && inimigo.isVivo()) {
            System.out.println("\n--- TURNO " + turno + " ---");
            System.out.println(jogador.getNome() + " HP: " + jogador.getHp());
            System.out.println(inimigo.getNome() + " HP: " + inimigo.getHp());
            System.out.println("-----------------");

            // Resetar defesas no início do turno para que o bônus dure apenas uma rodada
            jogador.resetarDefesa();
            inimigo.resetarDefesa();

            // Turno do Jogador
            System.out.println("Escolha sua ação:");
            System.out.println("1 - Atacar");
            System.out.println("2 - Usar Habilidade Especial");
            System.out.println("3 - Defender");
            System.out.print("Sua ação: ");
            
            int acao = scanner.nextInt();

            if (acao == 1) {
                jogador.atacar(inimigo);
            } else if (acao == 2) {
                jogador.usarHabilidadeEspecial(inimigo);
            } else if (acao == 3) {
                jogador.defender();
            } else {
                System.out.println("Ação inválida! Você perdeu o turno de confusão.");
            }

            // Verifica se o inimigo morreu antes do turno dele
            if (!inimigo.isVivo()) {
                break;
            }

            // Turno do Inimigo
            // Como é um Inimigo instanciado da nossa classe, precisamos fazer o cast
            ((Inimigo) inimigo).acaoAleatoria(jogador);

            turno++;
        }

        // Fim de jogo
        System.out.println("\n===================================");
        if (jogador.isVivo()) {
            System.out.println("    VITÓRIA! Você derrotou o " + inimigo.getNome() + "!");
        } else {
            System.out.println("    DERROTA! Você foi morto pelo " + inimigo.getNome() + "...");
        }
        System.out.println("===================================");

        scanner.close();
    }
}