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
        int danoFinal = dano;
        if (defesaAtiva) {
            danoFinal = dano / 2;
            System.out.println(nome + " está defendendo! Dano reduzido pela metade!");
            defesaAtiva = false;
        }
        
        this.hp -= danoFinal;
        if (this.hp < 0) this.hp = 0;
        System.out.println(nome + " recebeu " + danoFinal + " de dano! HP: " + this.hp + "/" + this.hpMaximo);
    }
    
    public boolean estaVivo() {
        return hp > 0;
    }
    
    public void exibirStatus() {
        System.out.println("\n=== STATUS DO " + nome.toUpperCase() + " ===");
        System.out.println("HP: " + hp + "/" + hpMaximo);
        System.out.println("Força: " + forca);
        System.out.println("Inteligência: " + inteligencia);
        System.out.println("Defesa: " + defesa);
        System.out.println("==========================\n");
    }
    
    public String getNome() {
        return nome;
    }
    
    public int getHp() {
        return hp;
    }
}

// Classe Guerreiro
class Guerreiro extends Personagem {
    private int habilidadeCooldown;
    
    public Guerreiro(String nome) {
        super(nome, 150, 25, 10, 15);
        this.habilidadeCooldown = 0;
    }
    
    @Override
    public void atacar(Personagem alvo) {
        int dano = forca + random.nextInt(10);
        System.out.println(nome + " desfere um golpe poderoso!");
        alvo.receberDano(dano);
    }
    
    @Override
    public void habilidadeEspecial(Personagem alvo) {
        if (habilidadeCooldown > 0) {
            System.out.println("Habilidade em cooldown! Ainda faltam " + habilidadeCooldown + " turno(s)!");
            return;
        }
        
        System.out.println(nome + " usa FÚRIA DO GUERREIRO!");
        int dano = (forca * 2) + random.nextInt(15);
        System.out.println("Dano massivo causado!");
        alvo.receberDano(dano);
        habilidadeCooldown = 3;
    }
    
    @Override
    public void defender() {
        System.out.println(nome + " levanta o escudo e se prepara para defender!");
        defesaAtiva = true;
    }
    
    public void atualizarCooldown() {
        if (habilidadeCooldown > 0) {
            habilidadeCooldown--;
        }
    }
}

// Classe Mago
class Mago extends Personagem {
    private int defesaTemporaria;
    private int turnosDefesaExtra;
    
    public Mago(String nome) {
        super(nome, 120, 12, 25, 8);
        this.defesaTemporaria = 0;
        this.turnosDefesaExtra = 0;
    }
    
    @Override
    public void atacar(Personagem alvo) {
        int dano = inteligencia + random.nextInt(12);
        System.out.println(nome + " lança uma bola de fogo!");
        alvo.receberDano(dano);
    }
    
    @Override
    public void habilidadeEspecial(Personagem alvo) {
        System.out.println(nome + " usa ESCUDO ARCANO!");
        defesaTemporaria = defesa + 10;
        turnosDefesaExtra = 3;
        System.out.println(nome + " aumentou sua defesa temporariamente para " + defesaTemporaria + "!");
        
        // Também causa dano mágico
        int dano = inteligencia + random.nextInt(15);
        System.out.println("O escudo arcano também causa dano mágico!");
        alvo.receberDano(dano);
    }
    
    @Override
    public void defender() {
        System.out.println(nome + " cria uma barreira mágica!");
        defesaAtiva = true;
    }
    
    @Override
    public void receberDano(int dano) {
        int defesaAtual = defesaTemporaria > 0 ? defesaTemporaria : defesa;
        int danoFinal = dano - (defesaAtual / 2);
        if (danoFinal < 0) danoFinal = 0;
        
        if (defesaAtiva) {
            danoFinal = danoFinal / 2;
            System.out.println(nome + " está defendendo! Dano reduzido pela metade!");
            defesaAtiva = false;
        }
        
        this.hp -= danoFinal;
        if (this.hp < 0) this.hp = 0;
        System.out.println(nome + " recebeu " + danoFinal + " de dano! HP: " + this.hp + "/" + this.hpMaximo);
        
        // Atualiza defesa temporária
        if (turnosDefesaExtra > 0) {
            turnosDefesaExtra--;
            if (turnosDefesaExtra == 0) {
                defesaTemporaria = 0;
                System.out.println(nome + " perdeu o efeito do Escudo Arcano!");
            }
        }
    }
}

// Classe principal do jogo
public class JogoRPG {
    private static Scanner scanner = new Scanner(System.in);
    private static Random random = new Random();
    
    public static void main(String[] args) {
        System.out.println("======================================");
        System.out.println("    BEM-VINDO AO RPG DE BATALHA!");
        System.out.println("======================================\n");
        
        Personagem jogador = escolherPersonagem();
        Personagem inimigo = criarInimigo();
        
        System.out.println("\n" + jogador.getNome() + " VS " + inimigo.getNome());
        System.out.println("A batalha começa!\n");
        
        iniciarBatalha(jogador, inimigo);
        
        scanner.close();
    }
    
    private static Personagem escolherPersonagem() {
        System.out.println("Escolha seu personagem:");
        System.out.println("1 - Guerreiro");
        System.out.println("2 - Mago");
        System.out.print("Sua escolha: ");
        
        int escolha = scanner.nextInt();
        scanner.nextLine(); // Limpar buffer
        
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
    
    private static Personagem criarInimigo() {
        String[] nomes = {"Dark Knight", "Necromancer", "Shadow Lord", "Demon"};
        String nomeInimigo = nomes[random.nextInt(nomes.length)];
        
        if (random.nextBoolean()) {
            return new Guerreiro(nomeInimigo);
        } else {
            return new Mago(nomeInimigo);
        }
    }
    
    private static void iniciarBatalha(Personagem jogador, Personagem inimigo) {
        boolean turnoJogador = true;
        
        while (jogador.estaVivo() && inimigo.estaVivo()) {
            if (turnoJogador) {
                turnoJogador(jogador, inimigo);
            } else {
                turnoInimigo(jogador, inimigo);
            }
            
            // Atualiza cooldowns
            if (jogador instanceof Guerreiro) {
                ((Guerreiro) jogador).atualizarCooldown();
            }
            if (inimigo instanceof Guerreiro) {
                ((Guerreiro) inimigo).atualizarCooldown();
            }
            
            turnoJogador = !turnoJogador;
            
            if (jogador.estaVivo() && inimigo.estaVivo()) {
                System.out.println("\n--- Pressione ENTER para continuar ---");
                scanner.nextLine();
            }
        }
        
        exibirResultado(jogador, inimigo);
    }
    
    private static void turnoJogador(Personagem jogador, Personagem inimigo) {
        System.out.println("\n=== SEU TURNO ===");
        jogador.exibirStatus();
        System.out.println("Escolha uma ação:");
        System.out.println("1 - Atacar");
        System.out.println("2 - Habilidade Especial");
        System.out.println("3 - Defender");
        System.out.print("Sua escolha: ");
        
        int acao = scanner.nextInt();
        scanner.nextLine();
        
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
                System.out.println("Ação inválida! Atacando automaticamente.");
                jogador.atacar(inimigo);
        }
        
        if (!inimigo.estaVivo()) {
            return;
        }
        
        System.out.println("\n" + inimigo.getNome() + " HP: " + inimigo.getHp() + "/" + 
                          (inimigo instanceof Guerreiro ? "150" : "120"));
    }
    
    private static void turnoInimigo(Personagem jogador, Personagem inimigo) {
        System.out.println("\n=== TURNO DO INIMIGO ===");
        inimigo.exibirStatus();
        
        // IA simples para o inimigo
        int acao = random.nextInt(100);
        
        if (acao < 60) {
            // 60% chance de atacar
            System.out.println(inimigo.getNome() + " decide atacar!");
            inimigo.atacar(jogador);
        } else if (acao < 85) {
            // 25% chance de usar habilidade especial
            System.out.println(inimigo.getNome() + " usa habilidade especial!");
            inimigo.habilidadeEspecial(jogador);
        } else {
            // 15% chance de defender
            System.out.println(inimigo.getNome() + " decide defender!");
            inimigo.defender();
        }
        
        if (!jogador.estaVivo()) {
            return;
        }
        
        System.out.println("\n" + jogador.getNome() + " HP: " + jogador.getHp() + "/" + 
                          (jogador instanceof Guerreiro ? "150" : "120"));
    }
    
    private static void exibirResultado(Personagem jogador, Personagem inimigo) {
        System.out.println("\n======================================");
        System.out.println("            FIM DE JOGO!");
        System.out.println("======================================\n");
        
        if (jogador.estaVivo()) {
            System.out.println("🎉 PARABÉNS! " + jogador.getNome() + " VENCEU A BATALHA! 🎉");
            System.out.println("HP restante: " + jogador.getHp());
        } else {
            System.out.println("💀 GAME OVER! " + inimigo.getNome() + " VENCEU! 💀");
            System.out.println("Seu personagem foi derrotado...");
        }
        
        System.out.println("\nObrigado por jogar!");
    }
}