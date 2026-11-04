
import java.util.Random;
import java.util.Scanner;

public class JogoRPG {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.println("--- BEM-VINDO AO ARENA JAVA ---");
        System.out.println("Escolha seu personagem: 1. Guerreiro | 2. Mago");
        int escolha = scanner.nextInt();

        Personagem jogador = (escolha == 1) ? new Guerreiro() : new Mago();
        Personagem inimigo = (escolha == 1) ? new Mago() : new Guerreiro();
        inimigo.nome = "Inimigo (" + inimigo.nome + ")";

        System.out.println("\nVocê escolheu: " + jogador.nome);
        System.out.println("Iniciando combate contra: " + inimigo.nome + "\n");

        while (jogador.estaVivo() && inimigo.estaVivo()) {
            // TURNO DO JOGADOR
            System.out.println("\nSUA VEZ! HP: " + jogador.hp);
            System.out.println("1. Atacar | 2. Especial | 3. Defender");
            int acao = scanner.nextInt();

            switch (acao) {
                case 1 -> jogador.atacar(inimigo);
                case 2 -> jogador.habilidadeEspecial(inimigo);
                case 3 -> jogador.defender();
                default -> System.out.println("Você se atrapalhou e perdeu a vez!");
            }

            if (!inimigo.estaVivo()) break;

            // TURNO DO INIMIGO (IA Aleatória)
            System.out.println("\nTURNO DO INIMIGO...");
            int acaoInimigo = random.nextInt(3) + 1;
            if (acaoInimigo == 1) inimigo.atacar(jogador);
            else if (acaoInimigo == 2) inimigo.habilidadeEspecial(jogador);
            else inimigo.defender();
        }

        // FIM DE JOGO
        System.out.println("\n--- FIM DE JOGO ---");
        if (jogador.estaVivo()) {
            System.out.println("VITÓRIA! Você derrotou o " + inimigo.nome);
        } else {
            System.out.println("DERROTA! Você sucumbiu em batalha.");
        }
        scanner.close();
    }
}