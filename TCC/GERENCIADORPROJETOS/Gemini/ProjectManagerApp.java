import java.util.Scanner;
import java.util.ArrayList;
import java.time.LocalDate;

public class ProjectManagerApp {
    private static ArrayList<Board> boards = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- GERENCIADOR DE PROJETOS ---");
            System.out.println("1. Criar Quadro");
            System.out.println("2. Ver/Gerenciar Quadros");
            System.out.println("3. Sair");
            int choice = Integer.parseInt(scanner.nextLine());

            if (choice == 1) createBoard();
            else if (choice == 2) manageBoards();
            else break;
        }
    }

    private static void createBoard() {
        System.out.print("Nome do Quadro: ");
        String name = scanner.nextLine();
        System.out.print("Descrição: ");
        String desc = scanner.nextLine();
        boards.add(new Board(name, desc));
        System.out.println("Quadro criado com sucesso!");
    }

    private static void manageBoards() {
        for (int i = 0; i < boards.size(); i++) {
            System.out.println(i + ". " + boards.get(i).getName());
        }
        System.out.print("Escolha um quadro (ou -1 para voltar): ");
        int idx = Integer.parseInt(scanner.nextLine());
        
        if (idx >= 0 && idx < boards.size()) {
            boardMenu(boards.get(idx));
        }
    }

    private static void boardMenu(Board board) {
        while (true) {
            System.out.println("\n--- QUADRO: " + board.getName() + " ---");
            System.out.println("1. Criar Lista | 2. Ver Listas | 3. Editar Quadro | 4. Excluir Quadro | 5. Voltar");
            int choice = Integer.parseInt(scanner.nextLine());

            if (choice == 1) {
                System.out.print("Nome da Lista: ");
                board.addList(new ProjectList(scanner.nextLine()));
            } else if (choice == 2) {
                listMenu(board);
            } else if (choice == 3) {
                System.out.print("Novo Nome: ");
                board.setName(scanner.nextLine());
            } else if (choice == 4) {
                boards.remove(board);
                break;
            } else break;
        }
    }

    private static void listMenu(Board board) {
        var lists = board.getLists();
        for (int i = 0; i < lists.size(); i++) {
            System.out.println(i + ". " + lists.get(i).getName());
        }
        System.out.print("Escolha uma lista para gerenciar cartões: ");
        int lIdx = Integer.parseInt(scanner.nextLine());
        
        if (lIdx >= 0 && lIdx < lists.size()) {
            ProjectList currentList = lists.get(lIdx);
            System.out.println("1. Novo Cartão | 2. Ver Cartões | 3. Mover Cartão | 4. Excluir Lista");
            int opt = Integer.parseInt(scanner.nextLine());

            if (opt == 1) {
                System.out.print("Título: "); String t = scanner.nextLine();
                System.out.print("Desc: "); String d = scanner.nextLine();
                currentList.addCard(new Card(t, d, LocalDate.now().plusDays(7)));
            } else if (opt == 2) {
                currentList.getCards().forEach(System.out::println);
            } else if (opt == 3) {
                System.out.print("Índice do cartão: "); int cIdx = Integer.parseInt(scanner.nextLine());
                System.out.print("Índice da lista de destino: "); int dIdx = Integer.parseInt(scanner.nextLine());
                board.moveCard(lIdx, cIdx, dIdx);
            } else if (opt == 4) {
                lists.remove(lIdx);
            }
        }
    }
}