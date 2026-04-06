import java.time.LocalDate;
import java.util.*;

// ===== ENTIDADES =====
class Card {
    private UUID id;
    private String title;
    private String description;
    private LocalDate dueDate;

    public Card(String title, String description, LocalDate dueDate) {
        this.id = UUID.randomUUID();
        this.title = title;
        this.description = description;
        this.dueDate = dueDate;
    }

    public UUID getId() { return id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }

    @Override
    public String toString() {
        return "Card{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", dueDate=" + dueDate +
                '}';
    }
}

class TaskList {
    private UUID id;
    private String name;
    private List<Card> cards = new ArrayList<>();

    public TaskList(String name) {
        this.id = UUID.randomUUID();
        this.name = name;
    }

    public UUID getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public List<Card> getCards() { return cards; }

    public void addCard(Card card) {
        cards.add(card);
    }

    public void removeCard(UUID cardId) {
        cards.removeIf(c -> c.getId().equals(cardId));
    }

    public Card findCard(UUID id) {
        return cards.stream().filter(c -> c.getId().equals(id)).findFirst().orElse(null);
    }

    @Override
    public String toString() {
        return "List{" + "id=" + id + ", name='" + name + '\'' + '}';
    }
}

class Board {
    private UUID id;
    private String name;
    private String description;
    private List<TaskList> lists = new ArrayList<>();

    public Board(String name, String description) {
        this.id = UUID.randomUUID();
        this.name = name;
        this.description = description;
    }

    public UUID getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public List<TaskList> getLists() { return lists; }

    public void addList(TaskList list) {
        lists.add(list);
    }

    public void removeList(UUID listId) {
        lists.removeIf(l -> l.getId().equals(listId));
    }

    public TaskList findList(UUID id) {
        return lists.stream().filter(l -> l.getId().equals(id)).findFirst().orElse(null);
    }

    @Override
    public String toString() {
        return "Board{" + "id=" + id + ", name='" + name + '\'' + '}';
    }
}

// ===== SERVICE =====
class ProjectService {
    private List<Board> boards = new ArrayList<>();

    // BOARD
    public Board createBoard(String name, String description) {
        Board board = new Board(name, description);
        boards.add(board);
        return board;
    }

    public List<Board> getBoards() { return boards; }

    public void deleteBoard(UUID id) {
        boards.removeIf(b -> b.getId().equals(id));
    }

    public Board findBoard(UUID id) {
        return boards.stream().filter(b -> b.getId().equals(id)).findFirst().orElse(null);
    }

    // LIST
    public TaskList createList(UUID boardId, String name) {
        Board board = findBoard(boardId);
        if (board == null) throw new RuntimeException("Board not found");
        TaskList list = new TaskList(name);
        board.addList(list);
        return list;
    }

    // CARD
    public Card createCard(UUID boardId, UUID listId, String title, String desc, LocalDate date) {
        TaskList list = findBoard(boardId).findList(listId);
        Card card = new Card(title, desc, date);
        list.addCard(card);
        return card;
    }

    public void moveCard(UUID boardId, UUID fromListId, UUID toListId, UUID cardId) {
        Board board = findBoard(boardId);
        TaskList from = board.findList(fromListId);
        TaskList to = board.findList(toListId);

        Card card = from.findCard(cardId);
        if (card != null) {
            from.removeCard(cardId);
            to.addCard(card);
        }
    }
}

// ===== MAIN (TESTE) =====
public class Main {
    public static void main(String[] args) {
        ProjectService service = new ProjectService();

        Board board = service.createBoard("Projeto X", "Sistema estilo Trello");

        TaskList todo = service.createList(board.getId(), "To Do");
        TaskList doing = service.createList(board.getId(), "Doing");

        Card card = service.createCard(board.getId(), todo.getId(),
                "Implementar login", "Criar autenticação", LocalDate.now().plusDays(5));

        System.out.println("Antes do movimento:");
        System.out.println(todo.getCards());

        service.moveCard(board.getId(), todo.getId(), doing.getId(), card.getId());

        System.out.println("Depois do movimento:");
        System.out.println(doing.getCards());
    }
}

