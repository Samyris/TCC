import java.time.LocalDate;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BoardService service = new BoardService();

        while (true) {
            System.out.println("\n=== GERENCIADOR DE PROJETOS ===");
            System.out.println("1 - Criar quadro");
            System.out.println("2 - Listar quadros");
            System.out.println("0 - Sair");

            int op = sc.nextInt();
            sc.nextLine();

            switch (op) {
                case 1 -> {
                    System.out.print("Nome: ");
                    String name = sc.nextLine();
                    System.out.print("Descrição: ");
                    String desc = sc.nextLine();
                    service.createBoard(name, desc);
                }

                case 2 -> {
                    for (int i = 0; i < service.getBoards().size(); i++) {
                        System.out.println(i + " - " + service.getBoards().get(i));
                    }

                    System.out.print("Escolha um quadro: ");
                    int bIndex = sc.nextInt();

                    Board board = service.getBoards().get(bIndex);

                    while (true) {
                        System.out.println("\n--- QUADRO ---");
                        System.out.println("1 - Criar lista");
                        System.out.println("2 - Ver listas");
                        System.out.println("0 - Voltar");

                        int op2 = sc.nextInt();
                        sc.nextLine();

                        if (op2 == 0) break;

                        switch (op2) {
                            case 1 -> {
                                System.out.print("Nome da lista: ");
                                service.createList(board, sc.nextLine());
                            }

                            case 2 -> {
                                for (int i = 0; i < board.getLists().size(); i++) {
                                    System.out.println(i + " - " + board.getLists().get(i));
                                }

                                System.out.print("Escolha lista: ");
                                int lIndex = sc.nextInt();
                                TaskList list = board.getLists().get(lIndex);

                                while (true) {
                                    System.out.println("\n--- LISTA ---");
                                    System.out.println("1 - Criar cartão");
                                    System.out.println("2 - Ver cartões");
                                    System.out.println("3 - Mover cartão");
                                    System.out.println("0 - Voltar");

                                    int op3 = sc.nextInt();
                                    sc.nextLine();

                                    if (op3 == 0) break;

                                    switch (op3) {
                                        case 1 -> {
                                            System.out.print("Título: ");
                                            String t = sc.nextLine();
                                            System.out.print("Descrição: ");
                                            String d = sc.nextLine();
                                            System.out.print("Data (YYYY-MM-DD): ");
                                            LocalDate date = LocalDate.parse(sc.nextLine());

                                            service.createCard(list, t, d, date);
                                        }

                                        case 2 -> {
                                            for (int i = 0; i < list.getCards().size(); i++) {
                                                System.out.println(i + " - " + list.getCards().get(i));
                                            }
                                        }

                                        case 3 -> {
                                            System.out.print("Índice do cartão: ");
                                            int cIndex = sc.nextInt();

                                            System.out.print("Mover para qual lista? ");
                                            int target = sc.nextInt();

                                            service.moveCard(list, board.getLists().get(target), cIndex);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                case 0 -> {
                    System.exit(0);
                }
            }
        }
    }
}