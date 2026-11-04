import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ProjectManager {
    private List<Board> boards = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        ProjectManager app = new ProjectManager();
        app.run();
    }

    public void run() {
        boolean running = true;
        while (running) {
            System.out.println("\n--- GERENCIADOR DE PROJETOS ---");
            System.out.println("1. Criar Quadro | 2. Listar Quadros | 3. Gerenciar Quadro | 4. Sair");
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1 -> createBoard();
                case 2 -> listBoards();
                case 3 -> manageBoard();
                case 4 -> running = false;
            }
        }
    }

    // --- Operações de Quadro ---
    private void createBoard() {
        System.out.print("Nome do Quadro: ");
        String name = scanner.nextLine();
        System.out.print("Descrição: ");
        String desc = scanner.nextLine();
        boards.add(new Board(name, desc));
        System.out.println("Quadro criado com sucesso!");
    }

    private void listBoards() {
        for (int i = 0; i < boards.size(); i++) {
            System.out.println(i + ". " + boards.get(i).getName() + " - " + boards.get(i).getDescription());
        }
    }

    private void manageBoard() {
        listBoards();
        System.out.print("Escolha o índice do quadro: ");
        int index = Integer.parseInt(scanner.nextLine());
        Board board = boards.get(index);

        System.out.println("\nGerenciando: " + board.getName());
        System.out.println("1. Nova Lista | 2. Ver Listas | 3. Editar Quadro | 4. Excluir Quadro | 5. Voltar");
        int op = Integer.parseInt(scanner.nextLine());

        switch (op) {
            case 1 -> {
                System.out.print("Nome da Lista: ");
                board.addList(new ProjectList(scanner.nextLine()));
            }
            case 2 -> manageLists(board);
            case 3 -> {
                System.out.print("Novo nome: ");
                board.setName(scanner.nextLine());
            }
            case 4 -> boards.remove(board);
        }
    }

    // --- Operações de Lista e Cartão ---
    private void manageLists(Board board) {
        List<ProjectList> lists = board.getLists();
        for (int i = 0; i < lists.size(); i++) {
            System.out.println(i + ". " + lists.get(i).getName());
        }
        
        System.out.print("Escolha a lista (ou -1 p/ voltar): ");
        int idx = Integer.parseInt(scanner.nextLine());
        if (idx == -1) return;

        ProjectList currentList = lists.get(idx);
        System.out.println("\nLista: " + currentList.getName());
        System.out.println("1. Novo Cartão | 2. Ver Cartões | 3. Mover Cartão | 4. Excluir Lista | 5. Voltar");
        int op = Integer.parseInt(scanner.nextLine());

        switch (op) {
            case 1 -> {
                System.out.print("Título: "); String title = scanner.nextLine();
                System.out.print("Desc: "); String d = scanner.nextLine();
                currentList.addCard(new Card(title, d, LocalDate.now().plusDays(7)));
            }
            case 2 -> currentList.getCards().forEach(System.out::println);
            case 3 -> moveCard(board, currentList);
            case 4 -> board.getLists().remove(currentList);
        }
    }

    private void moveCard(Board board, ProjectList sourceList) {
        if (sourceList.getCards().isEmpty()) return;
        
        System.out.println("Escolha o cartão para mover:");
        for (int i = 0; i < sourceList.getCards().size(); i++) {
            System.out.println(i + ". " + sourceList.getCards().get(i).getTitle());
        }
        int cardIdx = Integer.parseInt(scanner.nextLine());
        Card card = sourceList.getCards().get(cardIdx);

        System.out.println("Mover para qual lista?");
        for (int i = 0; i < board.getLists().size(); i++) {
            System.out.println(i + ". " + board.getLists().get(i).getName());
        }
        int destIdx = Integer.parseInt(scanner.nextLine());
        
        sourceList.removeCard(card);
        board.getLists().get(destIdx).addCard(card);
        System.out.println("Cartão movido!");
    }
}