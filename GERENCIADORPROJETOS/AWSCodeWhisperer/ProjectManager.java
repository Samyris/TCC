import java.util.ArrayList;
import java.util.List;

public class ProjectManager {
    private List<Board> boards = new ArrayList<>();

    // --- Boards ---
    public Board createBoard(String name, String description) {
        Board b = new Board(name, description);
        boards.add(b);
        return b;
    }

    public List<Board> getBoards() { return boards; }

    public Board findBoard(int id) {
        return boards.stream().filter(b -> b.getId() == id).findFirst().orElse(null);
    }

    public boolean updateBoard(int id, String name, String description) {
        Board b = findBoard(id);
        if (b == null) return false;
        b.setName(name);
        b.setDescription(description);
        return true;
    }

    public boolean deleteBoard(int id) {
        return boards.removeIf(b -> b.getId() == id);
    }

    // --- Lists ---
    public TaskList createList(int boardId, String name) {
        Board b = findBoard(boardId);
        if (b == null) return null;
        TaskList list = new TaskList(name);
        b.getLists().add(list);
        return list;
    }

    public List<TaskList> getLists(int boardId) {
        Board b = findBoard(boardId);
        return b != null ? b.getLists() : null;
    }

    public TaskList findList(Board board, int listId) {
        return board.getLists().stream().filter(l -> l.getId() == listId).findFirst().orElse(null);
    }

    public boolean updateList(int boardId, int listId, String name) {
        Board b = findBoard(boardId);
        if (b == null) return false;
        TaskList l = findList(b, listId);
        if (l == null) return false;
        l.setName(name);
        return true;
    }

    public boolean deleteList(int boardId, int listId) {
        Board b = findBoard(boardId);
        if (b == null) return false;
        return b.getLists().removeIf(l -> l.getId() == listId);
    }

    // --- Cards ---
    public Card createCard(int boardId, int listId, String title, String description, String dueDate) {
        Board b = findBoard(boardId);
        if (b == null) return null;
        TaskList l = findList(b, listId);
        if (l == null) return null;
        Card card = new Card(title, description, dueDate);
        l.getCards().add(card);
        return card;
    }

    public List<Card> getCards(int boardId, int listId) {
        Board b = findBoard(boardId);
        if (b == null) return null;
        TaskList l = findList(b, listId);
        return l != null ? l.getCards() : null;
    }

    public Card findCard(TaskList list, int cardId) {
        return list.getCards().stream().filter(c -> c.getId() == cardId).findFirst().orElse(null);
    }

    public boolean updateCard(int boardId, int listId, int cardId, String title, String description, String dueDate) {
        Board b = findBoard(boardId);
        if (b == null) return false;
        TaskList l = findList(b, listId);
        if (l == null) return false;
        Card c = findCard(l, cardId);
        if (c == null) return false;
        c.setTitle(title);
        c.setDescription(description);
        c.setDueDate(dueDate);
        return true;
    }

    public boolean deleteCard(int boardId, int listId, int cardId) {
        Board b = findBoard(boardId);
        if (b == null) return false;
        TaskList l = findList(b, listId);
        if (l == null) return false;
        return l.getCards().removeIf(c -> c.getId() == cardId);
    }

    public boolean moveCard(int boardId, int fromListId, int toListId, int cardId) {
        Board b = findBoard(boardId);
        if (b == null) return false;
        TaskList from = findList(b, fromListId);
        TaskList to = findList(b, toListId);
        if (from == null || to == null) return false;
        Card card = findCard(from, cardId);
        if (card == null) return false;
        from.getCards().remove(card);
        to.getCards().add(card);
        return true;
    }
}
