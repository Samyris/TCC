
import java.util.Random;
import java.util.Scanner;

public class JogoRPG {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.println("--- BEM-VINDO AO JAVA RPG ---");
        System.out.println("Escolha seu personagem: 1. Guerreiro | 2. Mago");
        int escolha = scanner.nextInt();

        Personagem jogador = (escolha == 1) ? new Guerreiro() : new Mago();
        Personagem inimigo = (escolha == 1) ? new Mago() : new Guerreiro();
        inimigo.nome = "Inimigo IA";

        System.out.println("\nVocê escolheu: " + jogador.nome);
        System.out.println("Lutando contra: " + inimigo.nome + "\n");

        // Loop de Combate
        while (jogador.estaVivo() && inimigo.estaVivo()) {
            jogador.resetarDefesa();
            
            // Turno do Jogador
            System.out.println("------------------------------");
            System.out.println("SEU HP: " + jogador.hp + " | HP INIMIGO: " + inimigo.hp);
            System.out.println("Sua vez! 1. Atacar | 2. Especial | 3. Defender");
            int acao = scanner.nextInt();

            switch (acao) {
                case 1 -> jogador.atacar(inimigo);
                case 2 -> jogador.habilidadeEspecial(inimigo);
                case 3 -> jogador.defender();
                default -> System.out.println("Ação inválida! Você perdeu o turno.");
            }

            if (!inimigo.estaVivo()) break;

            // Turno do Inimigo (IA Simples)
            inimigo.resetarDefesa();
            int acaoIA = random.nextInt(3);
            if (acaoIA == 0) inimigo.atacar(jogador);
            else if (acaoIA == 1) inimigo.habilidadeEspecial(jogador);
            else inimigo.defender();
        }

        System.out.println("\n--- FIM DE JOGO ---");
        if (jogador.estaVivo()) {
            System.out.println("Vitória! Você derrotou o " + inimigo.nome);
        } else {
            System.out.println("Derrota! O " + inimigo.nome + " venceu.");
        }
        scanner.close();
    }
}