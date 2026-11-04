import java.util.*;

// ======================= MODELS =======================

class Card {
    private String title;
    private String description;
    private Date dueDate;

    public Card(String title, String description, Date dueDate) {
        this.title = title;
        this.description = description;
        this.dueDate = dueDate;
    }

    public void update(String title, String description, Date dueDate) {
        this.title = title;
        this.description = description;
        this.dueDate = dueDate;
    }

    public String getTitle() {
        return title;
    }

    public String toString() {
        return "Card: " + title + " | Desc: " + description + " | Due: " + dueDate;
    }
}

class TaskList {
    private String name;
    private List<Card> cards = new ArrayList<>();

    public TaskList(String name) {
        this.name = name;
    }

    public void addCard(Card card) {
        cards.add(card);
    }

    public void removeCard(String title) {
        cards.removeIf(c -> c.getTitle().equalsIgnoreCase(title));
    }

    public Card getCard(String title) {
        for (Card c : cards) {
            if (c.getTitle().equalsIgnoreCase(title)) {
                return c;
            }
        }
        return null;
    }

    public List<Card> getCards() {
        return cards;
    }

    public void update(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public String toString() {
        return "List: " + name;
    }
}

class Board {
    private String name;
    private String description;
    private List<TaskList> lists = new ArrayList<>();

    public Board(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public void addList(TaskList list) {
        lists.add(list);
    }

    public void removeList(String name) {
        lists.removeIf(l -> l.getName().equalsIgnoreCase(name));
    }

    public TaskList getList(String name) {
        for (TaskList l : lists) {
            if (l.getName().equalsIgnoreCase(name)) {
                return l;
            }
        }
        return null;
    }

    public List<TaskList> getLists() {
        return lists;
    }

    public void update(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public String toString() {
        return "Board: " + name + " | Desc: " + description;
    }
}

// ======================= SERVICE =======================

class ProjectManager {
    private List<Board> boards = new ArrayList<>();

    // Board CRUD
    public void createBoard(String name, String description) {
        boards.add(new Board(name, description));
    }

    public void deleteBoard(String name) {
        boards.removeIf(b -> b.getName().equalsIgnoreCase(name));
    }

    public Board getBoard(String name) {
        for (Board b : boards) {
            if (b.getName().equalsIgnoreCase(name)) {
                return b;
            }
        }
        return null;
    }

    public List<Board> getBoards() {
        return boards;
    }

    // Move Card
    public void moveCard(Board board, String fromList, String toList, String cardTitle) {
        TaskList source = board.getList(fromList);
        TaskList target = board.getList(toList);

        if (source == null || target == null) return;

        Card card = source.getCard(cardTitle);
        if (card != null) {
            source.removeCard(cardTitle);
            target.addCard(card);
        }
    }
}

// ======================= MAIN =======================

public class Main {
    public static void main(String[] args) {
        ProjectManager manager = new ProjectManager();

        // Criar Board
        manager.createBoard("Projeto A", "Sistema de gerenciamento");
        Board board = manager.getBoard("Projeto A");

        // Criar Listas
        board.addList(new TaskList("To Do"));
        board.addList(new TaskList("Doing"));
        board.addList(new TaskList("Done"));

        // Criar Cards
        TaskList todo = board.getList("To Do");
        todo.addCard(new Card("Task 1", "Implementar login", new Date()));
        todo.addCard(new Card("Task 2", "Criar API", new Date()));

        // Visualizar Boards
        System.out.println("=== BOARDS ===");
        for (Board b : manager.getBoards()) {
            System.out.println(b);
        }

        // Visualizar Listas
        System.out.println("\n=== LISTAS ===");
        for (TaskList l : board.getLists()) {
            System.out.println(l);
        }

        // Visualizar Cards
        System.out.println("\n=== CARDS (To Do) ===");
        for (Card c : todo.getCards()) {
            System.out.println(c);
        }

        // Mover Card
        manager.moveCard(board, "To Do", "Doing", "Task 1");

        System.out.println("\n=== CARDS (Doing após mover) ===");
        for (Card c : board.getList("Doing").getCards()) {
            System.out.println(c);
        }

        // Atualizar Card
        Card card = board.getList("Doing").getCard("Task 1");
        if (card != null) {
            card.update("Task 1 Updated", "Nova descrição", new Date());
        }

        // Deletar Card
        board.getList("Doing").removeCard("Task 1 Updated");

        System.out.println("\n=== FINAL ===");
        for (TaskList l : board.getLists()) {
            System.out.println(l.getName() + ": " + l.getCards().size() + " cards");
        }
    }
}