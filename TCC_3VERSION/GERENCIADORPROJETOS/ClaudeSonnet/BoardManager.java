import java.util.ArrayList;
import java.util.List;

public class BoardManager {
    private List<Board> boards = new ArrayList<>();

    // ─── BOARDS ───────────────────────────────────────────────────────────────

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
        if (name != null && !name.isBlank()) b.setName(name);
        if (description != null && !description.isBlank()) b.setDescription(description);
        return true;
    }

    public boolean deleteBoard(int id) {
        return boards.removeIf(b -> b.getId() == id);
    }

    // ─── LISTS ────────────────────────────────────────────────────────────────

    public TaskList createList(int boardId, String name) {
        Board b = findBoard(boardId);
        if (b == null) return null;
        TaskList list = new TaskList(name);
        b.addList(list);
        return list;
    }

    public List<TaskList> getLists(int boardId) {
        Board b = findBoard(boardId);
        return b == null ? null : b.getLists();
    }

    public boolean updateList(int boardId, int listId, String name) {
        Board b = findBoard(boardId);
        if (b == null) return false;
        TaskList list = b.findListById(listId);
        if (list == null) return false;
        if (name != null && !name.isBlank()) list.setName(name);
        return true;
    }

    public boolean deleteList(int boardId, int listId) {
        Board b = findBoard(boardId);
        if (b == null) return false;
        return b.removeList(listId);
    }

    // ─── CARDS ────────────────────────────────────────────────────────────────

    public Card createCard(int boardId, int listId, String title, String description, String dueDate) {
        Board b = findBoard(boardId);
        if (b == null) return null;
        TaskList list = b.findListById(listId);
        if (list == null) return null;
        Card card = new Card(title, description, dueDate);
        list.addCard(card);
        return card;
    }

    public List<Card> getCards(int boardId, int listId) {
        Board b = findBoard(boardId);
        if (b == null) return null;
        TaskList list = b.findListById(listId);
        return list == null ? null : list.getCards();
    }

    public boolean updateCard(int boardId, int listId, int cardId, String title, String description, String dueDate) {
        Board b = findBoard(boardId);
        if (b == null) return false;
        TaskList list = b.findListById(listId);
        if (list == null) return false;
        Card card = list.findCardById(cardId);
        if (card == null) return false;
        if (title != null && !title.isBlank()) card.setTitle(title);
        if (description != null && !description.isBlank()) card.setDescription(description);
        if (dueDate != null && !dueDate.isBlank()) card.setDueDate(dueDate);
        return true;
    }

    public boolean deleteCard(int boardId, int listId, int cardId) {
        Board b = findBoard(boardId);
        if (b == null) return false;
        TaskList list = b.findListById(listId);
        if (list == null) return false;
        return list.removeCard(cardId);
    }

    public String moveCard(int boardId, int fromListId, int cardId, int toListId) {
        Board b = findBoard(boardId);
        if (b == null) return "Quadro não encontrado.";
        TaskList from = b.findListById(fromListId);
        if (from == null) return "Lista de origem não encontrada.";
        TaskList to = b.findListById(toListId);
        if (to == null) return "Lista de destino não encontrada.";
        Card card = from.findCardById(cardId);
        if (card == null) return "Cartão não encontrado na lista de origem.";
        from.removeCard(cardId);
        to.addCard(card);
        return "ok";
    }
}
