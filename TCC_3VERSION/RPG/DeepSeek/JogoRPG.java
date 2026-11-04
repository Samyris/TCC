import java.util.Scanner;
import java.util.Random;

// Classe abstrata para personagens
abstract class Personagem {
    protected String nome;
    protected int hp;
    protected int hpMaximo;
    protected int forca;
    protected int inteligencia;
    protected int defesa;
    protected boolean defesaAtiva;
    protected Random random;
    
    public Personagem(String nome, int hp, int forca, int inteligencia, int defesa) {
        this.nome = nome;
        this.hp = hp;
        this.hpMaximo = hp;
        this.forca = forca;
        this.inteligencia = inteligencia;
        this.defesa = defesa;
        this.defesaAtiva = false;
        this.random = new Random();
    }
    
    public abstract void atacar(Personagem alvo);
    public abstract void habilidadeEspecial(Personagem alvo);
    public abstract void defender();
    
    public void receberDano(int dano) {
        int danoReduzido = dano;
        if (defesaAtiva) {
            danoReduzido = dano / 2;
            System.out.println(nome + " está defendendo! Dano reduzido pela metade!");
            defesaAtiva = false;
        }
        
        int danoFinal = Math.max(1, danoReduzido);
        hp -= danoFinal;
        if (hp < 0) hp = 0;
        
        System.out.println(nome + " recebeu " + danoFinal + " de dano! HP: " + hp + "/" + hpMaximo);
    }
    
    public void curar(int quantidade) {
        hp += quantidade;
        if (hp > hpMaximo) hp = hpMaximo;
        System.out.println(nome + " recuperou " + quantidade + " HP! HP atual: " + hp + "/" + hpMaximo);
    }
    
    public boolean estaVivo() {
        return hp > 0;
    }
    
    public void resetarDefesa() {
        defesaAtiva = false;
    }
    
    public void exibirStatus() {
        System.out.println("=== " + nome + " ===");
        System.out.println("HP: " + hp + "/" + hpMaximo);
        System.out.println("Força: " + forca);
        System.out.println("Inteligência: " + inteligencia);
        System.out.println("Defesa: " + defesa);
        System.out.println("=================");
    }
    
    public String getNome() {
        return nome;
    }
    
    public int getHp() {
        return hp;
    }
}

// Classe do Guerreiro
class Guerreiro extends Personagem {
    private boolean habilidadeUsada = false;
    
    public Guerreiro(String nome) {
        super(nome, 150, 30, 10, 20);
    }
    
    @Override
    public void atacar(Personagem alvo) {
        int dano = forca + random.nextInt(15);
        System.out.println(nome + " ataca com sua espada!");
        alvo.receberDano(dano);
    }
    
    @Override
    public void habilidadeEspecial(Personagem alvo) {
        if (!habilidadeUsada) {
            int dano = forca * 2 + random.nextInt(20);
            System.out.println(nome + " usa ATAQUE FURIOSO! Causa dano dobrado!");
            alvo.receberDano(dano);
            habilidadeUsada = true;
        } else {
            System.out.println("Você já usou sua habilidade especial! Use apenas uma vez por batalha!");
            atacar(alvo);
        }
    }
    
    @Override
    public void defender() {
        defesaAtiva = true;
        System.out.println(nome + " assume postura defensiva! Dano recebido será reduzido pela metade no próximo ataque!");
    }
}

// Classe do Mago
class Mago extends Personagem {
    private boolean buffDefesaAtivo = false;
    private int turnosBuff = 0;
    
    public Mago(String nome) {
        super(nome, 100, 10, 35, 10);
    }
    
    @Override
    public void atacar(Personagem alvo) {
        int dano = inteligencia + random.nextInt(15);
        System.out.println(nome + " lança uma bola de fogo!");
        alvo.receberDano(dano);
    }
    
    @Override
    public void habilidadeEspecial(Personagem alvo) {
        if (!buffDefesaAtivo) {
            int dano = inteligencia * 2 + random.nextInt(25);
            System.out.println(nome + usaMagiaPoderosa());
            alvo.receberDano(dano);
            
            // Aplica buff de defesa
            buffDefesaAtivo = true;
            turnosBuff = 2;
            defesa += 15;
            System.out.println(nome + " conjura Escudo Arcano! Defesa aumentada em 15 por 2 turnos!");
        } else {
            System.out.println("Buff de defesa já está ativo! Usando ataque normal...");
            atacar(alvo);
        }
    }
    
    private String usaMagiaPoderosa() {
        String[] magias = {"RAIO CÓSMICO", "EXPLOSÃO ARCANO", "METEORO", "TERREMOTO MÁGICO"};
        return magias[random.nextInt(magias.length)];
    }
    
    @Override
    public void defender() {
        defesaAtiva = true;
        System.out.println(nome + " cria uma barreira mágica! Dano reduzido pela metade no próximo ataque!");
    }
    
    public void atualizarBuff() {
        if (buffDefesaAtivo) {
            turnosBuff--;
            if (turnosBuff <= 0) {
                defesa -= 15;
                buffDefesaAtivo = false;
                System.out.println(nome + " perdeu o efeito do Escudo Arcano!");
            } else {
                System.out.println(nome + " ainda está protegido pelo Escudo Arcano por " + turnosBuff + " turno(s)!");
            }
        }
    }
}

// Classe principal do jogo
public class JogoRPG {
    private static Scanner scanner = new Scanner(System.in);
    private static Random random = new Random();
    
    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║     BEM-VINDO AO RPG DE BATALHA!     ║");
        System.out.println("║         Batalha por Turnos           ║");
        System.out.println("╚══════════════════════════════════════╝\n");
        
        Personagem jogador = escolherPersonagem();
        Personagem inimigo = criarInimigo(jogador);
        
        System.out.println("\n=== INÍCIO DA BATALHA ===\n");
        jogador.exibirStatus();
        System.out.println();
        inimigo.exibirStatus();
        
        batalha(jogador, inimigo);
        
        System.out.println("\n╔══════════════════════════════════════╗");
        if (jogador.estaVivo()) {
            System.out.println("║            VOCÊ VENCEU!               ║");
            System.out.println("║        Parabéns, guerreiro!           ║");
        } else {
            System.out.println("║            VOCÊ PERDEU!               ║");
            System.out.println("║         Melhor sorte na próxima!      ║");
        }
        System.out.println("╚══════════════════════════════════════╝");
        
        scanner.close();
    }
    
    private static Personagem escolherPersonagem() {
        System.out.println("Escolha seu personagem:");
        System.out.println("1 - Guerreiro (Alta vida e força, boa defesa)");
        System.out.println("2 - Mago (Alta inteligência, habilidades mágicas)");
        
        int escolha;
        do {
            System.out.print("Digite sua escolha (1 ou 2): ");
            escolha = scanner.nextInt();
            scanner.nextLine(); // Limpar buffer
        } while (escolha != 1 && escolha != 2);
        
        System.out.print("Digite o nome do seu personagem: ");
        String nome = scanner.nextLine();
        
        if (escolha == 1) {
            System.out.println("\nVocê escolheu o GUERREIRO!");
            return new Guerreiro(nome);
        } else {
            System.out.println("\nVocê escolheu o MAGO!");
            return new Mago(nome);
        }
    }
    
    private static Personagem criarInimigo(Personagem jogador) {
        String nomeInimigo = jogador instanceof Guerreiro ? "Bruxo Sombrio" : "Capitão Invencível";
        
        if (jogador instanceof Guerreiro) {
            return new Mago(nomeInimigo);
        } else {
            return new Guerreiro(nomeInimigo);
        }
    }
    
    private static void batalha(Personagem jogador, Personagem inimigo) {
        boolean turnoJogador = random.nextBoolean();
        
        while (jogador.estaVivo() && inimigo.estaVivo()) {
            System.out.println("\n" + "=".repeat(50));
            
            if (turnoJogador) {
                System.out.println("\n🔹 SEU TURNO! 🔹\n");
                turnoJogador(jogador, inimigo);
            } else {
                System.out.println("\n🔸 TURNO DO INIMIGO! 🔸\n");
                turnoInimigo(jogador, inimigo);
            }
            
            // Atualizar buffs especiais
            if (jogador instanceof Mago) {
                ((Mago) jogador).atualizarBuff();
            }
            if (inimigo instanceof Mago) {
                ((Mago) inimigo).atualizarBuff();
            }
            
            // Resetar defesa no início do próximo turno
            jogador.resetarDefesa();
            inimigo.resetarDefesa();
            
            turnoJogador = !turnoJogador;
        }
    }
    
    private static void turnoJogador(Personagem jogador, Personagem inimigo) {
        System.out.println("O que você deseja fazer?");
        System.out.println("1 - Atacar");
        System.out.println("2 - Usar Habilidade Especial");
        System.out.println("3 - Defender");
        System.out.println("4 - Exibir Status");
        
        int acao;
        do {
            System.out.print("Sua escolha: ");
            acao = scanner.nextInt();
            scanner.nextLine();
        } while (acao < 1 || acao > 4);
        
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
            case 4:
                jogador.exibirStatus();
                System.out.println();
                turnoJogador(jogador, inimigo); // Re-fazer o turno
                return;
        }
        
        verificarFimBatalha(jogador, inimigo);
    }
    
    private static void turnoInimigo(Personagem jogador, Personagem inimigo) {
        System.out.println(inimigo.getNome() + " está agindo...\n");
        
        // IA simples para o inimigo
        int acao;
        
        if (inimigo.getHp() < inimigo.hpMaximo * 0.3) {
            // Se estiver com pouca vida, tem 40% de chance de defender
            acao = random.nextInt(100) < 40 ? 3 : random.nextInt(2) + 1;
        } else {
            acao = random.nextInt(3) + 1;
        }
        
        switch (acao) {
            case 1:
                System.out.println(inimigo.getNome() + " decide ATACAR!");
                inimigo.atacar(jogador);
                break;
            case 2:
                System.out.println(inimigo.getNome() + " usa HABILIDADE ESPECIAL!");
                inimigo.habilidadeEspecial(jogador);
                break;
            case 3:
                System.out.println(inimigo.getNome() + " DEFENDE!");
                inimigo.defender();
                break;
        }
        
        verificarFimBatalha(jogador, inimigo);
    }
    
    private static void verificarFimBatalha(Personagem jogador, Personagem inimigo) {
        if (!jogador.estaVivo()) {
            System.out.println("\n💀 " + jogador.getNome() + " foi derrotado! 💀");
        } else if (!inimigo.estaVivo()) {
            System.out.println("\n✨ " + inimigo.getNome() + " foi derrotado! ✨");
        } else {
            // Mostrar status atual
            System.out.println("\n--- Status Atual ---");
            System.out.println(jogador.getNome() + ": " + jogador.getHp() + "/" + jogador.hpMaximo + " HP");
            System.out.println(inimigo.getNome() + ": " + inimigo.getHp() + "/" + inimigo.hpMaximo + " HP");
        }
    }
}