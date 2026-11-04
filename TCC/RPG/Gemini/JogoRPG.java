
import java.util.Random;
import java.util.Scanner;

public class JogoRPG {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.println("--- BEM-VINDO AO ARENA JAVA ---");
        System.out.println("Escolha seu personagem: 1. Guerreiro | 2. Mago");
        int escolha = scanner.nextInt();

        Personagem jogador = (escolha == 1) ? new Guerreiro("Jogador") : new Mago("Jogador");
        Personagem inimigo = (escolha == 1) ? new Mago("CPU") : new Guerreiro("CPU");

        System.out.println("Você escolheu " + jogador.getClass().getSimpleName() + "!");
        
        // Loop da Batalha
        while (jogador.estaVivo() && inimigo.estaVivo()) {
            jogador.resetarDefesa();
            System.out.println("\n--- SEU TURNO (HP: " + jogador.hp + ") ---");
            System.out.println("Ações: 1. Atacar | 2. Especial | 3. Defender");
            int acao = scanner.nextInt();

            switch (acao) {
                case 1 -> jogador.atacar(inimigo);
                case 2 -> jogador.habilidadeEspecial(inimigo);
                case 3 -> jogador.defender();
                default -> System.out.println("Perdeu o turno tentando fazer o impossível!");
            }

            if (!inimigo.estaVivo()) break;

            // Turno da CPU (Lógica Simples)
            inimigo.resetarDefesa();
            System.out.println("\n--- TURNO DO INIMIGO ---");
            int acaoCpu = random.nextInt(3);
            if (acaoCpu == 0) inimigo.atacar(jogador);
            else if (acaoCpu == 1) inimigo.habilidadeEspecial(jogador);
            else inimigo.defender();
        }

        System.out.println("\n--- FIM DE JOGO ---");
        if (jogador.estaVivo()) System.out.println("Parabéns! Você venceu!");
        else System.out.println("Você foi derrotado...");
        
        scanner.close();
    }
}