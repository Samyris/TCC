
import java.util.Random;
import java.util.Scanner;


public class JogoRPG {
    private static Scanner scanner = new Scanner(System.in);
    private static Random random = new Random();
    
    public static void main(String[] args) {
        System.out.println("=== BEM-VINDO AO JOGO RPG TURN-BASED ===\n");
        
        // Escolha do personagem
        Personagem jogador = escolherPersonagem();
        Personagem inimigo = criarInimigo();
        
        System.out.println("\n=== INÍCIO DA BATALHA ===");
        System.out.println("Você escolheu: " + jogador.getNome());
        System.out.println("Seu oponente: " + inimigo.getNome());
        
        boolean turnoJogador = true;
        
        // Loop principal do jogo
        while (jogador.estaVivo() && inimigo.estaVivo()) {
            if (turnoJogador) {
                System.out.println("\n=== SEU TURNO ===");
                turnoJogador(jogador, inimigo);
            } else {
                System.out.println("\n=== TURNO DO INIMIGO ===");
                turnoInimigo(jogador, inimigo);
            }
            
            // Mostrar status após cada turno
            jogador.mostrarStatus();
            inimigo.mostrarStatus();
            
            turnoJogador = !turnoJogador;
        }
        
        // Resultado final
        System.out.println("\n=== FIM DE JOGO ===");
        if (jogador.estaVivo()) {
            System.out.println("Parabéns! Você venceu a batalha!");
        } else {
            System.out.println("Game Over! Você foi derrotado!");
        }
        
        scanner.close();
    }
    
    private static Personagem escolherPersonagem() {
        System.out.println("Escolha seu personagem:");
        System.out.println("1 - Guerreiro (Alta vida e defesa, ataques poderosos)");
        System.out.println("2 - Mago (Alto dano mágico, habilidades de proteção)");
        
        int escolha = 0;
        while (escolha != 1 && escolha != 2) {
            System.out.print("Digite 1 ou 2: ");
            try {
                escolha = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida!");
            }
        }
        
        System.out.print("Digite o nome do seu personagem: ");
        String nome = scanner.nextLine();
        
        if (escolha == 1) {
            return new Guerreiro(nome);
        } else {
            return new Mago(nome);
        }
    }
    
    private static Personagem criarInimigo() {
        // Inimigo aleatório
        int tipo = random.nextInt(2);
        if (tipo == 0) {
            return new Guerreiro("Orc Guerreiro");
        } else {
            return new Mago("Feiticeiro Sombrio");
        }
    }
    
    private static void turnoJogador(Personagem jogador, Personagem inimigo) {
        System.out.println("Escolha uma ação:");
        System.out.println("1 - Atacar");
        System.out.println("2 - Habilidade Especial");
        System.out.println("3 - Defender");
        
        int acao = 0;
        while (acao < 1 || acao > 3) {
            System.out.print("Digite 1, 2 ou 3: ");
            try {
                acao = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida!");
            }
        }
        
        switch (acao) {
            case 1:
                int dano = jogador.atacar();
                System.out.println("Dano causado: " + dano);
                inimigo.receberDano(dano);
                break;
            case 2:
                int danoEspecial = jogador.habilidadeEspecial();
                if (danoEspecial > 0) {
                    System.out.println("Dano da habilidade especial: " + danoEspecial);
                    inimigo.receberDano(danoEspecial);
                }
                break;
            case 3:
                jogador.defender();
                break;
        }
        
        // Resetar defesa especial no final do turno
        if (jogador instanceof Guerreiro) {
            ((Guerreiro) jogador).resetDefesaEspecial();
        } else if (jogador instanceof Mago) {
            ((Mago) jogador).resetDefesaEspecial();
        }
    }
    
    private static void turnoInimigo(Personagem jogador, Personagem inimigo) {
        // IA simples para o inimigo
        int acao = random.nextInt(3); // 0, 1 ou 2
        
        switch (acao) {
            case 0: // Atacar
                int dano = inimigo.atacar();
                System.out.println("Dano causado: " + dano);
                jogador.receberDano(dano);
                break;
            case 1: // Habilidade especial
                if (inimigo.getHp() < inimigo.getHpMaximo() / 3) {
                    // Se estiver com pouca vida, tenta defender ou usar habilidade especial defensiva
                    if (inimigo instanceof Mago) {
                        inimigo.habilidadeEspecial();
                        System.out.println(inimigo.getNome() + " usou Escudo Arcano!");
                    } else {
                        inimigo.defender();
                    }
                } else {
                    int danoEspecial = inimigo.habilidadeEspecial();
                    if (danoEspecial > 0) {
                        System.out.println("Dano da habilidade especial: " + danoEspecial);
                        jogador.receberDano(danoEspecial);
                    }
                }
                break;
            case 2: // Defender
                inimigo.defender();
                break;
        }
        
        // Resetar defesa especial no final do turno
        if (inimigo instanceof Guerreiro) {
            ((Guerreiro) inimigo).resetDefesaEspecial();
        } else if (inimigo instanceof Mago) {
            ((Mago) inimigo).resetDefesaEspecial();
        }
    }
}