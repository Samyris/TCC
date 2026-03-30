
import java.util.Random;
import java.util.Scanner;

public class RPGGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.println("--- Bem-vindo ao Java RPG ---");
        System.out.println("Escolha seu herói: 1. Guerreiro | 2. Mago");
        int escolha = scanner.nextInt();

        Personagem jogador = (escolha == 1) ? new Guerreiro() : new Mago();
        Personagem inimigo = (escolha == 1) ? new Mago() : new Guerreiro();
        inimigo.nome = "Inimigo (" + inimigo.nome + ")";

        while (jogador.estaVivo() && inimigo.estaVivo()) {
            // Turno do Jogador
            System.out.println("\n--- SEU TURNO ---");
            System.out.println("HP: " + jogador.hp + " | Inimigo HP: " + inimigo.hp);
            System.out.println("1. Atacar | 2. Especial | 3. Defender");
            int acao = scanner.nextInt();

            if (acao == 1) jogador.atacar(inimigo);
            else if (acao == 2) jogador.habilidadeEspecial(inimigo);
            else jogador.defender();

            if (!inimigo.estaVivo()) {
                System.out.println("\nVitória! O inimigo foi derrotado.");
                break;
            }

            // Turno do Inimigo (IA Simples)
            System.out.println("\n--- TURNO DO INIMIGO ---");
            int acaoInimigo = random.nextInt(3);
            if (acaoInimigo == 0) inimigo.atacar(jogador);
            else if (acaoInimigo == 1) inimigo.habilidadeEspecial(jogador);
            else inimigo.defender();

            if (!jogador.estaVivo()) {
                System.out.println("\nDerrota... Você caiu em combate.");
            }
        }
        scanner.close();
    }
}