
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        GerenciadorProjetos gp = new GerenciadorProjetos();

        // 1. Criar Quadro
        gp.criarQuadro("Desenvolvimento App", "Projeto mobile em Java");
        Quadro meuQuadro = gp.getQuadro(0);

        // 2. Criar Listas
        gp.adicionarLista(meuQuadro, "To Do");
        gp.adicionarLista(meuQuadro, "Doing");

        // 3. Criar Cartão na lista "To Do" (index 0)
        gp.adicionarCartao(meuQuadro.listas.get(0), 
                           "Configurar DB", 
                           "Instalar PostgreSQL", 
                           LocalDate.of(2023, 12, 31));

        System.out.println("--- Antes de mover ---");
        exibirStatus(meuQuadro);

        // 4. Mover cartão da lista 0 para a lista 1
        gp.moverCartao(meuQuadro, 0, 0, 1);

        System.out.println("\n--- Após mover para 'Doing' ---");
        exibirStatus(meuQuadro);
    }

    private static void exibirStatus(Quadro q) {
        System.out.println("Quadro: " + q.nome);
        for (Lista l : q.listas) {
            System.out.println("  Lista: " + l.nome);
            for (Cartao c : l.cartoes) {
                System.out.println("    Cartão: " + c);
            }
        }
    }
}