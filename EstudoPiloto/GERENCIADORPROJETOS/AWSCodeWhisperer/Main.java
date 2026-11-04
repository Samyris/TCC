import java.util.List;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static ProjectManager pm = new ProjectManager();

    public static void main(String[] args) {
        int option;
        do {
            System.out.println("\n=== GERENCIADOR DE PROJETOS ===");
            System.out.println("1. Quadros\n2. Listas\n3. Cartões\n0. Sair");
            option = readInt("Opção: ");
            switch (option) {
                case 1 -> boardMenu();
                case 2 -> listMenu();
                case 3 -> cardMenu();
                case 0 -> System.out.println("Saindo...");
                default -> System.out.println("Opção inválida.");
            }
        } while (option != 0);
    }

    static void boardMenu() {
        System.out.println("\n--- QUADROS ---");
        System.out.println("1. Criar\n2. Visualizar\n3. Atualizar\n4. Excluir");
        int op = readInt("Opção: ");
        switch (op) {
            case 1 -> {
                String name = readString("Nome: ");
                String desc = readString("Descrição: ");
                System.out.println("Quadro criado: " + pm.createBoard(name, desc));
            }
            case 2 -> {
                List<Board> boards = pm.getBoards();
                if (boards.isEmpty()) System.out.println("Nenhum quadro.");
                else boards.forEach(System.out::println);
            }
            case 3 -> {
                int id = readInt("ID do quadro: ");
                String name = readString("Novo nome: ");
                String desc = readString("Nova descrição: ");
                System.out.println(pm.updateBoard(id, name, desc) ? "Atualizado." : "Quadro não encontrado.");
            }
            case 4 -> {
                int id = readInt("ID do quadro: ");
                System.out.println(pm.deleteBoard(id) ? "Excluído." : "Quadro não encontrado.");
            }
            default -> System.out.println("Opção inválida.");
        }
    }

    static void listMenu() {
        System.out.println("\n--- LISTAS ---");
        System.out.println("1. Criar\n2. Visualizar\n3. Atualizar\n4. Excluir");
        int op = readInt("Opção: ");
        int boardId = readInt("ID do quadro: ");
        switch (op) {
            case 1 -> {
                String name = readString("Nome da lista: ");
                TaskList l = pm.createList(boardId, name);
                System.out.println(l != null ? "Lista criada: " + l : "Quadro não encontrado.");
            }
            case 2 -> {
                List<TaskList> lists = pm.getLists(boardId);
                if (lists == null) System.out.println("Quadro não encontrado.");
                else if (lists.isEmpty()) System.out.println("Nenhuma lista.");
                else lists.forEach(System.out::println);
            }
            case 3 -> {
                int listId = readInt("ID da lista: ");
                String name = readString("Novo nome: ");
                System.out.println(pm.updateList(boardId, listId, name) ? "Atualizado." : "Não encontrado.");
            }
            case 4 -> {
                int listId = readInt("ID da lista: ");
                System.out.println(pm.deleteList(boardId, listId) ? "Excluído." : "Não encontrado.");
            }
            default -> System.out.println("Opção inválida.");
        }
    }

    static void cardMenu() {
        System.out.println("\n--- CARTÕES ---");
        System.out.println("1. Criar\n2. Visualizar\n3. Atualizar\n4. Excluir\n5. Mover");
        int op = readInt("Opção: ");
        int boardId = readInt("ID do quadro: ");
        switch (op) {
            case 1 -> {
                int listId = readInt("ID da lista: ");
                String title = readString("Título: ");
                String desc = readString("Descrição: ");
                String due = readString("Data de vencimento (dd/MM/yyyy): ");
                Card c = pm.createCard(boardId, listId, title, desc, due);
                System.out.println(c != null ? "Cartão criado: " + c : "Lista ou quadro não encontrado.");
            }
            case 2 -> {
                int listId = readInt("ID da lista: ");
                List<Card> cards = pm.getCards(boardId, listId);
                if (cards == null) System.out.println("Não encontrado.");
                else if (cards.isEmpty()) System.out.println("Nenhum cartão.");
                else cards.forEach(System.out::println);
            }
            case 3 -> {
                int listId = readInt("ID da lista: ");
                int cardId = readInt("ID do cartão: ");
                String title = readString("Novo título: ");
                String desc = readString("Nova descrição: ");
                String due = readString("Nova data (dd/MM/yyyy): ");
                System.out.println(pm.updateCard(boardId, listId, cardId, title, desc, due) ? "Atualizado." : "Não encontrado.");
            }
            case 4 -> {
                int listId = readInt("ID da lista: ");
                int cardId = readInt("ID do cartão: ");
                System.out.println(pm.deleteCard(boardId, listId, cardId) ? "Excluído." : "Não encontrado.");
            }
            case 5 -> {
                int fromList = readInt("ID da lista de origem: ");
                int toList = readInt("ID da lista de destino: ");
                int cardId = readInt("ID do cartão: ");
                System.out.println(pm.moveCard(boardId, fromList, toList, cardId) ? "Cartão movido." : "Não encontrado.");
            }
            default -> System.out.println("Opção inválida.");
        }
    }

    static int readInt(String prompt) {
        System.out.print(prompt);
        while (!sc.hasNextInt()) { sc.next(); System.out.print(prompt); }
        int val = sc.nextInt();
        sc.nextLine();
        return val;
    }

    static String readString(String prompt) {
        System.out.print(prompt);
        return sc.nextLine();
    }
}
